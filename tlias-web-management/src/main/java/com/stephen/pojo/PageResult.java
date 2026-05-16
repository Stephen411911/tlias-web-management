package com.stephen.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 分页结果类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResult <T>{
    private Long total;//数据库中符合查询条件的记录总行数（不是当前页的行数）
    private List<T> rows;//当前这一页实际要展示的数据集合,泛型填要查询的数据类型,如班级 部门
}
