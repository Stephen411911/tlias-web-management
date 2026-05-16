package com.stephen.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.stephen.exception.BusinessException;
import com.stephen.mapper.ClassMapper;
import com.stephen.pojo.*;
import com.stephen.service.ClassService;
import com.stephen.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClassServiceImpl implements ClassService {
    @Autowired
    private ClassMapper classMapper;

    /*    注意：
        - PageHelper实现分页查询时，SQL语句的结尾一定一定一定不要加分号(;).。
        - PageHelper只会对紧跟在其后的第一条SQL语句进行分页处理。*/
    @Override
    public PageResult page(ClassQueryParam classQueryParam) {
        //1.设置分页参数
        PageHelper.startPage(classQueryParam.getPage(),classQueryParam.getPageSize());
        //2.执行查询
        List<Clazz> classList = classMapper.page(classQueryParam);
        //3.遍历列表,为status赋值
        LocalDate now = LocalDate.now();
        classList.forEach(item->{
            if(item.getEndDate()!=null&& now.isAfter(item.getEndDate()))
                item.setStatus("已结课");
            else if(item.getBeginDate()!=null&&now.isBefore(item.getBeginDate()))
                item.setStatus("未开班");
            else
                item.setStatus("在读中");
        });
        //4.解析查询结果并封装数据
        Page<Clazz> p=(Page<Clazz>) classList;
        return new PageResult(p.getTotal(),p.getResult());
    }

    @Override
    public void add(Clazz clazz) {
        //1.设置创建时间和更新时间
        LocalDateTime now = LocalDateTime.now();
        clazz.setCreateTime(now);
        clazz.setUpdateTime(now);
        //2.调用mapper
        classMapper.add(clazz);

    }

    @Override
    public Clazz getById(Integer id) {
        return classMapper.getById(id);
    }

    @Override
    public void update(Clazz clazz) {
        LocalDateTime now = LocalDateTime.now();
        clazz.setUpdateTime(now);
        classMapper.update(clazz);
    }

    /*要求若该班级下有学生,就要报异常信息,不可删除该班级*/
    @Override
    public void delete(Integer id) {
        //1.查询该班级下的学生数量
        Integer count=classMapper.countById(id);
        //2.判断该班级下是否有学生,若有则不允许删除
        if(count>0){
            // 主动抛出自定义异常，并传入错误信息
            throw new BusinessException("班级下有学员,不可以直接删除噢~");
        }
        //3.如果班级下无学生,则正常删除该班级
        classMapper.delete(id);
    }

    @Override
    public List<Clazz> list() {
        List<Clazz> list=classMapper.list();
        return list;
    }


}
