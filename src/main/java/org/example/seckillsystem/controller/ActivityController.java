package org.example.seckillsystem.controller;

import lombok.RequiredArgsConstructor;
import org.example.seckillsystem.common.Result;
import org.example.seckillsystem.common.ResultCode;
import org.example.seckillsystem.entity.SeckillActivity;
import org.example.seckillsystem.mapper.SeckillActivityMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor   // Lombok：给 final 字段生成构造方法
public class ActivityController {

    private final SeckillActivityMapper activityMapper;   // 由 Spring 传进来，不用 new

    @GetMapping("/activity/{id}")
    public Result<SeckillActivity> getActivity(@PathVariable("id") Long id) {
        SeckillActivity activity = activityMapper.selectById(id);   // 按主键查一行，查不到返回 null
        if (activity == null) {
            return Result.fail(ResultCode.ACTIVITY_NOT_FOUND);
        }
        return Result.ok(activity);
    }
}
