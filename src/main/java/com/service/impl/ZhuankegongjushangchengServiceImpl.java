package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.ZhuankegongjushangchengDao;
import com.entity.ZhuankegongjushangchengEntity;
import com.entity.view.ZhuankegongjushangchengView;
import com.entity.vo.ZhuankegongjushangchengVO;
import com.service.ZhuankegongjushangchengService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("zhuankegongjushangchengService")
public class ZhuankegongjushangchengServiceImpl extends ServiceImpl<ZhuankegongjushangchengDao, ZhuankegongjushangchengEntity> implements ZhuankegongjushangchengService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhuankegongjushangchengEntity> page = this.selectPage(
                new Query<ZhuankegongjushangchengEntity>(params).getPage(),
                new EntityWrapper<ZhuankegongjushangchengEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhuankegongjushangchengEntity> wrapper) {
        Page<ZhuankegongjushangchengView> page = new Query<ZhuankegongjushangchengView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }


    @Override
    public List<ZhuankegongjushangchengVO> selectListVO(Wrapper<ZhuankegongjushangchengEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public ZhuankegongjushangchengVO selectVO(Wrapper<ZhuankegongjushangchengEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<ZhuankegongjushangchengView> selectListView(Wrapper<ZhuankegongjushangchengEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public ZhuankegongjushangchengView selectView(Wrapper<ZhuankegongjushangchengEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
