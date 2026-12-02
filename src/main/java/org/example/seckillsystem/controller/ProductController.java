package org.example.seckillsystem.controller;

import lombok.RequiredArgsConstructor;
import org.example.seckillsystem.common.Result;
import org.example.seckillsystem.common.ResultCode;
import org.example.seckillsystem.entity.Product;
import org.example.seckillsystem.mapper.ProductMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductMapper productMapper;

    @GetMapping("/product/{id}")
    public Result<Product> getProduct(@PathVariable("id") Long id) {
        Product product = productMapper.selectById(id);
        if (product == null) {
            return Result.fail(ResultCode.PRODUCT_NOT_FOUND);
        }
        return Result.ok(product);
    }
}
