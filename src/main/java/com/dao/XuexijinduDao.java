package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.XuexijinduEntity;
import com.entity.view.XuexijinduView;
import com.entity.vo.XuexijinduVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 学习进度
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public interface XuexijinduDao extends BaseMapper<XuexijinduEntity> {

    List<XuexijinduVO> selectListVO(@Param("ew") Wrapper<XuexijinduEntity> wrapper);

    XuexijinduVO selectVO(@Param("ew") Wrapper<XuexijinduEntity> wrapper);

    List<XuexijinduView> selectListView(@Param("ew") Wrapper<XuexijinduEntity> wrapper);

    List<XuexijinduView> selectListView(Pagination page, @Param("ew") Wrapper<XuexijinduEntity> wrapper);


    XuexijinduView selectView(@Param("ew") Wrapper<XuexijinduEntity> wrapper);


}
