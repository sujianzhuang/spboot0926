package com.zz.spboot0926.controller;

import com.zz.spboot0926.config.R;
import com.zz.spboot0926.dao.NewsDao;
import com.zz.spboot0926.entity.News;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("news")
public class NewsController {
    @Autowired
    private NewsDao newsDao;
    @PostMapping("save")
    public R save(News news) {
        int rows = newsDao.insert(news);
        log.info("<UNK>" + news);
        return R.builder().data(rows).build();
    }
}
