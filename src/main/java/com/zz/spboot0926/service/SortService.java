package com.zz.spboot0926.service;
import com.zz.spboot0926.entity.Sort;
import java.util.List;

public interface SortService {
    //根据父ID找到子一级类别
    List<Sort> selectByParentId(Integer parentId);

    //找到所有的子级
    List<Sort> selectAllChildren(Integer parentId,List<Sort> sorts,String space);

    int addSort(Sort sort);
}
