package com.sky.controller.user;

import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController("UserShopController")
@RequestMapping("/user/shop")
@Slf4j
@Api(tags = "商家信息管理")
public class ShopController {

    @Autowired
    private RedisTemplate redisTemplate;


    @GetMapping
    @ApiOperation("获取营业状态")
    public Result getStatus(){
        return Result.success((Integer) redisTemplate.opsForValue().get("SHOP_STATUS"));
    }



}
