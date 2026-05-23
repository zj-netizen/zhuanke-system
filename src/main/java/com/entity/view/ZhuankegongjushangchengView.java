package com.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.entity.ZhuankegongjushangchengEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 篆刻工具商城
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:41
 */
@TableName("zhuankegongjushangcheng")
public class ZhuankegongjushangchengView extends ZhuankegongjushangchengEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public ZhuankegongjushangchengView() {
    }

    public ZhuankegongjushangchengView(ZhuankegongjushangchengEntity zhuankegongjushangchengEntity) {
        try {
            BeanUtils.copyProperties(this, zhuankegongjushangchengEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
