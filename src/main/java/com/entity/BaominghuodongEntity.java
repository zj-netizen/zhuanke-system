package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;


/**
 * 报名活动
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
@TableName("baominghuodong")
public class BaominghuodongEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


    public BaominghuodongEntity() {

    }

    public BaominghuodongEntity(T t) {
        try {
            BeanUtils.copyProperties(this, t);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 活动名称
     */

    private String huodongmingcheng;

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

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd")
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


    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    public Date getAddtime() {
        return addtime;
    }

    public void setAddtime(Date addtime) {
        this.addtime = addtime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 设置：活动名称
     */
    public void setHuodongmingcheng(String huodongmingcheng) {
        this.huodongmingcheng = huodongmingcheng;
    }

    /**
     * 获取：活动名称
     */
    public String getHuodongmingcheng() {
        return huodongmingcheng;
    }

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
