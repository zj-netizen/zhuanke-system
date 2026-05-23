package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.ZuopinzhanshiEntity;
import com.entity.view.ZuopinzhanshiView;
import com.entity.vo.ZuopinzhanshiVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 作品展示
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
public interface ZuopinzhanshiDao extends BaseMapper<ZuopinzhanshiEntity> {

    List<ZuopinzhanshiVO> selectListVO(@Param("ew") Wrapper<ZuopinzhanshiEntity> wrapper);

    ZuopinzhanshiVO selectVO(@Param("ew") Wrapper<ZuopinzhanshiEntity> wrapper);

    List<ZuopinzhanshiView> selectListView(@Param("ew") Wrapper<ZuopinzhanshiEntity> wrapper);

    List<ZuopinzhanshiView> selectListView(Pagination page, @Param("ew") Wrapper<ZuopinzhanshiEntity> wrapper);


    ZuopinzhanshiView selectView(@Param("ew") Wrapper<ZuopinzhanshiEntity> wrapper);


}
