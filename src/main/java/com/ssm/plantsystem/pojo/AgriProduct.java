package com.ssm.plantsystem.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("agri_product")
public class AgriProduct {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String category;
    private String origin;
    private BigDecimal price;
    private Integer stock;
    private String unit;
    private Integer status;
    private String description;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
