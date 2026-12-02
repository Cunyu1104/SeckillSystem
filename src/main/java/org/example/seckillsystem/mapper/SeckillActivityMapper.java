package org.example.seckillsystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.example.seckillsystem.entity.SeckillActivity;

// 继承 BaseMapper，就自动有了 selectById、insert、updateById、deleteById 等方法
public interface SeckillActivityMapper extends BaseMapper<SeckillActivity> {
}
