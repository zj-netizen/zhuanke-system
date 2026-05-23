package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.ZuopinzhanshiEntity;
import com.entity.view.ZuopinzhanshiView;
import com.entity.vo.ZuopinzhanshiVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 作品展示
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
public interface ZuopinzhanshiService extends IService<ZuopinzhanshiEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<ZuopinzhanshiVO> selectListVO(Wrapper<ZuopinzhanshiEntity> wrapper);

    ZuopinzhanshiVO selectVO(@Param("ew") Wrapper<ZuopinzhanshiEntity> wrapper);

    List<ZuopinzhanshiView> selectListView(Wrapper<ZuopinzhanshiEntity> wrapper);

    ZuopinzhanshiView selectView(@Param("ew") Wrapper<ZuopinzhanshiEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<ZuopinzhanshiEntity> wrapper);


}

