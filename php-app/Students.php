<?php

class Students
{
    public static function connect(): PDO
    {
        return new PDO('pgsql:host=localhost;dbname=tp', 'postgres', 'postgres',
            [PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION]);
    }

    public static function add(PDO $db, string $name, float $grade): int
    {
        $s = $db->prepare('INSERT INTO students (name, grade) VALUES (?, ?) RETURNING id');
        $s->execute([$name, $grade]);
        return (int) $s->fetchColumn();
    }

    public static function get(PDO $db, int $id): ?array
    {
        $s = $db->prepare('SELECT name, grade FROM students WHERE id = ?');
        $s->execute([$id]);
        $r = $s->fetch(PDO::FETCH_ASSOC);
        return $r ? ['name' => $r['name'], 'grade' => (float) $r['grade']] : null;
    }

    public static function average(PDO $db): float
    {
        return (float) $db->query('SELECT AVG(grade) FROM students')->fetchColumn();
    }
}
