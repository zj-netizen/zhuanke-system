package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.KechengzuoyeEntity;
import com.entity.view.KechengzuoyeView;
import com.entity.vo.KechengzuoyeVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 课程作业
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public interface KechengzuoyeDao extends BaseMapper<KechengzuoyeEntity> {

    List<KechengzuoyeVO> selectListVO(@Param("ew") Wrapper<KechengzuoyeEntity> wrapper);

    KechengzuoyeVO selectVO(@Param("ew") Wrapper<KechengzuoyeEntity> wrapper);

    List<KechengzuoyeView> selectListView(@Param("ew") Wrapper<KechengzuoyeEntity> wrapper);

    List<KechengzuoyeView> selectListView(Pagination page, @Param("ew") Wrapper<KechengzuoyeEntity> wrapper);


    KechengzuoyeView selectView(@Param("ew") Wrapper<KechengzuoyeEntity> wrapper);


}
