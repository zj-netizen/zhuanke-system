package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.JiaoxuekechengEntity;
import com.entity.view.JiaoxuekechengView;
import com.entity.vo.JiaoxuekechengVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 教学课程
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public interface JiaoxuekechengService extends IService<JiaoxuekechengEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<JiaoxuekechengVO> selectListVO(Wrapper<JiaoxuekechengEntity> wrapper);

    JiaoxuekechengVO selectVO(@Param("ew") Wrapper<JiaoxuekechengEntity> wrapper);

    List<JiaoxuekechengView> selectListView(Wrapper<JiaoxuekechengEntity> wrapper);

    JiaoxuekechengView selectView(@Param("ew") Wrapper<JiaoxuekechengEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<JiaoxuekechengEntity> wrapper);


}

