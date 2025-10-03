package com.zz.spboot0926.controller;

import com.zz.spboot0926.config.R;
import com.zz.spboot0926.dao.StudentDao;
import com.zz.spboot0926.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("student")
public class StudentController {
    @Autowired
    private StudentDao studentDao;
    @GetMapping("get/{id}")
    public R getStudent(@PathVariable Integer id) {
        Student student = studentDao.selectByPrimaryKey(id);
        return R.builder().data(student).build();
    }
}
