package com.ruoyi.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.domain.Departments;
import com.ruoyi.service.DoctorsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.DoctorsMapper;
import com.ruoyi.domain.Doctors;
import com.ruoyi.service.DoctorsService;

/**
 * 医生信息Service业务层处理
 *
 * @author ruoyi
 * @date 2025-07-08
 */
@Service
public class DoctorsServiceImpl implements DoctorsService
{
    @Autowired
    private DoctorsMapper doctorsMapper;

    /**
     * 查询医生信息
     *
     * @param doctorId 医生信息主键
     * @return 医生信息
     */
    @Override
    public Doctors selectDoctorsByDoctorId(Long doctorId)
    {
        return doctorsMapper.selectDoctorsByDoctorId(doctorId);
    }

    /**
     * 查询医生信息列表
     *
     * @param doctors 医生信息
     * @return 医生信息
     */
    @Override
    public List<Doctors> selectDoctorsList(Doctors doctors)
    {

        return doctorsMapper.selectDoctorsList(doctors);
    }

    /**
     * 新增医生信息
     *
     * @param doctors 医生信息
     * @return 结果
     */
    @Override
    public int insertDoctors(Doctors doctors)
    {
        doctors.setCreateTime(DateUtils.getNowDate());
        return doctorsMapper.insertDoctors(doctors);
    }

    /**
     * 修改医生信息
     *
     * @param doctors 医生信息
     * @return 结果
     */
    @Override
    public int updateDoctors(Doctors doctors)
    {
        doctors.setUpdateTime(DateUtils.getNowDate());
        return doctorsMapper.updateDoctors(doctors);
    }

    /**
     * 批量删除医生信息
     *
     * @param doctorIds 需要删除的医生信息主键
     * @return 结果
     */
    @Override
    public int deleteDoctorsByDoctorIds(Long[] doctorIds)
    {
        return doctorsMapper.deleteDoctorsByDoctorIds(doctorIds);
    }

    /**
     * 删除医生信息信息
     *
     * @param doctorId 医生信息主键
     * @return 结果
     */
    @Override
    public int deleteDoctorsByDoctorId(Long doctorId)
    {
        return doctorsMapper.deleteDoctorsByDoctorId(doctorId);
    }

    @Override
    public List<Doctors> getAllDoc(Long deptId) {
        return doctorsMapper.getDoctorsByDeptId(deptId);
    }
}
