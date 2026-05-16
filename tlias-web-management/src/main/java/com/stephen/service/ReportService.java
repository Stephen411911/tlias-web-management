package com.stephen.service;

import com.stephen.pojo.ClassOption;
import com.stephen.pojo.DegreeOption;
import com.stephen.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {

    /*
    * 统计各个职位的员工人数
    * */
    JobOption getEmpJobData();

    List<Map> getEmpGenderData();

    ClassOption getStudentCountData();

    List<Map<String,Object>> getStudentDegreeData();

}
