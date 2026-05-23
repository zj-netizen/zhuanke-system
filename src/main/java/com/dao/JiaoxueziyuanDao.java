package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.JiaoxueziyuanEntity;
import com.entity.view.JiaoxueziyuanView;
import com.entity.vo.JiaoxueziyuanVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 教学资源
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
public interface JiaoxueziyuanDao extends BaseMapper<JiaoxueziyuanEntity> {

    List<JiaoxueziyuanVO> selectListVO(@Param("ew") Wrapper<JiaoxueziyuanEntity> wrapper);

    JiaoxueziyuanVO selectVO(@Param("ew") Wrapper<JiaoxueziyuanEntity> wrapper);

    List<JiaoxueziyuanView> selectListView(@Param("ew") Wrapper<JiaoxueziyuanEntity> wrapper);

    List<JiaoxueziyuanView> selectListView(Pagination page, @Param("ew") Wrapper<JiaoxueziyuanEntity> wrapper);


    JiaoxueziyuanView selectView(@Param("ew") Wrapper<JiaoxueziyuanEntity> wrapper);


}
