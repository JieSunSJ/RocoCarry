package cn.hytc.rococarryservice.mapper;

import cn.hytc.rococarrypojo.dto.EmployeePageQueryDTO;
import cn.hytc.rococarrypojo.entity.Employee;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface EmployeeMapper {

    /**
     * 根据用户名查询员工
     * @param username
     * @return
     */
    @Select("select * from employee where username = #{username}")
    Employee getByUsername(String username);
    /**
     * 新增员工
     * @param employee
     */
    @Insert("insert into employee (username, password, name, phone, sex, id_number, status, create_time) " +
            "values (#{username}, #{password}, #{name}, #{phone}, #{sex}, #{idNumber}, #{status}, #{createTime})")
    void insert(Employee employee);
    /**
     * 查询员工
     * @return
     */
    Page<Employee> pageQuery(EmployeePageQueryDTO employeePageQueryDTO);
    /**
     * 根据id更改员工状态
     * @return
     */
    void updateStatus(Employee employee);
}
