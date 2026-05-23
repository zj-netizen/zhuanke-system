package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.KechengzuoyeDao;
import com.entity.KechengzuoyeEntity;
import com.entity.view.KechengzuoyeView;
import com.entity.vo.KechengzuoyeVO;
import com.service.KechengzuoyeService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("kechengzuoyeService")
public class KechengzuoyeServiceImpl extends ServiceImpl<KechengzuoyeDao, KechengzuoyeEntity> implements KechengzuoyeService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KechengzuoyeEntity> page = this.selectPage(
                new Query<KechengzuoyeEntity>(params).getPage(),
                new EntityWrapper<KechengzuoyeEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<KechengzuoyeEntity> wrapper) {
        Page<KechengzuoyeView> page = new Query<KechengzuoyeView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }


    @Override
    public List<KechengzuoyeVO> selectListVO(Wrapper<KechengzuoyeEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public KechengzuoyeVO selectVO(Wrapper<KechengzuoyeEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<KechengzuoyeView> selectListView(Wrapper<KechengzuoyeEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public KechengzuoyeView selectView(Wrapper<KechengzuoyeEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
