package com.stephen.service.impl;

import com.stephen.mapper.EmpLogMapper;
import com.stephen.pojo.EmpLog;
import com.stephen.service.EmpLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmpLogServiceImpl implements EmpLogService {

    @Autowired
    private EmpLogMapper empLogMapper;

    /**
     * 插入员工日志记录
     * @param empLog 员工日志记录
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)//需要在一个新的事务运行,确保日志记录独立于主事务
    @Override
    public void insertLog(EmpLog empLog) {
        empLogMapper.insert(empLog);
    }
}
