package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.ZuoyechengjiEntity;
import com.entity.view.ZuoyechengjiView;
import com.entity.vo.ZuoyechengjiVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 作业成绩
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:41
 */
public interface ZuoyechengjiDao extends BaseMapper<ZuoyechengjiEntity> {

    List<ZuoyechengjiVO> selectListVO(@Param("ew") Wrapper<ZuoyechengjiEntity> wrapper);

    ZuoyechengjiVO selectVO(@Param("ew") Wrapper<ZuoyechengjiEntity> wrapper);

    List<ZuoyechengjiView> selectListView(@Param("ew") Wrapper<ZuoyechengjiEntity> wrapper);

    List<ZuoyechengjiView> selectListView(Pagination page, @Param("ew") Wrapper<ZuoyechengjiEntity> wrapper);


    ZuoyechengjiView selectView(@Param("ew") Wrapper<ZuoyechengjiEntity> wrapper);


}
