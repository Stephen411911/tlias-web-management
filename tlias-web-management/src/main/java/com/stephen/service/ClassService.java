package com.stephen.service;

import com.github.pagehelper.Page;
import com.stephen.pojo.ClassQueryParam;
import com.stephen.pojo.Clazz;
import com.stephen.pojo.PageResult;

import java.util.List;

public interface ClassService {
    PageResult page(ClassQueryParam classQueryParam);

    void add(Clazz clazz);

    Clazz getById(Integer id);

    void update(Clazz clazz);

    void delete(Integer id);

    List<Clazz> list();
}
