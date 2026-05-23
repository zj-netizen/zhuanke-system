package com.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.entity.BaominghuodongEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 报名活动
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
@TableName("baominghuodong")
public class BaominghuodongView extends BaominghuodongEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public BaominghuodongView() {
    }

    public BaominghuodongView(BaominghuodongEntity baominghuodongEntity) {
        try {
            BeanUtils.copyProperties(this, baominghuodongEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
