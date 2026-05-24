package com.example.classattendance.service;

import com.example.classattendance.entity.Student;
import com.example.classattendance.entity.StudentQuery;
import com.example.classattendance.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentMapper studentMapper;

    public List<Student> findByQuery(StudentQuery query) {
        return studentMapper.findByQuery(query);
    }

    public List<Student> findAll() {
        return studentMapper.findAll();
    }

    public List<Student> findByClassId(Integer classId) {
        return studentMapper.findByClassId(classId);
    }

    public Student findById(Integer id) {
        return studentMapper.findById(id);
    }

    public int insert(Student student) {
        return studentMapper.insert(student);
    }

    public int update(Student student) {
        return studentMapper.update(student);
    }

    public int deleteById(Integer id) {
        return studentMapper.deleteById(id);
    }
}
