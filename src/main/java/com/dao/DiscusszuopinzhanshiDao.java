package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.DiscusszuopinzhanshiEntity;
import com.entity.view.DiscusszuopinzhanshiView;
import com.entity.vo.DiscusszuopinzhanshiVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 作品展示评论表
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:44
 */
public interface DiscusszuopinzhanshiDao extends BaseMapper<DiscusszuopinzhanshiEntity> {

    List<DiscusszuopinzhanshiVO> selectListVO(@Param("ew") Wrapper<DiscusszuopinzhanshiEntity> wrapper);

    DiscusszuopinzhanshiVO selectVO(@Param("ew") Wrapper<DiscusszuopinzhanshiEntity> wrapper);

    List<DiscusszuopinzhanshiView> selectListView(@Param("ew") Wrapper<DiscusszuopinzhanshiEntity> wrapper);

    List<DiscusszuopinzhanshiView> selectListView(Pagination page, @Param("ew") Wrapper<DiscusszuopinzhanshiEntity> wrapper);


    DiscusszuopinzhanshiView selectView(@Param("ew") Wrapper<DiscusszuopinzhanshiEntity> wrapper);


}
