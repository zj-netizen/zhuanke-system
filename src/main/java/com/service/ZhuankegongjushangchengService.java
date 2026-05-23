package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.ZhuankegongjushangchengEntity;
import com.entity.view.ZhuankegongjushangchengView;
import com.entity.vo.ZhuankegongjushangchengVO;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 篆刻工具商城
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:41
 */
public interface ZhuankegongjushangchengService extends IService<ZhuankegongjushangchengEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<ZhuankegongjushangchengVO> selectListVO(Wrapper<ZhuankegongjushangchengEntity> wrapper);

    ZhuankegongjushangchengVO selectVO(@Param("ew") Wrapper<ZhuankegongjushangchengEntity> wrapper);

    List<ZhuankegongjushangchengView> selectListView(Wrapper<ZhuankegongjushangchengEntity> wrapper);

    ZhuankegongjushangchengView selectView(@Param("ew") Wrapper<ZhuankegongjushangchengEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<ZhuankegongjushangchengEntity> wrapper);


}

