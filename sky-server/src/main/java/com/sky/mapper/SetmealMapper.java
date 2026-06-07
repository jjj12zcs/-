package com.sky.mapper;


import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.enumeration.OperationType;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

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

    List<Long> getSetmealIdsByDishIds(List<Long> ids);
    @AutoFill(OperationType.INSERT)

    void insert(Setmeal setmeal);

    Page<SetmealVO> pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);
    @Select("select * from setmeal where id = #{id}")

    Setmeal getById(Long id);
    @Delete("delete from setmeal where id = #{id}")

    void deleteById(Long setmealId);

    void update(Setmeal setmeal);
}




