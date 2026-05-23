package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.DiscusshuodongxinxiEntity;
import com.entity.view.DiscusshuodongxinxiView;
import com.entity.vo.DiscusshuodongxinxiVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 活动信息评论表
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:45
 */
public interface DiscusshuodongxinxiDao extends BaseMapper<DiscusshuodongxinxiEntity> {

    List<DiscusshuodongxinxiVO> selectListVO(@Param("ew") Wrapper<DiscusshuodongxinxiEntity> wrapper);

    DiscusshuodongxinxiVO selectVO(@Param("ew") Wrapper<DiscusshuodongxinxiEntity> wrapper);

    List<DiscusshuodongxinxiView> selectListView(@Param("ew") Wrapper<DiscusshuodongxinxiEntity> wrapper);

    List<DiscusshuodongxinxiView> selectListView(Pagination page, @Param("ew") Wrapper<DiscusshuodongxinxiEntity> wrapper);


    DiscusshuodongxinxiView selectView(@Param("ew") Wrapper<DiscusshuodongxinxiEntity> wrapper);


}
