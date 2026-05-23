package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.XuexijinduEntity;
import com.entity.view.XuexijinduView;
import com.entity.vo.XuexijinduVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 学习进度
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public interface XuexijinduService extends IService<XuexijinduEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<XuexijinduVO> selectListVO(Wrapper<XuexijinduEntity> wrapper);

    XuexijinduVO selectVO(@Param("ew") Wrapper<XuexijinduEntity> wrapper);

    List<XuexijinduView> selectListView(Wrapper<XuexijinduEntity> wrapper);

    XuexijinduView selectView(@Param("ew") Wrapper<XuexijinduEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<XuexijinduEntity> wrapper);


}

