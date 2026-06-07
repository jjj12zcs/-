package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author b7_08
* @description 针对表【dish_flavor(菜品口味关系表)】的数据库操作Mapper
* @createDate 2026-06-06 20:31:45
* @Entity com.sky.entity.DishFlavor
*/
@Mapper
public interface DishFlavorMapper  {

    void insertBatch(List<DishFlavor> flavors);
    @Delete("delete from dish_flavor where dish_id=#{id}")

    void deleteByDishId(Long id);
    @Select("select * from dish_flavor where dish_id = #{dishId}")

    List<DishFlavor> getByDishId(Long id);
}




