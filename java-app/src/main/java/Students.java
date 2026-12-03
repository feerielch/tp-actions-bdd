import java.sql.*;
import java.util.Optional;

public class Students {
    public record Student(String name, double grade) {}

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection("jdbc:postgresql://localhost:5432/tp", "postgres", "postgres");
    }

    public static int addStudent(Connection c, String name, double grade) throws SQLException {
        try (PreparedStatement s = c.prepareStatement("INSERT INTO students (name, grade) VALUES (?, ?) RETURNING id")) {
            s.setString(1, name);
            s.setDouble(2, grade);
            try (ResultSet r = s.executeQuery()) { r.next(); return r.getInt(1); }
        }
    }

    public static Optional<Student> getStudent(Connection c, int id) throws SQLException {
        try (PreparedStatement s = c.prepareStatement("SELECT name, grade FROM students WHERE id = ?")) {
            s.setInt(1, id);
            try (ResultSet r = s.executeQuery()) {
                return r.next() ? Optional.of(new Student(r.getString(1), r.getDouble(2))) : Optional.empty();
            }
        }
    }

    public static double averageGrade(Connection c) throws SQLException {
        try (Statement s = c.createStatement(); ResultSet r = s.executeQuery("SELECT AVG(grade) FROM students")) {
            r.next();
            return r.getDouble(1);
        }
    }
}
