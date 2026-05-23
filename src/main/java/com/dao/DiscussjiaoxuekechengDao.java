package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.DiscussjiaoxuekechengEntity;
import com.entity.view.DiscussjiaoxuekechengView;
import com.entity.vo.DiscussjiaoxuekechengVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 教学课程评论表
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:45
 */
public interface DiscussjiaoxuekechengDao extends BaseMapper<DiscussjiaoxuekechengEntity> {

    List<DiscussjiaoxuekechengVO> selectListVO(@Param("ew") Wrapper<DiscussjiaoxuekechengEntity> wrapper);

    DiscussjiaoxuekechengVO selectVO(@Param("ew") Wrapper<DiscussjiaoxuekechengEntity> wrapper);

    List<DiscussjiaoxuekechengView> selectListView(@Param("ew") Wrapper<DiscussjiaoxuekechengEntity> wrapper);

    List<DiscussjiaoxuekechengView> selectListView(Pagination page, @Param("ew") Wrapper<DiscussjiaoxuekechengEntity> wrapper);


    DiscussjiaoxuekechengView selectView(@Param("ew") Wrapper<DiscussjiaoxuekechengEntity> wrapper);


}
