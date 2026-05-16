package com.stephen.service;

import com.stephen.pojo.Dept;

import java.util.List;


public interface DeptService {
    /**
     * 查询所有部门信息
     * @return 部门列表
     */
    List<Dept> findAll();
    /**
     * 根据id删除部门
     * @param id 部门id
     */
    void deleteById(Integer id);
    /**
     * 添加部门
     * @param dept 部门信息
     */
    void add(Dept dept);
    /**
     * 根据id查询部门信息
     * @param id 部门id
     * @return 部门信息
     */
    Dept getById(Integer id);
    /**
     * 更新部门信息
     * @param dept 部门信息
     */
    void update(Dept dept);
}
