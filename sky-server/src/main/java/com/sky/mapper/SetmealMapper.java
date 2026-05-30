package com.sky.mapper;


import com.sky.entity.Setmeal;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
* @author b7_08
* @description 针对表【setmeal(套餐)】的数据库操作Mapper
* @createDate 2026-05-30 21:45:38
* @Entity com/sky.sky-pojo/src/main/java/com/sky/entity.Setmeal
*/
@Mapper
public interface SetmealMapper  {
    @Select("select  count(0) from setmeal where category_id=#{id}")
    Integer countByCategoryId(Long id);
}




