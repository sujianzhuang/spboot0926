package com.zz.spboot0926.controller;

import com.zz.spboot0926.config.My;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@Slf4j
public class ConfigController {
    @Value("${url.orderUrl}")
    private String orderUrl;

    @Value("${url.orderUrl3}")
    private String orderUrl3;

    @Value("${uploadPath}")
    private String uploadPath;

    @Value("${logging.config}")
    private String config;

    @Resource
    private My my;

    @GetMapping("config")
    public String config() {
        log.info("orderUrl: {}",orderUrl);
        log.info("orderUrl3: {}",orderUrl3);
        log.info("uploadPath: {}",uploadPath);
        log.info("config: {}",config);
        log.info("my: {}",my);
        return "配置测试";
    }
}
