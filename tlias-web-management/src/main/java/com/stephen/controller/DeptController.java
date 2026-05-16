package com.stephen.controller;

import com.stephen.pojo.Dept;
import com.stephen.pojo.Result;
import com.stephen.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j//日志记录器,记录器名为log
@RestController
@RequestMapping("/depts")
public class DeptController {

    /**
     * 日志记录器
     */
    //private final Logger log= LoggerFactory.getLogger(DeptController.class);//这句代码是固定的

    @Autowired
    private DeptService deptService;


    @GetMapping
    public Result list(){
        log.info("查询所有部门信息");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    @DeleteMapping
    public Result deleteById(Integer id){
        log.info("根据id删除部门, id=" + id);
        deptService.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Dept dept){
        log.info("添加部门, dept={}", dept);
        deptService.add(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("根据id查询部门信息, {}", id);   //{}表示占位符,有几个占位符就传递几个参数
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    @PutMapping
    public Result update(@RequestBody Dept dept){//传入id和name
        log.info("更新部门信息, {}", dept);
        deptService.update(dept);
        return Result.success();
    }



}
