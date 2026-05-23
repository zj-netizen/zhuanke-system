package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.ForumreportDao;
import com.entity.ForumreportEntity;
import com.entity.view.ForumreportView;
import com.entity.vo.ForumreportVO;
import com.service.ForumreportService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("forumreportService")
public class ForumreportServiceImpl extends ServiceImpl<ForumreportDao, ForumreportEntity> implements ForumreportService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ForumreportEntity> page = this.selectPage(
                new Query<ForumreportEntity>(params).getPage(),
                new EntityWrapper<ForumreportEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<ForumreportEntity> wrapper) {
        Page<ForumreportView> page = new Query<ForumreportView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }


    @Override
    public List<ForumreportVO> selectListVO(Wrapper<ForumreportEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public ForumreportVO selectVO(Wrapper<ForumreportEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<ForumreportView> selectListView(Wrapper<ForumreportEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public ForumreportView selectView(Wrapper<ForumreportEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
