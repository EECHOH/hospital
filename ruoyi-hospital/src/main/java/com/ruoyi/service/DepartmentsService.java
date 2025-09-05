package com.ruoyi.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.domain.Departments;

import java.util.List;

public interface DepartmentsService extends IService<Departments> {


    List<Departments> getAllDepartments(long hospitalId);

    List<Departments> selectDepartmentsList(Departments departments);

    Departments selectDepartmentsByDeptId(Long deptId);

    boolean insertDepartments(Departments departments);

    boolean updateDepartments(Departments departments);

    boolean deleteDepartmentsByDeptIds(Long[] deptIds);
}
