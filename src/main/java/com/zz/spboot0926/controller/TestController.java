package com.zz.spboot0926.controller;

import com.zz.spboot0926.config.R;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("test")
public class TestController {
    @GetMapping("t1")
    @ResponseBody
    public String test1() {
            return "test1";
    }

    @GetMapping("t2")
    public String test2() {
        return "test2";
    }

    @GetMapping("t3")
    @ResponseBody
    public R test3() {
        return R.builder().data("哈哈").build();
    }

    @GetMapping("t4/{aa}")
    @ResponseBody
    public String test4(@PathVariable(name = "aa") Integer id) {
        return "id  = " + id;
    }

    @GetMapping("t5")
    @ResponseBody
    //如果不设置默认，必须得传值， 否则 会报异常
    public String test5(@RequestParam(name = "page",defaultValue = "1") Integer page) {
        return "page = " + page;
    }
}
