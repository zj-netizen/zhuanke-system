package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.JiaoxuekechengDao;
import com.entity.JiaoxuekechengEntity;
import com.entity.view.JiaoxuekechengView;
import com.entity.vo.JiaoxuekechengVO;
import com.service.JiaoxuekechengService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("jiaoxuekechengService")
public class JiaoxuekechengServiceImpl extends ServiceImpl<JiaoxuekechengDao, JiaoxuekechengEntity> implements JiaoxuekechengService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiaoxuekechengEntity> page = this.selectPage(
                new Query<JiaoxuekechengEntity>(params).getPage(),
                new EntityWrapper<JiaoxuekechengEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<JiaoxuekechengEntity> wrapper) {
        Page<JiaoxuekechengView> page = new Query<JiaoxuekechengView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }


    @Override
    public List<JiaoxuekechengVO> selectListVO(Wrapper<JiaoxuekechengEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public JiaoxuekechengVO selectVO(Wrapper<JiaoxuekechengEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<JiaoxuekechengView> selectListView(Wrapper<JiaoxuekechengEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public JiaoxuekechengView selectView(Wrapper<JiaoxuekechengEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
