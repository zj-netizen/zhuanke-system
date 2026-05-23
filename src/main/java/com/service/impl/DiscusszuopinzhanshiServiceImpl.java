package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.DiscusszuopinzhanshiDao;
import com.entity.DiscusszuopinzhanshiEntity;
import com.entity.view.DiscusszuopinzhanshiView;
import com.entity.vo.DiscusszuopinzhanshiVO;
import com.service.DiscusszuopinzhanshiService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("discusszuopinzhanshiService")
public class DiscusszuopinzhanshiServiceImpl extends ServiceImpl<DiscusszuopinzhanshiDao, DiscusszuopinzhanshiEntity> implements DiscusszuopinzhanshiService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusszuopinzhanshiEntity> page = this.selectPage(
                new Query<DiscusszuopinzhanshiEntity>(params).getPage(),
                new EntityWrapper<DiscusszuopinzhanshiEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusszuopinzhanshiEntity> wrapper) {
        Page<DiscusszuopinzhanshiView> page = new Query<DiscusszuopinzhanshiView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }


    @Override
    public List<DiscusszuopinzhanshiVO> selectListVO(Wrapper<DiscusszuopinzhanshiEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public DiscusszuopinzhanshiVO selectVO(Wrapper<DiscusszuopinzhanshiEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<DiscusszuopinzhanshiView> selectListView(Wrapper<DiscusszuopinzhanshiEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public DiscusszuopinzhanshiView selectView(Wrapper<DiscusszuopinzhanshiEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
