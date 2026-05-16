package com.stephen.mapper;

import com.stephen.pojo.Emp;
import com.stephen.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

/**
 * 员工Mapper接口
 */
@Mapper
public interface EmpMapper {

    /**
     * 查询员工记录总数
     */
    //@Select("select count(*) from emp e inner join dept d on e.dept_id=d.id")
    //public Long count();

    /**
     * 分页查询员工记录列表
     */
    //@Select("select e.*,d.name as dept_name from emp e left join dept d on e.dept_id=d.id " +
    //"order by e.update_time desc limit #{start},#{pageSize}")
    //public List<Emp> list(Integer start, Integer pageSize);

    //-----------------------原始分页查询实现方式------------------------//

    //@Select("select e.*,d.name dept_name from emp e left join dept d on e.dept_id = d.id order by e.update_time desc")
    /**
     * 分页查询员工记录列表
     * 此处因sql语句较复杂,使用配置文件形式配置sql语句
     */
    public List<Emp> list(EmpQueryParam empQueryParam);

    /**
     * 插入员工记录
     * @param emp 员工记录
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")//主键回显,调用完insert方法后,emp.id会被赋值
    @Insert("insert into emp(username,name,gender,phone,job,salary,image,entry_date,dept_id,create_time,update_time) " +
            "values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    void deleteByIds(List<Integer> ids);


    Emp getById(Integer id);

    @MapKey("pos")
    List<Map<String,Object>> countEmpJobData();

    @MapKey("pos")
    List<Map> countEmpGenderData();

    List<Emp> getAllEmps();

    Emp getUsernameAndPassword(Emp emp);
}
