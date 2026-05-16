package com.stephen.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.stephen.exception.BusinessException;
import com.stephen.mapper.StudentMapper;
import com.stephen.pojo.PageResult;
import com.stephen.pojo.Student;
import com.stephen.pojo.StudentQueryParam;
import com.stephen.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult page(StudentQueryParam studentQueryParam) {
        //1.设置分页参数
        PageHelper.startPage(studentQueryParam.getPage(),studentQueryParam.getPageSize());
        //2.执行查询
        List<Student> page= studentMapper.page(studentQueryParam);
        //3.解析查询结果并封装数据
        Page<Student> p=(Page<Student>)page;
        return new PageResult(p.getTotal(),p.getResult());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(Student student) {
        if(student==null){
            throw new BusinessException("学生数据不能为空");
        }
        LocalDateTime now = LocalDateTime.now();
        student.setCreateTime(now);
        student.setUpdateTime(now);
        studentMapper.add(student);
    }

    @Override
    public Student getById(Integer id) {
        if (id == null) {
            throw new BusinessException("ID不能为空");
        }
        Student s = studentMapper.getById(id);
        if(s==null){
            throw new BusinessException("查询的学生信息不存在");
        }
        return s;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Student student) {
        //1.校验前端传入的数据是否有问题
        if(student==null||student.getId()==null){
            throw new BusinessException("学生信息不全,无法更新");
        }
        //2.校验在数据库中是否存在
        if(studentMapper.getById(student.getId())==null){
            throw new BusinessException("要修改的学生不存在");
        }
        //3.更新时间戳
        LocalDateTime now = LocalDateTime.now();
        student.setUpdateTime(now);
        studentMapper.update(student);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteByIds(Integer[] ids) {
        // 1. 防御性判断：数组为空时不执行任何操作，直接返回
        if (ids == null || ids.length == 0) {
            return;
        }
        studentMapper.deleteByIds(ids);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void violatiion(Integer id, Integer score) {
        //1.根据已有函数获取并判断学生对象
        Student s = this.getById(id);//复用已经写好的判空逻辑，让 violation 方法更短更清晰
        if(s==null){
            throw new BusinessException("学生不存在");
        }
        //2.参数校验
        if (score == null || score <= 0) {
            throw new BusinessException("违纪分数必须大于0");
        }
        //3.为学生对象赋值,更新违纪分数和增加违纪次数
        s.setUpdateTime(LocalDateTime.now());
        short newScore= (short) (score.shortValue()+s.getViolationScore());
        s.setViolationScore(newScore);
        short newViolationCount=(short)(s.getViolationCount()+1);
        s.setViolationCount(newViolationCount);
        //4.更新学生对象
        studentMapper.update(s);
    }
}
