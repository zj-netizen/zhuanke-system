package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.ZhuankegongjushangchengEntity;
import com.entity.view.ZhuankegongjushangchengView;
import com.entity.vo.ZhuankegongjushangchengVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 篆刻工具商城
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:41
 */
public interface ZhuankegongjushangchengDao extends BaseMapper<ZhuankegongjushangchengEntity> {

    List<ZhuankegongjushangchengVO> selectListVO(@Param("ew") Wrapper<ZhuankegongjushangchengEntity> wrapper);

    ZhuankegongjushangchengVO selectVO(@Param("ew") Wrapper<ZhuankegongjushangchengEntity> wrapper);

    List<ZhuankegongjushangchengView> selectListView(@Param("ew") Wrapper<ZhuankegongjushangchengEntity> wrapper);

    List<ZhuankegongjushangchengView> selectListView(Pagination page, @Param("ew") Wrapper<ZhuankegongjushangchengEntity> wrapper);


    ZhuankegongjushangchengView selectView(@Param("ew") Wrapper<ZhuankegongjushangchengEntity> wrapper);


}
