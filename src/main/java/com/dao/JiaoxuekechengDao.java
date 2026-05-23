package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.JiaoxuekechengEntity;
import com.entity.view.JiaoxuekechengView;
import com.entity.vo.JiaoxuekechengVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 教学课程
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public interface JiaoxuekechengDao extends BaseMapper<JiaoxuekechengEntity> {

    List<JiaoxuekechengVO> selectListVO(@Param("ew") Wrapper<JiaoxuekechengEntity> wrapper);

    JiaoxuekechengVO selectVO(@Param("ew") Wrapper<JiaoxuekechengEntity> wrapper);

    List<JiaoxuekechengView> selectListView(@Param("ew") Wrapper<JiaoxuekechengEntity> wrapper);

    List<JiaoxuekechengView> selectListView(Pagination page, @Param("ew") Wrapper<JiaoxuekechengEntity> wrapper);


    JiaoxuekechengView selectView(@Param("ew") Wrapper<JiaoxuekechengEntity> wrapper);


}
