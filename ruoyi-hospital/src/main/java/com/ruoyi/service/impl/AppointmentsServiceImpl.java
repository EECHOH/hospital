package com.ruoyi.service.impl;


import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mapper.AppointmentsMapper;
import com.ruoyi.domain.Appointments;
import com.ruoyi.service.AppointmentsService;

/**
 * 预约信息Service业务层处理
 *
 * @author ruoyi
 * @date 2025-07-07
 */
@Service
public class AppointmentsServiceImpl implements AppointmentsService
{
   @Autowired
   private AppointmentsMapper appointmentsMapper;

    /**
     * 查询预约信息
     *
     * @param appointmentId 预约信息主键
     * @return 预约信息
     */
    @Override
    public Appointments selectAppointmentsByAppointmentId(String appointmentId)
    {
        return appointmentsMapper.selectAppointmentsByAppointmentId(appointmentId);
    }

    /**
     * 查询预约信息列表
     *
     * @param appointments 预约信息
     * @return 预约信息
     */
    @Override
    public List<Appointments> selectAppointmentsList(Appointments appointments)
    {
        return appointmentsMapper.selectAppointmentsList(appointments);
    }

    /**
     * 新增预约信息
     *
     * @param appointments 预约信息
     * @return 结果
     */
    @Override
    public int insertAppointments(Appointments appointments)
    {
        if(appointments.getAppointmentId()==null){
            appointments.setAppointmentId(java.util.UUID.randomUUID().toString());
        }
        appointments.setCreateTime(DateUtils.getNowDate());
        return appointmentsMapper.insertAppointments(appointments);
    }

    /**
     * 修改预约信息
     *
     * @param appointments 预约信息
     * @return 结果
     */
    @Override
    public int updateAppointments(Appointments appointments)
    {
        appointments.setUpdateTime(DateUtils.getNowDate());
        return appointmentsMapper.updateAppointments(appointments);
    }

    /**
     * 批量删除预约信息
     *
     * @param appointmentIds 需要删除的预约信息主键
     * @return 结果
     */
    @Override
    public int deleteAppointmentsByAppointmentIds(String[] appointmentIds)
    {
        return appointmentsMapper.deleteAppointmentsByAppointmentIds(appointmentIds);
    }

    /**
     * 删除预约信息信息
     *
     * @param appointmentId 预约信息主键
     * @return 结果
     */
    @Override
    public int deleteAppointmentsByAppointmentId(String appointmentId)
    {
        return appointmentsMapper.deleteAppointmentsByAppointmentId(appointmentId);
    }
}

