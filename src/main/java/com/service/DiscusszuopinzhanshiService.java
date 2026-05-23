package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.DiscusszuopinzhanshiEntity;
import com.entity.view.DiscusszuopinzhanshiView;
import com.entity.vo.DiscusszuopinzhanshiVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 作品展示评论表
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:44
 */
public interface DiscusszuopinzhanshiService extends IService<DiscusszuopinzhanshiEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<DiscusszuopinzhanshiVO> selectListVO(Wrapper<DiscusszuopinzhanshiEntity> wrapper);

    DiscusszuopinzhanshiVO selectVO(@Param("ew") Wrapper<DiscusszuopinzhanshiEntity> wrapper);

    List<DiscusszuopinzhanshiView> selectListView(Wrapper<DiscusszuopinzhanshiEntity> wrapper);

    DiscusszuopinzhanshiView selectView(@Param("ew") Wrapper<DiscusszuopinzhanshiEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusszuopinzhanshiEntity> wrapper);


}

