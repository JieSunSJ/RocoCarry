package cn.hytc.rococarryservice.service.impl;

import cn.hytc.rococarrycommon.constant.MessageConstant;
import cn.hytc.rococarrycommon.constant.PasswordConstant;
import cn.hytc.rococarrycommon.constant.StatusConstant;
import cn.hytc.rococarrycommon.context.BaseContext;
import cn.hytc.rococarrycommon.exception.AccountLockedException;
import cn.hytc.rococarrycommon.exception.AccountNotFoundException;
import cn.hytc.rococarrycommon.exception.PasswordErrorException;
import cn.hytc.rococarrycommon.result.PageResult;
import cn.hytc.rococarrycommon.result.Result;
import cn.hytc.rococarrypojo.dto.EmployeeDTO;
import cn.hytc.rococarrypojo.dto.EmployeeLoginDTO;
import cn.hytc.rococarrypojo.dto.EmployeePageQueryDTO;
import cn.hytc.rococarrypojo.entity.Employee;
import cn.hytc.rococarryservice.mapper.EmployeeMapper;
import cn.hytc.rococarryservice.service.EmployeeService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.time.LocalDateTime;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    /**
     * 员工登录
     *
     * @param employeeLoginDTO
     * @return
     */
    public Employee login(EmployeeLoginDTO employeeLoginDTO) {
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        //1、根据用户名查询数据库中的数据
        Employee employee = employeeMapper.getByUsername(username);

        //2、处理各种异常情况（用户名不存在、密码不对、账号被锁定）
        if (employee == null) {
            //账号不存在
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }

        //密码比对
        // 对前端传过来的密码进行MD5加密
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!password.equals(employee.getPassword())) {
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        if (employee.getStatus() == StatusConstant.DISABLE) {
            //账号被锁定
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }

        //3、返回实体对象
        return employee;
    }

    public void save(EmployeeDTO employeeDTO) {
        System.out.println("当前线程的id"+Thread.currentThread().getId());
        //1、拷贝对象
        Employee Employee = new Employee();
        BeanUtils.copyProperties(employeeDTO, Employee);
        //拷贝对象
        BeanUtils.copyProperties(Employee, Employee);
        //设置默认值
        Employee.setCreateTime(LocalDateTime.now());
        Employee.setStatus(StatusConstant.ENABLE);
        Employee.setCreateUser(BaseContext.getCurrentId());
        Employee.setUpdateUser(BaseContext.getCurrentId());
        Employee.setUpdateTime(LocalDateTime.now());
        BaseContext.removeCurrentId();
        //将明文密码进行MD5加密处理
        Employee.setPassword(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));
        employeeMapper.insert(Employee);

    }
    public PageResult pageQuery(EmployeePageQueryDTO employeePageQueryDTO) {
        //开启分页查询
        PageHelper.startPage(employeePageQueryDTO.getPage(), employeePageQueryDTO.getPageSize());
        //执行分页查询
        Page<Employee> page = employeeMapper.pageQuery(employeePageQueryDTO);
        //封装分页结果
        return new PageResult(page.getTotal(), page.getResult());
    }
    public void statusOrStop(Long id, Integer status) {
        Employee employee = Employee.builder()
                .id(id)
                .status(status)
                .build();
        employeeMapper.updateStatus(employee);
    }

}