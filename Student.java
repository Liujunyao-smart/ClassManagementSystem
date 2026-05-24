package com.example.classattendance.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Student {
    private Integer id;
    private String studentNo;
    private String name;
    private String gender;
    private Integer classId;
    private String phone;
    private Date createTime;
}
