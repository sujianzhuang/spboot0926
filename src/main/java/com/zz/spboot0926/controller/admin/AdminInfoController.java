package com.zz.spboot0926.controller.admin;

import com.zz.spboot0926.config.R;
import com.zz.spboot0926.dao.InfoDao;
import com.zz.spboot0926.entity.Info;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("admin/info")
public class AdminInfoController {
    @Autowired
    private InfoDao infoDao;

    @GetMapping("add")
    public String add() {
        return "admin/info/add";
    }
    @PostMapping("save")
    @ResponseBody
    public R save(Info info) {
        int rows = 0;
        if(info.getId() == null) {
             rows = infoDao.insert(info);
        }
        return  R.builder().data(rows).build();
    }

    @GetMapping("all")
    public String all() {
        return "admin/info/all";
    }

    @GetMapping("list")
    @ResponseBody
    public R list(Info info) {
        List<Info> list =   infoDao.allInfo(info);
        return R.builder().data(list).code(0).msg("").build();
    }
}
