package com.example.classattendance.controller;

import com.example.classattendance.entity.Result;
import com.example.classattendance.entity.Student;
import com.example.classattendance.entity.StudentQuery;
import com.example.classattendance.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/student")
@CrossOrigin
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/list")
    public Result<List<Student>> list() {
        return Result.success(studentService.findAll());
    }

    @PostMapping("/query")
    public Result<Object> query(@RequestBody StudentQuery query) {
        return Result.success(studentService.findByQuery(query));
    }

    @GetMapping("/class/{classId}")
    public Result<List<Student>> listByClass(@PathVariable Integer classId) {
        return Result.success(studentService.findByClassId(classId));
    }

    @GetMapping("/{id}")
    public Result<Student> get(@PathVariable Integer id) {
        return Result.success(studentService.findById(id));
    }

    @PostMapping
    public Result<Integer> add(@RequestBody Student student) {
        return Result.success(studentService.insert(student));
    }

    @PutMapping
    public Result<Integer> update(@RequestBody Student student) {
        return Result.success(studentService.update(student));
    }

    @DeleteMapping("/{id}")
    public Result<Integer> delete(@PathVariable Integer id) {
        return Result.success(studentService.deleteById(id));
    }
}
