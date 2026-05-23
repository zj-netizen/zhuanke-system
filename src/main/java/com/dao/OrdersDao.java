package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.OrdersEntity;
import com.entity.view.OrdersView;
import com.entity.vo.OrdersVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 订单
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:43
 */
public interface OrdersDao extends BaseMapper<OrdersEntity> {

    List<OrdersVO> selectListVO(@Param("ew") Wrapper<OrdersEntity> wrapper);

    OrdersVO selectVO(@Param("ew") Wrapper<OrdersEntity> wrapper);

    List<OrdersView> selectListView(@Param("ew") Wrapper<OrdersEntity> wrapper);

    List<OrdersView> selectListView(Pagination page, @Param("ew") Wrapper<OrdersEntity> wrapper);


    OrdersView selectView(@Param("ew") Wrapper<OrdersEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params, @Param("ew") Wrapper<OrdersEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params, @Param("ew") Wrapper<OrdersEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params, @Param("ew") Wrapper<OrdersEntity> wrapper);


}
