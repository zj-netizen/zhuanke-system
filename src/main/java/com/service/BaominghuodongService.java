package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.BaominghuodongEntity;
import com.entity.view.BaominghuodongView;
import com.entity.vo.BaominghuodongVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 报名活动
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
public interface BaominghuodongService extends IService<BaominghuodongEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<BaominghuodongVO> selectListVO(Wrapper<BaominghuodongEntity> wrapper);

    BaominghuodongVO selectVO(@Param("ew") Wrapper<BaominghuodongEntity> wrapper);

    List<BaominghuodongView> selectListView(Wrapper<BaominghuodongEntity> wrapper);

    BaominghuodongView selectView(@Param("ew") Wrapper<BaominghuodongEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<BaominghuodongEntity> wrapper);


}

