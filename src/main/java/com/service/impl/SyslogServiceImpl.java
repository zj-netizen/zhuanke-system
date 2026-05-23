package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.SyslogDao;
import com.entity.SyslogEntity;
import com.entity.view.SyslogView;
import com.entity.vo.SyslogVO;
import com.service.SyslogService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("syslogService")
public class SyslogServiceImpl extends ServiceImpl<SyslogDao, SyslogEntity> implements SyslogService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SyslogEntity> page = this.selectPage(
                new Query<SyslogEntity>(params).getPage(),
                new EntityWrapper<SyslogEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<SyslogEntity> wrapper) {
        Page<SyslogView> page = new Query<SyslogView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }


    @Override
    public List<SyslogVO> selectListVO(Wrapper<SyslogEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public SyslogVO selectVO(Wrapper<SyslogEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<SyslogView> selectListView(Wrapper<SyslogEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public SyslogView selectView(Wrapper<SyslogEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
