package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.ForumtypeEntity;
import com.entity.view.ForumtypeView;
import com.entity.vo.ForumtypeVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 交流互动类型
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:42
 */
public interface ForumtypeService extends IService<ForumtypeEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<ForumtypeVO> selectListVO(Wrapper<ForumtypeEntity> wrapper);

    ForumtypeVO selectVO(@Param("ew") Wrapper<ForumtypeEntity> wrapper);

    List<ForumtypeView> selectListView(Wrapper<ForumtypeEntity> wrapper);

    ForumtypeView selectView(@Param("ew") Wrapper<ForumtypeEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<ForumtypeEntity> wrapper);


}

