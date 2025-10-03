package com.zz.spboot0926.dao;

import com.zz.spboot0926.entity.Card;
import org.springframework.stereotype.Repository;

@Repository
public interface CardDao {
    int deleteByPrimaryKey(Integer id);

    int insert(Card record);

    int insertSelective(Card record);

    Card selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Card record);

    int updateByPrimaryKey(Card record);
}