package com.ruoyi.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.domain.Hospitals;
import com.ruoyi.mapper.HospitalsMapper;
import com.ruoyi.service.HospitalsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public  class HospitalsServiceImpl extends ServiceImpl<HospitalsMapper, Hospitals> implements HospitalsService {
    @Override
    public List<Hospitals> selectHospitalsList(Hospitals hospitals) {

        if( hospitals.getHospitalName() != null  ){
        //如果不为空值  进行模糊查询查询
        QueryWrapper<Hospitals> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("hospital_name", hospitals.getHospitalName());

        return super.list(queryWrapper);
    }


        if( hospitals.getHospitalLevel() != null  ){
            //如果不为空值  进行模糊查询查询
            QueryWrapper<Hospitals> queryWrapper = new QueryWrapper<>();

            queryWrapper.like("hospital_level",hospitals.getHospitalLevel());

            return super.list(queryWrapper);
        }


        return super.list();
    }


    @Override
    public boolean removeById(List<Long> hospitalIds) {
       QueryWrapper<Hospitals> queryWrapper = new QueryWrapper<>();
       queryWrapper.in("hospital_id",hospitalIds);
       return super.remove(queryWrapper);
    }
}