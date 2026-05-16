package com.stephen.mapper;

import com.stephen.pojo.Student;
import com.stephen.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    List<Student> page(StudentQueryParam studentQueryParam);

    void add(Student student);

    Student getById(Integer id);

    void update(Student student);

    void deleteByIds(Integer[] ids);


    @MapKey("")
    List<Map<String, Object>> getStudentCountData();

    @MapKey("")
    List<Map<String, Object>> getStudentDegreeData();
}
