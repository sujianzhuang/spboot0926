package com.zz.spboot0926.service.impl;

import com.zz.spboot0926.dao.SortDao;
import com.zz.spboot0926.entity.Sort;
import com.zz.spboot0926.service.SortService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("sortService")
public class SortServiceImpl implements SortService {
    @Autowired
    private SortDao sortDao;
    @Override
    public List<Sort> selectByParentId(Integer parentId) {
        return sortDao.selectByParentId(parentId);
    }

    @Override
    public List<Sort> selectAllChildren(Integer parentId, List<Sort> sorts,String space) {
        List<Sort> list = selectByParentId(parentId);
        if(list != null){
            for (Sort sort : list) {
                sort.setSpace(space);
                sorts.add(sort);
                selectAllChildren(sort.getId(), sorts,"－－＞" + space);
                //递归
            }
        }
        return sorts;
    }

    @Override
    public int addSort(Sort sort) {
        int rows =  sortDao.insert(sort);
        //添加过后，sort 中会有新增的 id
        String sortPath = "";
        if(sort.getParentId() == 0){
            sortPath = "0," + sort.getId() + ",";
        }
        else{
            //先找到父id的sortPath
            Sort sort1 = sortDao.selectById(sort.getParentId());
            sortPath = sort1.getSortPath() + sort.getId() + ",";
        }
        sort.setSortPath(sortPath);
        sortDao.updateById(sort);
        return rows;
    }

    public List<Sort> selectAllChildren2(Integer parentId) {
         //把多次查询的子级放到 list
         List<Sort> list = new ArrayList<Sort>();
         //找中国的子一级
         List<Sort> list2 = selectByParentId(parentId); //江西，湖南
         if(list2 != null){
             for (Sort sort : list2) {
                 list.add(sort); //江西, 湖南
                 //查询江西的子一级
                 List<Sort> list3 = selectByParentId(sort.getId());
                 if(list3 != null){
                     for (Sort sort3 : list3) {
                         list.add(sort3);
                         List<Sort> list4 = selectByParentId(sort3.getId());
                         if(list4 != null){
                             for (Sort sort4 : list4) {
                                 list.add(sort4);
                             }
                         }
                     }
                 }
             }
         }
        return list;
    }
}
