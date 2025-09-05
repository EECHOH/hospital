package com.ruoyi.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.domain.Departments;
import com.ruoyi.domain.Hospitals;
import com.ruoyi.mapper.DepartmentsMapper;
import com.ruoyi.service.DepartmentsService;
import com.ruoyi.service.HospitalsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentsServiceImpl extends ServiceImpl<DepartmentsMapper, Departments> implements DepartmentsService {

    @Autowired
    private HospitalsService hospitalsService;

    @Override
    public List<Departments> getAllDepartments(long hospitalId) {
        QueryWrapper<Departments> queryWrapperD = new QueryWrapper<>();
        queryWrapperD.eq("hospital_id", hospitalId);
        return super.list(queryWrapperD);

    }

    @Override
    public List<Departments> selectDepartmentsList(Departments departments) {
        ArrayList<Departments> departmentsList = new ArrayList<>();
        if (departments.getDeptId() != null) {
            List<Departments> list = super.list();
            setList(departmentsList, list);
            return departmentsList;
        }
        if(departments.getDeptName() == null){
            List<Departments> list = super.list();
            setList(departmentsList, list);
            return departmentsList;
        }
        String deptName = departments.getDeptName();
        LambdaQueryWrapper<Departments> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.like(Departments::getDeptName, deptName);
        List<Departments> list = super.list(lambdaQueryWrapper);
        setList(departmentsList, list);
        return departmentsList;
    }

    //获取医院名称将其封装到部门
    public void setList(ArrayList<Departments> departmentsList, List<Departments> list) {
        list.forEach(department -> {
            //获取医院的ID
            Integer hospitalId = department.getHospitalId();
            Hospitals hospitals = hospitalsService.getOne(new QueryWrapper<Hospitals>().eq("hospital_id", hospitalId));
            department.setHospitalName(hospitals.getHospitalName());
            departmentsList.add(department);

        });

    }

    @Override
    public Departments selectDepartmentsByDeptId(Long deptId) {
        return super.getOne(new QueryWrapper<Departments>().eq("dept_id", deptId));

    }

    @Override
    public boolean insertDepartments(Departments departments) {

        return super.save(departments);
    }

    @Override
    public boolean updateDepartments(Departments departments) {
        return super.update(departments, new QueryWrapper<Departments>().eq("dept_id", departments.getDeptId()));
    }

    @Override
    public boolean deleteDepartmentsByDeptIds(Long[] deptIds) {
        QueryWrapper<Departments> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("dept_id",deptIds);
        return super.remove(queryWrapper);
    }
}
