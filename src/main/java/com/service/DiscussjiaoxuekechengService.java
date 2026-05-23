package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.DiscussjiaoxuekechengEntity;
import com.entity.view.DiscussjiaoxuekechengView;
import com.entity.vo.DiscussjiaoxuekechengVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 教学课程评论表
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:45
 */
public interface DiscussjiaoxuekechengService extends IService<DiscussjiaoxuekechengEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<DiscussjiaoxuekechengVO> selectListVO(Wrapper<DiscussjiaoxuekechengEntity> wrapper);

    DiscussjiaoxuekechengVO selectVO(@Param("ew") Wrapper<DiscussjiaoxuekechengEntity> wrapper);

    List<DiscussjiaoxuekechengView> selectListView(Wrapper<DiscussjiaoxuekechengEntity> wrapper);

    DiscussjiaoxuekechengView selectView(@Param("ew") Wrapper<DiscussjiaoxuekechengEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussjiaoxuekechengEntity> wrapper);


}

