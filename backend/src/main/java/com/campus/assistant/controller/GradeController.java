package com.campus.assistant.controller;

import com.campus.assistant.entity.Grade;
import com.campus.assistant.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/grades")
public class GradeController {
    @Autowired
    private GradeService gradeService;

    @PostMapping
    public ResponseEntity<Grade> create(@RequestBody Grade grade) {
        return ResponseEntity.ok(gradeService.create(grade));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Grade>> findByStudentId(@PathVariable Long studentId) {
        return ResponseEntity.ok(gradeService.findByStudentId(studentId));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<Grade>> findByCourseId(@PathVariable Long courseId) {
        return ResponseEntity.ok(gradeService.findByCourseId(courseId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grade> update(@PathVariable Long id, @RequestBody Grade grade) {
        grade.setId(id);
        return ResponseEntity.ok(gradeService.update(grade));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        gradeService.delete(id);
        return ResponseEntity.ok().build();
    }
}