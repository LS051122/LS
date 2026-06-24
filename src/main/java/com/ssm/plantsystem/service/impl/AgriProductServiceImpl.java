package com.ssm.plantsystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ssm.plantsystem.pojo.AgriProduct;
import com.ssm.plantsystem.mapper.AgriProductMapper;
import com.ssm.plantsystem.service.AgriProductService;
import org.springframework.stereotype.Service;

@Service
public class AgriProductServiceImpl extends ServiceImpl<AgriProductMapper, AgriProduct>
        implements AgriProductService {
}
