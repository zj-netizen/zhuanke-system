package com.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.entity.DiscussjiaoxuekechengEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 教学课程评论表
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:45
 */
@TableName("discussjiaoxuekecheng")
public class DiscussjiaoxuekechengView extends DiscussjiaoxuekechengEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public DiscussjiaoxuekechengView() {
    }

    public DiscussjiaoxuekechengView(DiscussjiaoxuekechengEntity discussjiaoxuekechengEntity) {
        try {
            BeanUtils.copyProperties(this, discussjiaoxuekechengEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
