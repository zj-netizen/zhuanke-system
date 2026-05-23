package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.DiscusszhuankegongjushangchengEntity;
import com.entity.view.DiscusszhuankegongjushangchengView;
import com.entity.vo.DiscusszhuankegongjushangchengVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 篆刻工具商城评论表
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:45
 */
public interface DiscusszhuankegongjushangchengService extends IService<DiscusszhuankegongjushangchengEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<DiscusszhuankegongjushangchengVO> selectListVO(Wrapper<DiscusszhuankegongjushangchengEntity> wrapper);

    DiscusszhuankegongjushangchengVO selectVO(@Param("ew") Wrapper<DiscusszhuankegongjushangchengEntity> wrapper);

    List<DiscusszhuankegongjushangchengView> selectListView(Wrapper<DiscusszhuankegongjushangchengEntity> wrapper);

    DiscusszhuankegongjushangchengView selectView(@Param("ew") Wrapper<DiscusszhuankegongjushangchengEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusszhuankegongjushangchengEntity> wrapper);


}

