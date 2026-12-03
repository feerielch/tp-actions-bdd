<?php

use PHPUnit\Framework\TestCase;

require_once __DIR__ . '/../Students.php';

final class StudentsTest extends TestCase
{
    private PDO $db;

    protected function setUp(): void
    {
        $this->db = Students::connect();
        $this->db->exec('TRUNCATE students RESTART IDENTITY');
    }

    public function testAjoutEtLecture(): void
    {
        $id = Students::add($this->db, 'Amel', 15);
        $this->assertSame(['name' => 'Amel', 'grade' => 15.0], Students::get($this->db, $id));
    }

    public function testEtudiantAbsent(): void
    {
        $this->assertNull(Students::get($this->db, 999));
    }

    public function testMoyenne(): void
    {
        Students::add($this->db, 'Amel', 10);
        Students::add($this->db, 'Karim', 14);
        $this->assertSame(12.0, Students::average($this->db));
    }
}
