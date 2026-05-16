package com.stephen.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.stephen.mapper.EmpExprMapper;
import com.stephen.mapper.EmpMapper;
import com.stephen.pojo.*;
import com.stephen.service.EmpLogService;
import com.stephen.service.EmpService;
import com.stephen.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    @Autowired
    private EmpLogService empLogService;


    /**
     * 原始分页查询员工列表
     * @param page 当前页码
     * @param pageSize 每页记录数
     * @return 分页结果
     */
   /* @Override
    public PageResult<Emp> page(Integer page, Integer pageSize) {

        //1.调用mapper接口,查询总记录数
        Long total = empMapper.count();
        //2.调用mapper接口,查询结果列表
        Integer start = (page - 1) * pageSize;
        List<Emp> list = empMapper.list(start,pageSize);
        //3.封装结果PageResult对象
        PageResult<Emp> pageResult = new PageResult<>(total,list);
        return pageResult;
    }*/


    /*@Override
    public PageResult page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
        //1. 设置PageHelper分页参数
        PageHelper.startPage(page, pageSize);
        //2. 执行查询
        List<Emp> empList = empMapper.list(name, gender, begin, end);
        //3. 封装分页结果
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult(p.getTotal(), p.getResult());
    }*/


    /**
     * 基于pageHelper分页查询员工列表
     * @param empQueryParam 分页查询参数
     * @return 分页结果
     */
    /*    注意：
            - PageHelper实现分页查询时，SQL语句的结尾一定一定一定不要加分号(;).。
            - PageHelper只会对紧跟在其后的第一条SQL语句进行分页处理。*/
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //1.设置分页参数
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //2.执行查询
        List<Emp> empList = empMapper.list(empQueryParam);

        //3.解析查询结果并封装数据
        Page<Emp> p= (Page<Emp>)empList;//p是Page对象,包含了分页信息
        return new PageResult<Emp>(p.getTotal(),p.getResult());//getTotal()获取总记录数,getResult()获取结果列表
    }

    /**
     * 保存员工信息
     * @param emp 员工信息
     * @throws Exception 异常
     */
    //开启事务 -- 默认出现运行时异常RuntimeException,事务才会回滚
    @Transactional(rollbackFor = {Exception.class})//指定回滚的异常类型为Exception,即任意异常都会导致事务回滚
    @Override
    public void save(Emp emp) throws Exception {
        try {
            //1.保存员工基本信息到emp表中
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);//此处执行完insert方法后会主键回显,下方要为empId赋值


            //2.批量保存员工工作经历到emp_expr表中
            List<EmpExpr> exprList = emp.getExprList();
            if(!CollectionUtils.isEmpty(exprList)){
                //遍历集合,为每个工作经历设置empID为emp.id
                exprList.forEach(expr -> expr.setEmpId(emp.getId()));
                //批量插入工作经历记录
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            //3.保存员工日志到emp_log表中(需求:在新增员工信息时无论成功还是失败都要记录操作日志)
            EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"新增员工:"+emp);
            empLogService.insertLog(empLog);
        }


    }


    @Override
    @Transactional(rollbackFor = {Exception.class})
    public void deleteByIds(List<Integer> ids) {
        //1.批量删除员工基本信息
        empMapper.deleteByIds(ids);
        //2.根据员工的ID批量删除员工的工作经历信息
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    @Override
    public List<Emp> getAllEmps() {
        return empMapper.getAllEmps();
    }

    @Override
    public LoginInfo login(Emp emp) {
        Emp empLogin = empMapper.getUsernameAndPassword(emp);
        if(empLogin != null){
            //1. 生成JWT令牌
            Map<String,Object> dataMap = new HashMap<>();
            dataMap.put("id", empLogin.getId());
            dataMap.put("username", empLogin.getUsername());

            String jwt = JwtUtils.generateJwt(dataMap);

            LoginInfo loginInfo = new LoginInfo(empLogin.getId(), empLogin.getUsername(), empLogin.getName(), jwt);
            return loginInfo;
        }
        return null;
    }
}
