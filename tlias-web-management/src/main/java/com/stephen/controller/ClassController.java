package com.stephen.controller;

import com.stephen.mapper.EmpMapper;
import com.stephen.pojo.*;
import com.stephen.service.ClassService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClassController {
    @Autowired
    private ClassService classService;
    /*
    * 条件分页查询班级列表*/
    @GetMapping
    public Result page(ClassQueryParam classQueryParam){
        log.info("分页查询:{}",classQueryParam);
        PageResult<Clazz> pageResult = classService.page(classQueryParam);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("删除部门:{}",id);
        classService.delete(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Clazz clazz){
        log.info("添加班级信息");
        classService.add(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("查询id:{}",id);
        Clazz c = classService.getById(id);
        return Result.success(c);
    }

    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        log.info("修改班级的数据信息");
        classService.update(clazz);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(){
        log.info("查询所有班级信息");
        List<Clazz> list= classService.list();
        return Result.success(list);
    }
}
