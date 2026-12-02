package org.example.seckillsystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("product")                 // 对应 product 表
public class Product {

    @TableId(type = IdType.AUTO)      // 主键，用数据库自增的值
    private Long id;

    private String productName;       // product_name：商品名
    private BigDecimal originalPrice; // original_price：原价
    private Integer status;           // status：0-下架 1-上架
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
