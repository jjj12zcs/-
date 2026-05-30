package com.sky.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.sky.entity.Dish;
import org.apache.ibatis.annotations.Select;

/**
* @author b7_08
* @description 针对表【dish(菜品)】的数据库操作Mapper
* @createDate 2026-05-30 21:29:16
* @Entity .domain.Dish
*/
@Mapper
public interface DishMapper  {
    @Select("select  count(0) from dish where category_id=#{id}")
    Integer countByCategoryId(Long id);
}




