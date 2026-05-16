package com.stephen.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 工作经历
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpExpr {
    private Integer id; //ID
    private Integer empId; //员工ID; //主键回显,调用完insert方法后,empId会被赋值
    private LocalDate begin; //开始时间
    private LocalDate end; //结束时间
    private String company; //公司名称
    private String job; //职位
}
//在传参的时候前端只传递begin,end,company,job;id是主键自增,empId是主键回显
