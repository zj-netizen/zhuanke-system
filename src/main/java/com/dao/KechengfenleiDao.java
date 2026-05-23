package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.KechengfenleiEntity;
import com.entity.view.KechengfenleiView;
import com.entity.vo.KechengfenleiVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 课程分类
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public interface KechengfenleiDao extends BaseMapper<KechengfenleiEntity> {

    List<KechengfenleiVO> selectListVO(@Param("ew") Wrapper<KechengfenleiEntity> wrapper);

    KechengfenleiVO selectVO(@Param("ew") Wrapper<KechengfenleiEntity> wrapper);

    List<KechengfenleiView> selectListView(@Param("ew") Wrapper<KechengfenleiEntity> wrapper);

    List<KechengfenleiView> selectListView(Pagination page, @Param("ew") Wrapper<KechengfenleiEntity> wrapper);


    KechengfenleiView selectView(@Param("ew") Wrapper<KechengfenleiEntity> wrapper);


}
