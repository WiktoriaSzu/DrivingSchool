package org.example.drivingschool.repository;

import java.util.List;
import java.util.Optional;

import org.example.drivingschool.models.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Student> studentRowMapper = (rs, rowNum) ->
            new Student(
                    rs.getString("name"),
                    rs.getString("courseId"),
                    rs.getString("instructorName"),
                    rs.getInt("hoursDone"),
                    rs.getInt("id"),
                    rs.getBoolean("first_Payment"),
                    rs.getBoolean("second_Payment"),
                    rs.getString("comment"),
                    rs.getString("phone"),
                    rs.getBoolean("exam_ready")
            );

    public List<Student> getAllStudents() {
        String sql = "SELECT * FROM students";
        return jdbcTemplate.query(sql, studentRowMapper);
    }

    public Optional<Student> getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        Optional<Student> student = jdbcTemplate.query(sql, studentRowMapper, id).stream().findFirst();
        return student;
    }

    public int createStudent(Student student) {
        String sql = "INSERT INTO students (name, courseId, instructorName, hoursDone, first_Payment, second_Payment, phone) VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING id";
        return jdbcTemplate.queryForObject(sql, Integer.class, student.getName(), student.getCourseId(), student.getInstructorName(), student.getHoursDone(), student.isFirstPayment(), student.isSecondPayment(), student.getPhone());
    }

    public int updateStudent(int id, Student student) {
        String sql = "UPDATE students SET name = ?, courseId = ?, instructorName = ?, hoursDone = ?, first_Payment = ?, second_Payment = ?, phone = ?, exam_ready = ? WHERE id = ?";
        return jdbcTemplate.update(sql, student.getName(), student.getCourseId(), student.getInstructorName(), student.getHoursDone(), student.isFirstPayment(), student.isSecondPayment(), student.getPhone(), student.isExamReady(), id);
    }

    // Kept apart from updateStudent so that editing a student never overwrites the comment.
    public int updateComment(int id, String comment) {
        return jdbcTemplate.update("UPDATE students SET comment = ? WHERE id = ?", comment, id);
    }

    @Transactional
    public int deleteStudent(int id) {
        jdbcTemplate.update("DELETE FROM instructor_history WHERE student_id = ?", id);
        return jdbcTemplate.update("DELETE FROM students WHERE id = ?", id);
    }

    public int addHours(int id, int hours) {
    String sql =
        "UPDATE students SET hoursDone = hoursDone + ? WHERE id = ?";

    return jdbcTemplate.update(sql, hours, id);
    }
}
