package com.stephen.service.impl;

import com.stephen.mapper.EmpMapper;
import com.stephen.mapper.StudentMapper;
import com.stephen.pojo.ClassOption;
import com.stephen.pojo.DegreeOption;
import com.stephen.pojo.JobOption;
import com.stephen.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobOption getEmpJobData() {
        List<Map<String, Object>> list = empMapper.countEmpJobData();
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("total")).toList();
        return new JobOption(jobList,dataList);
    }

    @Override
    public List<Map> getEmpGenderData() {
        List<Map> maps = empMapper.countEmpGenderData();
        return maps;
    }

    @Override
    public ClassOption getStudentCountData() {
        List<Map<String,Object>> list=studentMapper.getStudentCountData();
        List<Object> clazzList=list.stream().map(dataMap -> dataMap.get("clazz")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("total")).toList();
        return new ClassOption(clazzList,dataList);
    }

    @Override
    public List<Map<String,Object>> getStudentDegreeData() {
        List<Map<String,Object>> list=studentMapper.getStudentDegreeData();
        return list;
    }
}
