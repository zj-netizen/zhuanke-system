package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.SyslogEntity;
import com.entity.view.SyslogView;
import com.entity.vo.SyslogVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 系统日志
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:42
 */
public interface SyslogService extends IService<SyslogEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<SyslogVO> selectListVO(Wrapper<SyslogEntity> wrapper);

    SyslogVO selectVO(@Param("ew") Wrapper<SyslogEntity> wrapper);

    List<SyslogView> selectListView(Wrapper<SyslogEntity> wrapper);

    SyslogView selectView(@Param("ew") Wrapper<SyslogEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<SyslogEntity> wrapper);


}

