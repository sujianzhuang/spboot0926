package com.zz.spboot0926.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@Controller
@RequestMapping("error")
public class ErrorController {
    @GetMapping("t1")
//    @ResponseBody
    public String test1(String msg) {
        //msg = null (如果没有传递参数)
        //msg 没有 equals方法
        if(msg.equals("error")) {
            log.error(msg);
        }
        return "test1";
    }
}
