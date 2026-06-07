package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageQueryDTO;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import com.sky.entity.Dish;
import org.apache.ibatis.annotations.Select;

import java.util.List;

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
@AutoFill(OperationType.INSERT)
    void insert(Dish dish);

    Page<Dish> pageQuery(DishPageQueryDTO dishPageQueryDTO);
    @Select("select * from dish where id=#{id}")
    Dish getById(Long id);
@Delete("delete from dish where id=#{id}")
    void deleteById(Long id);
@AutoFill(value = OperationType.UPDATE)
    void update(Dish dish);

    List<Dish> list(Dish dish);
    @Select("select a.* from dish a left join setmeal_dish b on a.id = b.dish_id where b.setmeal_id = #{setmealId}")

    List<Dish> getBySetmealId(Long id);
}




