package com.stephen.controller;


import com.stephen.pojo.Emp;
import com.stephen.pojo.EmpQueryParam;
import com.stephen.pojo.PageResult;
import com.stephen.pojo.Result;
import com.stephen.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    /**
     * 分页查询员工记录列表
     */
    /*@GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer pageSize){
        log.info("分页查询:{},{}",page,pageSize);
        PageResult<Emp> pageResult = empService.page(page,pageSize);
        return Result.success(pageResult);
    }*/

    @GetMapping("/list")
    public Result getAllEmps(){
        log.info("查询全部员工信息");
        List<Emp> allEmps = empService.getAllEmps();
        return Result.success(allEmps);
    }

    @GetMapping
    public Result page(EmpQueryParam empQueryParam){
        log.info("分页查询:{}",empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result save(@RequestBody Emp emp) throws Exception {
        log.info("请求参数emp:{}",emp);
        empService.save(emp);
        return Result.success();
    }

    /*批量删除员工    */
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) throws Exception {
        log.info("批量删除员工:ids={}",ids);
        empService.deleteByIds(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据id查询员工:{}",id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }
}
