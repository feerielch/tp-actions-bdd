const { connect, addStudent, getStudent, averageGrade } = require("./students");

let db;
beforeAll(async () => { db = await connect(); });
beforeEach(async () => { await db.query("TRUNCATE students RESTART IDENTITY"); });
afterAll(async () => { await db.end(); });

test("ajout et lecture", async () => {
  const id = await addStudent(db, "Amel", 15);
  expect(await getStudent(db, id)).toEqual({ name: "Amel", grade: 15 });
});

test("étudiant absent", async () => {
  expect(await getStudent(db, 999)).toBeNull();
});

test("moyenne", async () => {
  await addStudent(db, "Amel", 10);
  await addStudent(db, "Karim", 14);
  expect(await averageGrade(db)).toBe(12);
});
