package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.ForumreportEntity;
import com.entity.view.ForumreportView;
import com.entity.vo.ForumreportVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 交流互动举报
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:42
 */
public interface ForumreportDao extends BaseMapper<ForumreportEntity> {

    List<ForumreportVO> selectListVO(@Param("ew") Wrapper<ForumreportEntity> wrapper);

    ForumreportVO selectVO(@Param("ew") Wrapper<ForumreportEntity> wrapper);

    List<ForumreportView> selectListView(@Param("ew") Wrapper<ForumreportEntity> wrapper);

    List<ForumreportView> selectListView(Pagination page, @Param("ew") Wrapper<ForumreportEntity> wrapper);


    ForumreportView selectView(@Param("ew") Wrapper<ForumreportEntity> wrapper);


}
