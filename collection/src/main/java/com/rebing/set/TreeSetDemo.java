package com.rebing.set;

import com.rebing.entity.Student;

import java.util.Comparator;
import java.util.TreeSet;
//方法二：比较构造器
public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Student> students = new TreeSet<>(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return Double.compare(o1.getHeight(), o2.getHeight());
            }
        });
        students.add(new Student("小明",18,180.01));
        students.add(new Student("小明",19,190.01));
        students.add(new Student("小明",16,170.01));
        System.out .println(students);
    }
}
