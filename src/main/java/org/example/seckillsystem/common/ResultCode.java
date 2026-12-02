package org.example.seckillsystem.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCode {
    SUCCESS(200, "成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录或登录已过期"),
    SERVER_ERROR(500, "系统繁忙，请稍后重试"),
    ACTIVITY_NOT_FOUND(1001, "秒杀活动不存在"),   // 新增
    SOLD_OUT(1004, "手慢了，商品已售罄"),
    PRODUCT_NOT_FOUND(1007, "商品不存在或已下架");  // 新增：它现在是最后一个，用分号

    private final int code;
    private final String message;

//    ResultCode(int code, String message) {
//        this.code = code;
//        this.message = message;
//    }
//
//    public int getCode() {
//        return code;
//    }
//
//    public String getMessage() {
//        return message;
//    }
}
