package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.SyslogEntity;
import com.entity.view.SyslogView;
import com.entity.vo.SyslogVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 系统日志
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:42
 */
public interface SyslogDao extends BaseMapper<SyslogEntity> {

    List<SyslogVO> selectListVO(@Param("ew") Wrapper<SyslogEntity> wrapper);

    SyslogVO selectVO(@Param("ew") Wrapper<SyslogEntity> wrapper);

    List<SyslogView> selectListView(@Param("ew") Wrapper<SyslogEntity> wrapper);

    List<SyslogView> selectListView(Pagination page, @Param("ew") Wrapper<SyslogEntity> wrapper);


    SyslogView selectView(@Param("ew") Wrapper<SyslogEntity> wrapper);


}
