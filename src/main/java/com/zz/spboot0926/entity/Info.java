package com.zz.spboot0926.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Info {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String title;
    private String pic;
    private String publicTime;
    private String content;
    private String comeFrom;
    private Integer sortId;
    private String pics;
    transient private Sort sort;
}
