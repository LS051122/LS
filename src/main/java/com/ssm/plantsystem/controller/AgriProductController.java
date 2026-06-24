package com.ssm.plantsystem.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ssm.plantsystem.pojo.AgriProduct;
import com.ssm.plantsystem.service.AgriProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AgriProductController {

    private final AgriProductService agriProductService;

    /**
     * 分页查询（支持按名称模糊搜索）
     * http://localhost:8080/api/page
     */
    @GetMapping("/page")
    public Map<String, Object> page(@RequestParam(defaultValue = "1") Integer pageNo,
                                     @RequestParam(defaultValue = "10") Integer pageSize,
                                     @RequestParam(required = false) String name) {
        Page<AgriProduct> page = new Page<>(pageNo, pageSize);
        LambdaQueryWrapper<AgriProduct> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(name)) {
            wrapper.like(AgriProduct::getName, name);
        }
        wrapper.orderByDesc(AgriProduct::getUpdateTime);
        agriProductService.page(page, wrapper);

        Map<String, Object> result = new HashMap<>();
        result.put("list", page.getRecords());
        result.put("total", page.getTotal());
        return result;
    }
}
