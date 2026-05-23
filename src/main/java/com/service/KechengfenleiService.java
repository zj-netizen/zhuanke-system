package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.KechengfenleiEntity;
import com.entity.view.KechengfenleiView;
import com.entity.vo.KechengfenleiVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 课程分类
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public interface KechengfenleiService extends IService<KechengfenleiEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<KechengfenleiVO> selectListVO(Wrapper<KechengfenleiEntity> wrapper);

    KechengfenleiVO selectVO(@Param("ew") Wrapper<KechengfenleiEntity> wrapper);

    List<KechengfenleiView> selectListView(Wrapper<KechengfenleiEntity> wrapper);

    KechengfenleiView selectView(@Param("ew") Wrapper<KechengfenleiEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<KechengfenleiEntity> wrapper);


}

