package com.ruoyi.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.domain.Hospitals;

import java.util.List;

public interface HospitalsService extends IService<Hospitals> {
    List<Hospitals> selectHospitalsList(Hospitals hospitals);
    boolean removeById(List<Long> hospitalIds);
}
