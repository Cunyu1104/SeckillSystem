package org.example.seckillsystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data                                // getter/setter：MyBatis-Plus 填数据、Jackson 转 JSON 都要用
@TableName("seckill_activity")       // 对应哪张表
public class SeckillActivity {

    @TableId(type = IdType.AUTO)     // 主键，用数据库自增的值
    private Long id;

    private Long productId;          // product_id：卖的是哪个商品
    private BigDecimal seckillPrice; // seckill_price：秒杀价
    private Integer seckillStock;    // seckill_stock：剩余库存
    private Integer totalStock;      // total_stock：总库存
    private LocalDateTime startTime; // start_time：开抢时间
    private LocalDateTime endTime;   // end_time：结束时间
    private Integer status;          // status：0-未开始 1-进行中 2-已结束 3-已下架
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
