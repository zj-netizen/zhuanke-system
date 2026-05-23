package com.entity.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;


/**
 * 报名活动
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
public class BaominghuodongModel implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 活动类型
     */

    private String huodongleixing;

    /**
     * 封面
     */

    private String fengmian;

    /**
     * 报名人数
     */

    private Integer huodongrenshu;

    /**
     * 报名时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date baomingshijian;

    /**
     * 用户账号
     */

    private String yonghuzhanghao;

    /**
     * 用户姓名
     */

    private String yonghuxingming;


    /**
     * 设置：活动类型
     */

    public void setHuodongleixing(String huodongleixing) {
        this.huodongleixing = huodongleixing;
    }

    /**
     * 获取：活动类型
     */
    public String getHuodongleixing() {
        return huodongleixing;
    }


    /**
     * 设置：封面
     */

    public void setFengmian(String fengmian) {
        this.fengmian = fengmian;
    }

    /**
     * 获取：封面
     */
    public String getFengmian() {
        return fengmian;
    }


    /**
     * 设置：报名人数
     */

    public void setHuodongrenshu(Integer huodongrenshu) {
        this.huodongrenshu = huodongrenshu;
    }

    /**
     * 获取：报名人数
     */
    public Integer getHuodongrenshu() {
        return huodongrenshu;
    }


    /**
     * 设置：报名时间
     */

    public void setBaomingshijian(Date baomingshijian) {
        this.baomingshijian = baomingshijian;
    }

    /**
     * 获取：报名时间
     */
    public Date getBaomingshijian() {
        return baomingshijian;
    }


    /**
     * 设置：用户账号
     */

    public void setYonghuzhanghao(String yonghuzhanghao) {
        this.yonghuzhanghao = yonghuzhanghao;
    }

    /**
     * 获取：用户账号
     */
    public String getYonghuzhanghao() {
        return yonghuzhanghao;
    }


    /**
     * 设置：用户姓名
     */

    public void setYonghuxingming(String yonghuxingming) {
        this.yonghuxingming = yonghuxingming;
    }

    /**
     * 获取：用户姓名
     */
    public String getYonghuxingming() {
        return yonghuxingming;
    }

}
