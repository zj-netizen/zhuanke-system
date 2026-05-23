package com.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.entity.KechengzuoyeEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 课程作业
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
@TableName("kechengzuoye")
public class KechengzuoyeView extends KechengzuoyeEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public KechengzuoyeView() {
    }

    public KechengzuoyeView(KechengzuoyeEntity kechengzuoyeEntity) {
        try {
            BeanUtils.copyProperties(this, kechengzuoyeEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
