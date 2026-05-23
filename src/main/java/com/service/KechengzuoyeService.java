package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.KechengzuoyeEntity;
import com.entity.view.KechengzuoyeView;
import com.entity.vo.KechengzuoyeVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 课程作业
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public interface KechengzuoyeService extends IService<KechengzuoyeEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<KechengzuoyeVO> selectListVO(Wrapper<KechengzuoyeEntity> wrapper);

    KechengzuoyeVO selectVO(@Param("ew") Wrapper<KechengzuoyeEntity> wrapper);

    List<KechengzuoyeView> selectListView(Wrapper<KechengzuoyeEntity> wrapper);

    KechengzuoyeView selectView(@Param("ew") Wrapper<KechengzuoyeEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<KechengzuoyeEntity> wrapper);


}

