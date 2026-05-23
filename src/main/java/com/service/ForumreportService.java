package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.ForumreportEntity;
import com.entity.view.ForumreportView;
import com.entity.vo.ForumreportVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 交流互动举报
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:42
 */
public interface ForumreportService extends IService<ForumreportEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<ForumreportVO> selectListVO(Wrapper<ForumreportEntity> wrapper);

    ForumreportVO selectVO(@Param("ew") Wrapper<ForumreportEntity> wrapper);

    List<ForumreportView> selectListView(Wrapper<ForumreportEntity> wrapper);

    ForumreportView selectView(@Param("ew") Wrapper<ForumreportEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<ForumreportEntity> wrapper);


}

