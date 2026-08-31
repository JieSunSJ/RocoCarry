package cn.hytc.rococarryservice.service;

import cn.hytc.rococarrypojo.dto.EmployeeDTO;
import cn.hytc.rococarrypojo.dto.EmployeeLoginDTO;
import cn.hytc.rococarrypojo.entity.Employee;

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
}