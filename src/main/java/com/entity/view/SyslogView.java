package com.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.entity.SyslogEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 系统日志
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:42
 */
@TableName("syslog")
public class SyslogView extends SyslogEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public SyslogView() {
    }

    public SyslogView(SyslogEntity syslogEntity) {
        try {
            BeanUtils.copyProperties(this, syslogEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }


}
