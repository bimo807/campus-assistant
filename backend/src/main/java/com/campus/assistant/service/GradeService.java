package com.campus.assistant.service;

import com.campus.assistant.entity.Grade;
import com.campus.assistant.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
public class GradeService {
    @Autowired
    private GradeRepository gradeRepository;

    public Grade create(Grade grade) {
        grade.setCreatedAt(new Date());
        grade.setUpdatedAt(new Date());
        return gradeRepository.save(grade);
    }

    public List<Grade> findByStudentId(Long studentId) {
        return gradeRepository.findByStudentId(studentId);
    }

    public List<Grade> findByCourseId(Long courseId) {
        return gradeRepository.findByCourseId(courseId);
    }

    public Grade update(Grade grade) {
        grade.setUpdatedAt(new Date());
        return gradeRepository.save(grade);
    }

    public void delete(Long id) {
        gradeRepository.deleteById(id);
    }
}