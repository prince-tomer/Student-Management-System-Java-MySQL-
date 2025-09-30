import java.sql.*;
import java.util.*;

public class StudentDAO {
    public void addStudent(Student s) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO students(name, age, course, marks) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getCourse());
            ps.setInt(4, s.getMarks());
            ps.executeUpdate();
            System.out.println("✅ Student added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding student: " + e);
        }
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("course"),
                    rs.getInt("marks")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error fetching students: " + e);
        }
        return list;
    }

    public void updateStudent(int id, String name, int age, String course, int marks) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "UPDATE students SET name=?, age=?, course=?, marks=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.setInt(4, marks);
            ps.setInt(5, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Student updated successfully!");
            else System.out.println("⚠️ Student not found!");
        } catch (Exception e) {
            System.out.println("Error updating student: " + e);
        }
    }

    public void deleteStudent(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Student deleted successfully!");
            else System.out.println("⚠️ Student not found!");
        } catch (Exception e) {
            System.out.println("Error deleting student: " + e);
        }
    }
}
