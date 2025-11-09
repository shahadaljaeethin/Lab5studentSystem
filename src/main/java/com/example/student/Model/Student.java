package com.example.student.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {
private String name,ID,degree;
private double GPA;
private int age;
}
