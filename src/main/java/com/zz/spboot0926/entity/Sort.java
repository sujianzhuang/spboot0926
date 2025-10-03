package com.zz.spboot0926.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.beans.Transient;

@Data
public class Sort {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String sortName;
    private Integer parentId;
    transient private String space;
    //transient : 临时的
    //不加，添加，修改时就会有该字段
    private String sortPath;
}
