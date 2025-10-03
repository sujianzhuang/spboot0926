package com.zz.spboot0926.controller.admin;

import com.zz.spboot0926.config.R;
import com.zz.spboot0926.dao.SortDao;
import com.zz.spboot0926.entity.Sort;
import com.zz.spboot0926.service.SortService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Controller
@RequestMapping("admin/sort")
public class AdminSortController {
    @Resource
    private SortService sortService;

    @GetMapping("children")
    @ResponseBody
    public R children(@RequestParam(defaultValue = "0") Integer parentId) {
        List<Sort> list = sortService.selectAllChildren(parentId, new ArrayList<Sort>(),"");
        return R.builder().data(list).msg("").code(0).build();
    }

    @GetMapping("all")
    public String all() {
        return "admin/sort/all";
    }

    @GetMapping("add")
    public String add() {
        return "admin/sort/add";
    }

    @PostMapping("save")
    @ResponseBody
    public R save(Sort sort) {
        int rows = 0;
        if(sort.getId() == null){ //添加
            rows =  sortService.addSort(sort);
        }
        else{ //修改

        }
        return R.builder().code(0).msg("success").data(rows).build();
    }
}
