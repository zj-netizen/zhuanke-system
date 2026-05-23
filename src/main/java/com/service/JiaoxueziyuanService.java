package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.JiaoxueziyuanEntity;
import com.entity.view.JiaoxueziyuanView;
import com.entity.vo.JiaoxueziyuanVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 教学资源
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
public interface JiaoxueziyuanService extends IService<JiaoxueziyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<JiaoxueziyuanVO> selectListVO(Wrapper<JiaoxueziyuanEntity> wrapper);

    JiaoxueziyuanVO selectVO(@Param("ew") Wrapper<JiaoxueziyuanEntity> wrapper);

    List<JiaoxueziyuanView> selectListView(Wrapper<JiaoxueziyuanEntity> wrapper);

    JiaoxueziyuanView selectView(@Param("ew") Wrapper<JiaoxueziyuanEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<JiaoxueziyuanEntity> wrapper);


}

