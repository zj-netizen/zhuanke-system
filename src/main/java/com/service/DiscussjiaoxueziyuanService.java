package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.DiscussjiaoxueziyuanEntity;
import com.entity.view.DiscussjiaoxueziyuanView;
import com.entity.vo.DiscussjiaoxueziyuanVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 教学资源评论表
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:44
 */
public interface DiscussjiaoxueziyuanService extends IService<DiscussjiaoxueziyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<DiscussjiaoxueziyuanVO> selectListVO(Wrapper<DiscussjiaoxueziyuanEntity> wrapper);

    DiscussjiaoxueziyuanVO selectVO(@Param("ew") Wrapper<DiscussjiaoxueziyuanEntity> wrapper);

    List<DiscussjiaoxueziyuanView> selectListView(Wrapper<DiscussjiaoxueziyuanEntity> wrapper);

    DiscussjiaoxueziyuanView selectView(@Param("ew") Wrapper<DiscussjiaoxueziyuanEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussjiaoxueziyuanEntity> wrapper);


}

