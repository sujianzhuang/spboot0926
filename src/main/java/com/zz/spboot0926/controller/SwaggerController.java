package com.zz.spboot0926.controller;

import com.zz.spboot0926.config.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("swagger")
// @Api(value = "Swagger3在线接口文档")  swagger2使用value
@Api(tags = "读取用户信息")  //swagger3使用 tags
public class SwaggerController {

    @GetMapping("/get/{id}")
    @ApiOperation(value = "根据用户唯一标识获取用户信息")
    public R getUserInfo(@PathVariable @ApiParam(value = "用户唯一标识") Long id) {
        // 模拟数据库中根据id获取User信息
        User user = new User(id, "zhuangzi", "123456");
        return R.builder().data(user).build();
    }

}