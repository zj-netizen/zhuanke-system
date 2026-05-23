package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.ZuopinzhanshiDao;
import com.entity.ZuopinzhanshiEntity;
import com.entity.view.ZuopinzhanshiView;
import com.entity.vo.ZuopinzhanshiVO;
import com.service.ZuopinzhanshiService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("zuopinzhanshiService")
public class ZuopinzhanshiServiceImpl extends ServiceImpl<ZuopinzhanshiDao, ZuopinzhanshiEntity> implements ZuopinzhanshiService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZuopinzhanshiEntity> page = this.selectPage(
                new Query<ZuopinzhanshiEntity>(params).getPage(),
                new EntityWrapper<ZuopinzhanshiEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<ZuopinzhanshiEntity> wrapper) {
        Page<ZuopinzhanshiView> page = new Query<ZuopinzhanshiView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }


    @Override
    public List<ZuopinzhanshiVO> selectListVO(Wrapper<ZuopinzhanshiEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public ZuopinzhanshiVO selectVO(Wrapper<ZuopinzhanshiEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<ZuopinzhanshiView> selectListView(Wrapper<ZuopinzhanshiEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public ZuopinzhanshiView selectView(Wrapper<ZuopinzhanshiEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
