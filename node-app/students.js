const { Client } = require("pg");

async function connect() {
  const client = new Client({ host: "localhost", database: "tp", user: "postgres", password: "postgres" });
  await client.connect();
  return client;
}

async function addStudent(db, name, grade) {
  const r = await db.query("INSERT INTO students (name, grade) VALUES ($1, $2) RETURNING id", [name, grade]);
  return r.rows[0].id;
}

async function getStudent(db, id) {
  const r = await db.query("SELECT name, grade FROM students WHERE id = $1", [id]);
  return r.rows.length ? { name: r.rows[0].name, grade: Number(r.rows[0].grade) } : null;
}

async function averageGrade(db) {
  const r = await db.query("SELECT AVG(grade) AS avg FROM students");
  return r.rows[0].avg === null ? null : Number(r.rows[0].avg);
}

module.exports = { connect, addStudent, getStudent, averageGrade };
