package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.DiscusszhuankegongjushangchengDao;
import com.entity.DiscusszhuankegongjushangchengEntity;
import com.entity.view.DiscusszhuankegongjushangchengView;
import com.entity.vo.DiscusszhuankegongjushangchengVO;
import com.service.DiscusszhuankegongjushangchengService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("discusszhuankegongjushangchengService")
public class DiscusszhuankegongjushangchengServiceImpl extends ServiceImpl<DiscusszhuankegongjushangchengDao, DiscusszhuankegongjushangchengEntity> implements DiscusszhuankegongjushangchengService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusszhuankegongjushangchengEntity> page = this.selectPage(
                new Query<DiscusszhuankegongjushangchengEntity>(params).getPage(),
                new EntityWrapper<DiscusszhuankegongjushangchengEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusszhuankegongjushangchengEntity> wrapper) {
        Page<DiscusszhuankegongjushangchengView> page = new Query<DiscusszhuankegongjushangchengView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }


    @Override
    public List<DiscusszhuankegongjushangchengVO> selectListVO(Wrapper<DiscusszhuankegongjushangchengEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public DiscusszhuankegongjushangchengVO selectVO(Wrapper<DiscusszhuankegongjushangchengEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<DiscusszhuankegongjushangchengView> selectListView(Wrapper<DiscusszhuankegongjushangchengEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public DiscusszhuankegongjushangchengView selectView(Wrapper<DiscusszhuankegongjushangchengEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
