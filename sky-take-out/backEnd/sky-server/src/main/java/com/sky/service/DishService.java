package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;

import java.util.List;

public interface DishService {
    /* 创建菜品*/
    void saveDish(DishDTO dishDTO);

    PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO);

    void delete(List<Long> ids);

    /*
    * 根据id去查询菜品和口味数据
    * */
    DishVO getDishWithFlavorById(Long id);

    void updateWithFlavor(DishDTO dishDTO);
}
