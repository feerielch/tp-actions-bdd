import static org.junit.jupiter.api.Assertions.*;

import java.sql.*;
import java.util.Optional;
import org.junit.jupiter.api.*;

class StudentsTest {
    Connection c;

    @BeforeEach
    void setUp() throws SQLException {
        c = Students.connect();
        try (Statement s = c.createStatement()) { s.execute("TRUNCATE students RESTART IDENTITY"); }
    }

    @AfterEach
    void tearDown() throws SQLException { c.close(); }

    @Test
    void ajoutEtLecture() throws SQLException {
        int id = Students.addStudent(c, "Amel", 15);
        assertEquals(new Students.Student("Amel", 15), Students.getStudent(c, id).orElseThrow());
    }

    @Test
    void etudiantAbsent() throws SQLException {
        assertEquals(Optional.empty(), Students.getStudent(c, 999));
    }

    @Test
    void moyenne() throws SQLException {
        Students.addStudent(c, "Amel", 10);
        Students.addStudent(c, "Karim", 14);
        assertEquals(12.0, Students.averageGrade(c));
    }
}
