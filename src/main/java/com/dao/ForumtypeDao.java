package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.ForumtypeEntity;
import com.entity.view.ForumtypeView;
import com.entity.vo.ForumtypeVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 交流互动类型
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:42
 */
public interface ForumtypeDao extends BaseMapper<ForumtypeEntity> {

    List<ForumtypeVO> selectListVO(@Param("ew") Wrapper<ForumtypeEntity> wrapper);

    ForumtypeVO selectVO(@Param("ew") Wrapper<ForumtypeEntity> wrapper);

    List<ForumtypeView> selectListView(@Param("ew") Wrapper<ForumtypeEntity> wrapper);

    List<ForumtypeView> selectListView(Pagination page, @Param("ew") Wrapper<ForumtypeEntity> wrapper);


    ForumtypeView selectView(@Param("ew") Wrapper<ForumtypeEntity> wrapper);


}
