package com.ruoyi.domain;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.uuid.UUID;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;

/**
 * 预约信息对象 appointments
 *
 * @author ruoyi
 * @date 2025-07-07
 */
public class Appointments extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 预约表（UUID生成） */
    private String appointmentId;

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    @Excel(name = "所属科室名称")
    @TableField(exist = false)
    public String deptName;

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    @Excel(name = "所属医院名称")
    @TableField(exist = false)
    public String hospitalName;

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    @Excel(name = "所属医生名称")
    @TableField(exist = false)
    public String doctorName;

    /** 患者名称 */
    @Excel(name = "患者名称")
    private String patientName;

    /** 身份证号 */
    @Excel(name = "身份证号")
    private String idCard;

    public long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(long doctorId) {
        this.doctorId = doctorId;
    }

    /** 医生名称 */
    @Excel(name = "医生ID")
    private long doctorId;

    public long getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(long hospitalId) {
        this.hospitalId = hospitalId;
    }

    /** 医院名称 */
    @Excel(name = "医院Id")
    private long hospitalId;


    public long getDeptId() {
        return deptId;
    }

    public void setDeptId(long deptId) {
        this.deptId = deptId;
    }

    /** 科室名称 */
    @Excel(name = "科室Id")
    private long deptId;



    /** 就诊时段 */
    @Excel(name = "就诊时段")
    private String timeSlot;

    /** 取消原因 */
    @Excel(name = "取消原因")
    private String cancelReason;

    public void setAppointmentId(String appointmentId)
    {
        this.appointmentId = appointmentId;
    }

    public String getAppointmentId()
    {
        return appointmentId;
    }

    public void setPatientName(String patientName)
    {
        this.patientName = patientName;
    }

    public String getPatientName()
    {
        return patientName;
    }

    public void setIdCard(String idCard)
    {
        this.idCard = idCard;
    }

    public String getIdCard()
    {
        return idCard;
    }



    public void setTimeSlot(String timeSlot)
    {
        this.timeSlot = timeSlot;
    }

    public String getTimeSlot()
    {
        return timeSlot;
    }

    public void setCancelReason(String cancelReason)
    {
        this.cancelReason = cancelReason;
    }

    public String getCancelReason()
    {
        return cancelReason;
    }

    @Override
    public String toString() {
        return "Appointments{" +
                "appointmentId='" + appointmentId + '\'' +
                ", patientName='" + patientName + '\'' +
                ", idCard='" + idCard + '\'' +
                ", doctorId=" + doctorId +
                ", hospitalId=" + hospitalId +
                ", deptId=" + deptId +
                ", timeSlot='" + timeSlot + '\'' +
                ", cancelReason='" + cancelReason + '\'' +
                '}';
    }
}
