package com.sky.mapper;

import com.sky.entity.SetmealDish;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author b7_08
* @description 针对表【setmeal_dish(套餐菜品关系)】的数据库操作Mapper
* @createDate 2026-06-06 22:17:08
* @Entity com.sky.entity.SetmealDish
*/@Mapper
public interface SetmealDishMapper  {

    void insertBatch(List<SetmealDish> setmealDishes);
    @Delete("delete from setmeal_dish where setmeal_id = #{setmealId}")

    void deleteBySetmealId(Long setmealId);
    @Select("select * from setmeal_dish where setmeal_id = #{setmealId}")

    List<SetmealDish> getBySetmealId(Long id);
}




