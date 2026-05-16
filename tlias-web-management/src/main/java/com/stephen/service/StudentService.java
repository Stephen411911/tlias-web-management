package com.stephen.service;

import com.stephen.pojo.ClassOption;
import com.stephen.pojo.PageResult;
import com.stephen.pojo.Student;
import com.stephen.pojo.StudentQueryParam;

public interface StudentService {

    PageResult page(StudentQueryParam studentQueryParam);

    void add(Student student);

    Student getById(Integer id);

    void update(Student student);

    void deleteByIds(Integer[] ids);

    void violatiion(Integer id, Integer score);
}
