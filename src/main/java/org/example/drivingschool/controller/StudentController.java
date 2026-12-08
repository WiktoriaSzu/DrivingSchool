package org.example.drivingschool.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.example.drivingschool.models.Student;
import org.example.drivingschool.repository.InstructorRepository;
import org.example.drivingschool.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repository;
    private final InstructorRepository InstructorRepository;
    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);

    public StudentController(StudentRepository repository, InstructorRepository InstructorRepository) {
        this.repository = repository;
        this.InstructorRepository = InstructorRepository;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        List<Student> out = repository.getAllStudents();
        return out;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        Optional<Student> student = repository.getStudentById(id);
        logger.info("trying to log student with id:{}", id);
        return student.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Map<String, Integer>> createStudent(@Valid @RequestBody Student student) {
        int id = repository.createStudent(student);
        return ResponseEntity.ok(Map.of("id", id));
    }

    @DeleteMapping("/{Id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int Id) {
        int deletedRows = repository.deleteStudent(Id);
        if (deletedRows == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Student deleted successfully!");
    }

    @PutMapping("/{Id}")
    public ResponseEntity<String> updateStudent(@PathVariable int Id, @Valid @RequestBody Student student) {
        int updatedRows = repository.updateStudent(Id, student);
        if (updatedRows == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Student updated successfully!");
    }

        record CommentRequest(@Size(max = 500) String comment) {}

    record AddHoursRequest(@NotNull @Min(1) @Max(500) Integer hours) {}

    @PutMapping("/{id}/comment")
    public ResponseEntity<String> updateComment(@PathVariable int id, @Valid @RequestBody CommentRequest body) {
        String comment = body.comment();
        int updatedRows = repository.updateComment(id, comment == null || comment.isBlank() ? null : comment.strip());
        if (updatedRows == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Comment saved successfully!");
    }

    @PutMapping("/{id}/hours")
    public ResponseEntity<String> addHours(@PathVariable int id, @Valid @RequestBody AddHoursRequest body) {
        repository.addHours(id, body.hours());
        return ResponseEntity.ok("Hours added successfully!");
    }
}
