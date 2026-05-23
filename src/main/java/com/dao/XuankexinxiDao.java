package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.XuankexinxiEntity;
import com.entity.view.XuankexinxiView;
import com.entity.vo.XuankexinxiVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 选课信息
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public interface XuankexinxiDao extends BaseMapper<XuankexinxiEntity> {

    List<XuankexinxiVO> selectListVO(@Param("ew") Wrapper<XuankexinxiEntity> wrapper);

    XuankexinxiVO selectVO(@Param("ew") Wrapper<XuankexinxiEntity> wrapper);

    List<XuankexinxiView> selectListView(@Param("ew") Wrapper<XuankexinxiEntity> wrapper);

    List<XuankexinxiView> selectListView(Pagination page, @Param("ew") Wrapper<XuankexinxiEntity> wrapper);


    XuankexinxiView selectView(@Param("ew") Wrapper<XuankexinxiEntity> wrapper);


}
