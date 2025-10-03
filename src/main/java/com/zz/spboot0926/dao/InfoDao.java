package com.zz.spboot0926.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zz.spboot0926.entity.Info;

import java.util.List;

public interface InfoDao extends BaseMapper<Info> {
    public List<Info> allInfo(Info info);
}
