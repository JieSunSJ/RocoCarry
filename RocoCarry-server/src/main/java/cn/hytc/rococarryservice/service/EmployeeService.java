package cn.hytc.rococarryservice.service;

import cn.hytc.rococarrycommon.result.PageResult;
import cn.hytc.rococarrycommon.result.Result;
import cn.hytc.rococarrypojo.dto.EmployeeDTO;
import cn.hytc.rococarrypojo.dto.EmployeeLoginDTO;
import cn.hytc.rococarrypojo.dto.EmployeePageQueryDTO;
import cn.hytc.rococarrypojo.entity.Employee;

import java.util.List;

public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);
    /**
     * 新增员工
     */
    void save(EmployeeDTO employeeDTO);
    /**
     * 员工分页查询
     */
    PageResult pageQuery(EmployeePageQueryDTO employeePageQueryDTO);
    /**
     * 根据id更改员工状态
      * @param id
      * @param status
     * @return
     */
    void statusOrStop(Long id, Integer status);
}