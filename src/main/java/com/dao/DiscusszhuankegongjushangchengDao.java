package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.DiscusszhuankegongjushangchengEntity;
import com.entity.view.DiscusszhuankegongjushangchengView;
import com.entity.vo.DiscusszhuankegongjushangchengVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 篆刻工具商城评论表
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:45
 */
public interface DiscusszhuankegongjushangchengDao extends BaseMapper<DiscusszhuankegongjushangchengEntity> {

    List<DiscusszhuankegongjushangchengVO> selectListVO(@Param("ew") Wrapper<DiscusszhuankegongjushangchengEntity> wrapper);

    DiscusszhuankegongjushangchengVO selectVO(@Param("ew") Wrapper<DiscusszhuankegongjushangchengEntity> wrapper);

    List<DiscusszhuankegongjushangchengView> selectListView(@Param("ew") Wrapper<DiscusszhuankegongjushangchengEntity> wrapper);

    List<DiscusszhuankegongjushangchengView> selectListView(Pagination page, @Param("ew") Wrapper<DiscusszhuankegongjushangchengEntity> wrapper);


    DiscusszhuankegongjushangchengView selectView(@Param("ew") Wrapper<DiscusszhuankegongjushangchengEntity> wrapper);


}
