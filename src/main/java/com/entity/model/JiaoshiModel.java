package com.entity.model;

import java.io.Serializable;


/**
 * 教师
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:38
 */
public class JiaoshiModel implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 教师姓名
     */

    private String jiaoshixingming;

    /**
     * 密码
     */

    private String mima;

    /**
     * 手机号
     */

    private String shoujihao;

    /**
     * 性别
     */

    private String xingbie;

    /**
     * 年龄
     */

    private Integer nianling;

    /**
     * 头像
     */

    private String touxiang;

    /**
     * 教师职称
     */

    private String jiaoshizhicheng;

    /**
     * 余额
     */

    private Double money;


    /**
     * 设置：教师姓名
     */

    public void setJiaoshixingming(String jiaoshixingming) {
        this.jiaoshixingming = jiaoshixingming;
    }

    /**
     * 获取：教师姓名
     */
    public String getJiaoshixingming() {
        return jiaoshixingming;
    }


    /**
     * 设置：密码
     */

    public void setMima(String mima) {
        this.mima = mima;
    }

    /**
     * 获取：密码
     */
    public String getMima() {
        return mima;
    }


    /**
     * 设置：手机号
     */

    public void setShoujihao(String shoujihao) {
        this.shoujihao = shoujihao;
    }

    /**
     * 获取：手机号
     */
    public String getShoujihao() {
        return shoujihao;
    }


    /**
     * 设置：性别
     */

    public void setXingbie(String xingbie) {
        this.xingbie = xingbie;
    }

    /**
     * 获取：性别
     */
    public String getXingbie() {
        return xingbie;
    }


    /**
     * 设置：年龄
     */

    public void setNianling(Integer nianling) {
        this.nianling = nianling;
    }

    /**
     * 获取：年龄
     */
    public Integer getNianling() {
        return nianling;
    }


    /**
     * 设置：头像
     */

    public void setTouxiang(String touxiang) {
        this.touxiang = touxiang;
    }

    /**
     * 获取：头像
     */
    public String getTouxiang() {
        return touxiang;
    }


    /**
     * 设置：教师职称
     */

    public void setJiaoshizhicheng(String jiaoshizhicheng) {
        this.jiaoshizhicheng = jiaoshizhicheng;
    }

    /**
     * 获取：教师职称
     */
    public String getJiaoshizhicheng() {
        return jiaoshizhicheng;
    }


    /**
     * 设置：余额
     */

    public void setMoney(Double money) {
        this.money = money;
    }

    /**
     * 获取：余额
     */
    public Double getMoney() {
        return money;
    }

}
