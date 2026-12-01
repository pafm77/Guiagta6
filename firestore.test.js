const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_vice_01";
const BOB_UID = "bob_leonida_02";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user: denied on profile, progress, and custom_pins", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 2000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Intruder",
      completedCount: 0,
      createdAt: past,
      updatedAt: past,
    })
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("progress").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("custom_pins").get()
  );
});

test("UserProfile: owner create/update/get succeeds; list, spoofing, future timestamp, and shadow fields fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // Valid create
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Lucia Runner",
      completedCount: 0,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Owner get succeeds; listing /users is strictly forbidden
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());
  await assertFails(aliceDb.collection("users").get());

  // Valid partial update (completedCount + updatedAt)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      completedCount: 5,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      completedCount: 6,
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Reject immutable createdAt mutation
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject shadow/ghost field injection
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Cross-user read & write denied
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      completedCount: 99,
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});

test("ProgressEntry: owner create, partial toggle, note edit, list query succeed; invalid payloads & cross-user fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // Valid Kotlin create payload (no @DocumentId `id` field, optional notes omitted)
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("progress")
      .doc("mission_01")
      .set({
        itemId: "mission_01",
        category: "MISSION",
        completed: true,
        createdAt: created,
        updatedAt: created,
      })
  );

  // Valid Kotlin list query on user-scoped subcollection
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("progress").get()
  );

  // Valid partial update: toggle completed + add personal notes
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("progress")
      .doc("mission_01")
      .update({
        completed: false,
        notes: "Usar barco rápido para escapar pela baía.",
        updatedAt: new Date(Date.now() - 1000),
      })
  );

  // Reject @DocumentId `id` field injection on create
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("progress")
      .doc("mission_02")
      .set({
        id: "mission_02",
        itemId: "mission_02",
        category: "MISSION",
        completed: true,
        createdAt: created,
        updatedAt: created,
      })
  );

  // Reject mismatched itemId vs path
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("progress")
      .doc("egg_01")
      .set({
        itemId: "egg_99",
        category: "EASTER_EGG",
        completed: true,
        createdAt: created,
        updatedAt: created,
      })
  );

  // Reject invalid category enum
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("progress")
      .doc("bad_cat")
      .set({
        itemId: "bad_cat",
        category: "CHEAT_CODE",
        completed: true,
        createdAt: created,
        updatedAt: created,
      })
  );

  // Reject immutable category mutation on update
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("progress")
      .doc("mission_01")
      .update({
        category: "WEAPON",
        updatedAt: new Date(Date.now() - 500),
      })
  );

  // Reject oversized notes (> 500 chars)
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("progress")
      .doc("mission_01")
      .update({
        notes: "x".repeat(501),
        updatedAt: new Date(Date.now() - 500),
      })
  );

  // Cross-user access denied
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("progress").get()
  );
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("progress")
      .doc("mission_01")
      .update({
        completed: true,
        updatedAt: new Date(Date.now() - 500),
      })
  );
});

test("CustomPin: owner CRUD succeeds; out-of-bounds coordinates, ghost fields & cross-user fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // Valid custom map pin create
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_pins")
      .doc("pin_vice_01")
      .set({
        title: "Spawn Carro Clássico",
        description: "Aparece à meia-noite atrás do hotel neon.",
        category: "CUSTOM",
        mapX: 0.74,
        mapY: 0.56,
        found: false,
        createdAt: created,
        updatedAt: created,
      })
  );

  // Valid list query
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("custom_pins").get()
  );

  // Valid partial update: mark found
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_pins")
      .doc("pin_vice_01")
      .update({
        found: true,
        updatedAt: new Date(Date.now() - 1000),
      })
  );

  // Reject out-of-range coordinates (> 1.0)
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_pins")
      .doc("pin_bad_coord")
      .set({
        title: "Fora do mapa",
        category: "CUSTOM",
        mapX: 1.5,
        mapY: 0.5,
        found: false,
        createdAt: created,
        updatedAt: created,
      })
  );

  // Reject negative coordinate
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_pins")
      .doc("pin_neg_coord")
      .set({
        title: "Negativo",
        category: "WEAPON",
        mapX: 0.4,
        mapY: -0.1,
        found: false,
        createdAt: created,
        updatedAt: created,
      })
  );

  // Reject cross-user delete
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_pins")
      .doc("pin_vice_01")
      .delete()
  );

  // Owner delete succeeds
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_pins")
      .doc("pin_vice_01")
      .delete()
  );
});
