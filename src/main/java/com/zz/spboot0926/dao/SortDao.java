package com.zz.spboot0926.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zz.spboot0926.entity.Sort;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface SortDao  extends BaseMapper<Sort> {
    @Select("select * from sort where parentId = #{parentId}")
    List<Sort> selectByParentId(Integer parentId);

    @Update("update sort set sortPath = ? where id = #{id}")
    int updateSortPathById(Sort sort);
}
