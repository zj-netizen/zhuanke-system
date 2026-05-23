package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.DiscussjiaoxueziyuanEntity;
import com.entity.view.DiscussjiaoxueziyuanView;
import com.entity.vo.DiscussjiaoxueziyuanVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 教学资源评论表
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:44
 */
public interface DiscussjiaoxueziyuanDao extends BaseMapper<DiscussjiaoxueziyuanEntity> {

    List<DiscussjiaoxueziyuanVO> selectListVO(@Param("ew") Wrapper<DiscussjiaoxueziyuanEntity> wrapper);

    DiscussjiaoxueziyuanVO selectVO(@Param("ew") Wrapper<DiscussjiaoxueziyuanEntity> wrapper);

    List<DiscussjiaoxueziyuanView> selectListView(@Param("ew") Wrapper<DiscussjiaoxueziyuanEntity> wrapper);

    List<DiscussjiaoxueziyuanView> selectListView(Pagination page, @Param("ew") Wrapper<DiscussjiaoxueziyuanEntity> wrapper);


    DiscussjiaoxueziyuanView selectView(@Param("ew") Wrapper<DiscussjiaoxueziyuanEntity> wrapper);


}
