package com.stephen.service;

import com.stephen.pojo.Emp;
import com.stephen.pojo.EmpQueryParam;
import com.stephen.pojo.LoginInfo;
import com.stephen.pojo.PageResult;

import java.util.List;

public interface EmpService {

    /**
     * 原始分页查询员工列表
     * @param page 当前页码
     * @param pageSize 每页记录数
     * @return 分页结果
     */
        //PageResult<Emp> page(Integer page, Integer pageSize);

    /**
     * 基于pageHelper分页查询员工列表
     * @param page 当前页码
     * @param pageSize 每页记录数
     * @return 分页结果
     */
    /*PageResult<Emp> page(Integer page, Integer pageSize);*/

    /**
     * 基于pageHelper分页查询员工列表
     * @param empQueryParam 分页查询参数
     * @return 分页结果
     */
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void save(Emp emp) throws Exception;

    void deleteByIds(List<Integer> ids);

    Emp getInfo(Integer id);

    List<Emp> getAllEmps();

    LoginInfo login(Emp emp);
}
