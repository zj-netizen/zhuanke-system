package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.ZuoyechengjiEntity;
import com.entity.view.ZuoyechengjiView;
import com.entity.vo.ZuoyechengjiVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 作业成绩
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:41
 */
public interface ZuoyechengjiService extends IService<ZuoyechengjiEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<ZuoyechengjiVO> selectListVO(Wrapper<ZuoyechengjiEntity> wrapper);

    ZuoyechengjiVO selectVO(@Param("ew") Wrapper<ZuoyechengjiEntity> wrapper);

    List<ZuoyechengjiView> selectListView(Wrapper<ZuoyechengjiEntity> wrapper);

    ZuoyechengjiView selectView(@Param("ew") Wrapper<ZuoyechengjiEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<ZuoyechengjiEntity> wrapper);


}

