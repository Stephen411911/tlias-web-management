package com.stephen.mapper;

import com.stephen.pojo.ClassQueryParam;
import com.stephen.pojo.Clazz;
import com.stephen.pojo.Emp;
import com.stephen.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClassMapper {
    /*条件分页查询*/
    public List<Clazz> page(ClassQueryParam classQueryParam);
    /*添加班级*/
    void add(Clazz clazz);

    Clazz getById(Integer id);

    void update(Clazz clazz);

    void delete(Integer id);

    Integer countById(Integer id);

    List<Clazz> list();
}
