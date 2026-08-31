package cn.hytc.rococarryservice.controller.admin;


import cn.hytc.rococarrycommon.constant.JwtClaimsConstant;
import cn.hytc.rococarrycommon.properties.JwtProperties;
import cn.hytc.rococarrycommon.result.PageResult;
import cn.hytc.rococarrycommon.result.Result;
import cn.hytc.rococarrycommon.utils.JwtUtil;
import cn.hytc.rococarrypojo.dto.EmployeeDTO;
import cn.hytc.rococarrypojo.dto.EmployeeLoginDTO;
import cn.hytc.rococarrypojo.dto.EmployeePageQueryDTO;
import cn.hytc.rococarrypojo.entity.Employee;
import cn.hytc.rococarrypojo.vo.EmployeeLoginVO;
import cn.hytc.rococarryservice.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 员工管理
 */
@RestController
@RequestMapping("/admin/employee")
@Slf4j
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 登录
     *
     * @param employeeLoginDTO
     * @return
     */
    @PostMapping("/login")
    public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
        log.info("员工登录：{}", employeeLoginDTO);

        Employee employee = employeeService.login(employeeLoginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, employee.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
                .id(employee.getId())
                .userName(employee.getUsername())
                .name(employee.getName())
                .token(token)
                .build();

        return Result.success(employeeLoginVO);
    }

    /**
     * 退出
     *
     * @return
     */
    @PostMapping("/logout")
    public Result<String> logout() {
        return Result.success();
    }
    /**
     * 新增打手
     */
    @PostMapping("/save")
    public Result save(@RequestBody EmployeeDTO employeeDTO) {
        log.info("新增打手：{}", employeeDTO);
        System.out.println("当前线程的id"+Thread.currentThread().getId());
        employeeService.save(employeeDTO);
        return Result.success();
    }
    /**
     * 分页查询打手
     **/
    @GetMapping("/page")
    public Result page( EmployeePageQueryDTO employeePageQueryDTO) {
        log.info("分页查询打手：{}", employeePageQueryDTO);
        PageResult pageResult = employeeService.pageQuery(employeePageQueryDTO);
        return Result.success(pageResult);
    }
    /**
     * 启用禁用员工账号
     */
    @PostMapping("/status/{status}")
    public Result statusOrStop(@PathVariable("status") Integer status, Long id) {
        log.info("启用禁用员工账号：{},{}", status, id);
        employeeService.statusOrStop(id, status);
        return Result.success();
    }

}