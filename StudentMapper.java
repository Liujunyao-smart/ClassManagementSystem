package com.example.classattendance.mapper;

import com.example.classattendance.entity.Student;
import com.example.classattendance.entity.StudentQuery;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface StudentMapper {

    List<Student> findByQuery(StudentQuery query);

    @Select("SELECT * FROM student ORDER BY id DESC")
    List<Student> findAll();

    @Select("SELECT * FROM student WHERE class_id = #{classId} ORDER BY student_no")
    List<Student> findByClassId(Integer classId);

    @Select("SELECT * FROM student WHERE id = #{id}")
    Student findById(Integer id);

    @Insert("INSERT INTO student(student_no, name, gender, class_id, phone, create_time) " +
            "VALUES(#{studentNo}, #{name}, #{gender}, #{classId}, #{phone}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Student student);

    @Update("UPDATE student SET student_no=#{studentNo}, name=#{name}, gender=#{gender}, " +
            "class_id=#{classId}, phone=#{phone} WHERE id=#{id}")
    int update(Student student);

    @Delete("DELETE FROM student WHERE id = #{id}")
    int deleteById(Integer id);
}
