package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.DiscussjiaoxuekechengDao;
import com.entity.DiscussjiaoxuekechengEntity;
import com.entity.view.DiscussjiaoxuekechengView;
import com.entity.vo.DiscussjiaoxuekechengVO;
import com.service.DiscussjiaoxuekechengService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("discussjiaoxuekechengService")
public class DiscussjiaoxuekechengServiceImpl extends ServiceImpl<DiscussjiaoxuekechengDao, DiscussjiaoxuekechengEntity> implements DiscussjiaoxuekechengService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussjiaoxuekechengEntity> page = this.selectPage(
                new Query<DiscussjiaoxuekechengEntity>(params).getPage(),
                new EntityWrapper<DiscussjiaoxuekechengEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussjiaoxuekechengEntity> wrapper) {
        Page<DiscussjiaoxuekechengView> page = new Query<DiscussjiaoxuekechengView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }


    @Override
    public List<DiscussjiaoxuekechengVO> selectListVO(Wrapper<DiscussjiaoxuekechengEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public DiscussjiaoxuekechengVO selectVO(Wrapper<DiscussjiaoxuekechengEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<DiscussjiaoxuekechengView> selectListView(Wrapper<DiscussjiaoxuekechengEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public DiscussjiaoxuekechengView selectView(Wrapper<DiscussjiaoxuekechengEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
