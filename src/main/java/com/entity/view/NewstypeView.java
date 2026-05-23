package com.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.entity.NewstypeEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 知识科普分类
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:43
 */
@TableName("newstype")
public class NewstypeView extends NewstypeEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public NewstypeView() {
    }

    public NewstypeView(NewstypeEntity newstypeEntity) {
        try {
            BeanUtils.copyProperties(this, newstypeEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
