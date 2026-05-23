package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.ChargerecordEntity;
import com.entity.view.ChargerecordView;
import com.entity.vo.ChargerecordVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 充值记录表
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:43
 */
public interface ChargerecordDao extends BaseMapper<ChargerecordEntity> {

    List<ChargerecordVO> selectListVO(@Param("ew") Wrapper<ChargerecordEntity> wrapper);

    ChargerecordVO selectVO(@Param("ew") Wrapper<ChargerecordEntity> wrapper);

    List<ChargerecordView> selectListView(@Param("ew") Wrapper<ChargerecordEntity> wrapper);

    List<ChargerecordView> selectListView(Pagination page, @Param("ew") Wrapper<ChargerecordEntity> wrapper);


    ChargerecordView selectView(@Param("ew") Wrapper<ChargerecordEntity> wrapper);


}
