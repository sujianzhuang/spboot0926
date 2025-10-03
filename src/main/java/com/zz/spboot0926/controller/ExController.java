package com.zz.spboot0926.controller;

import com.zz.spboot0926.config.BusinessErrorException;
import com.zz.spboot0926.config.BusinessMsgEnum;
import com.zz.spboot0926.config.JsonResult;
import com.zz.spboot0926.config.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("e")
@Slf4j
@CrossOrigin(maxAge = 3600)
public class ExController {
    @GetMapping("t1")
    //@RequestParam: 要求默认必须传递参数
    public R t1(@RequestParam String name) {
        log.info(name);
        return R.builder().data(name).build();
    }

    @GetMapping("t2")
    public R t2(String name, @RequestHeader("jimi") String jimi, HttpServletResponse response) {
        log.info(jimi);
        if(name.equals("小明")){
            log.info("ok");
        }
//        response.setStatus(HttpServletResponse.SC_OK);
//        response.setHeader();
//        response.getWriter().println("dafdasdf");
        return R.builder().data(name).build();
    }

    @GetMapping("/business")
    public JsonResult testException()  {
        try {
            int i = 1 / 0;
        } catch (Exception e) {
            //手动抛出异常
            throw new BusinessErrorException(BusinessMsgEnum.PARMETER_BIG_EXCEPTION);
        }
        return new JsonResult();
    }

}
