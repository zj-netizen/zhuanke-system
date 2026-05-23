package com.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.entity.ZuopinzhanshiEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 作品展示
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
@TableName("zuopinzhanshi")
public class ZuopinzhanshiView extends ZuopinzhanshiEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public ZuopinzhanshiView() {
    }

    public ZuopinzhanshiView(ZuopinzhanshiEntity zuopinzhanshiEntity) {
        try {
            BeanUtils.copyProperties(this, zuopinzhanshiEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
