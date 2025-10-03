package com.zz.spboot0926.controller;

import com.zz.spboot0926.config.R;
import com.zz.spboot0926.entity.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api")
@Slf4j
@CrossOrigin
public class ApiController {
    @PostMapping("student/save")
    //@RequestBody: 把json转换为对象
    public R studentSave(@RequestBody Student student) {
        log.info(student.toString());
        log.error(student.toString());
        return R.builder().data(student).build();
    }
}
