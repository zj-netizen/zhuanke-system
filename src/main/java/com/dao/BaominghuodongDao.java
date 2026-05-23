package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.BaominghuodongEntity;
import com.entity.view.BaominghuodongView;
import com.entity.vo.BaominghuodongVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 报名活动
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
public interface BaominghuodongDao extends BaseMapper<BaominghuodongEntity> {

    List<BaominghuodongVO> selectListVO(@Param("ew") Wrapper<BaominghuodongEntity> wrapper);

    BaominghuodongVO selectVO(@Param("ew") Wrapper<BaominghuodongEntity> wrapper);

    List<BaominghuodongView> selectListView(@Param("ew") Wrapper<BaominghuodongEntity> wrapper);

    List<BaominghuodongView> selectListView(Pagination page, @Param("ew") Wrapper<BaominghuodongEntity> wrapper);


    BaominghuodongView selectView(@Param("ew") Wrapper<BaominghuodongEntity> wrapper);


}
