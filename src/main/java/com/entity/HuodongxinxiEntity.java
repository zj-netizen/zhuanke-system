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
 * 活动信息
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
@TableName("huodongxinxi")
public class HuodongxinxiEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


    public HuodongxinxiEntity() {

    }

    public HuodongxinxiEntity(T t) {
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
     * 活动人数
     */

    private Integer huodongrenshu;

    /**
     * 活动时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date huodongshijian;

    /**
     * 活动地点
     */

    private String huodongdidian;

    /**
     * 发布时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat
    private Date fabushijian;

    /**
     * 活动要求
     */

    private String huodongyaoqiu;

    /**
     * 活动内容
     */

    private String huodongneirong;

    /**
     * 最近点击时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date clicktime;

    /**
     * 点击次数
     */

    private Integer clicknum;

    /**
     * 评论数
     */

    private Integer discussnum;

    /**
     * 收藏数
     */

    private Integer storeupnum;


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
     * 设置：活动人数
     */
    public void setHuodongrenshu(Integer huodongrenshu) {
        this.huodongrenshu = huodongrenshu;
    }

    /**
     * 获取：活动人数
     */
    public Integer getHuodongrenshu() {
        return huodongrenshu;
    }

    /**
     * 设置：活动时间
     */
    public void setHuodongshijian(Date huodongshijian) {
        this.huodongshijian = huodongshijian;
    }

    /**
     * 获取：活动时间
     */
    public Date getHuodongshijian() {
        return huodongshijian;
    }

    /**
     * 设置：活动地点
     */
    public void setHuodongdidian(String huodongdidian) {
        this.huodongdidian = huodongdidian;
    }

    /**
     * 获取：活动地点
     */
    public String getHuodongdidian() {
        return huodongdidian;
    }

    /**
     * 设置：发布时间
     */
    public void setFabushijian(Date fabushijian) {
        this.fabushijian = fabushijian;
    }

    /**
     * 获取：发布时间
     */
    public Date getFabushijian() {
        return fabushijian;
    }

    /**
     * 设置：活动要求
     */
    public void setHuodongyaoqiu(String huodongyaoqiu) {
        this.huodongyaoqiu = huodongyaoqiu;
    }

    /**
     * 获取：活动要求
     */
    public String getHuodongyaoqiu() {
        return huodongyaoqiu;
    }

    /**
     * 设置：活动内容
     */
    public void setHuodongneirong(String huodongneirong) {
        this.huodongneirong = huodongneirong;
    }

    /**
     * 获取：活动内容
     */
    public String getHuodongneirong() {
        return huodongneirong;
    }

    /**
     * 设置：最近点击时间
     */
    public void setClicktime(Date clicktime) {
        this.clicktime = clicktime;
    }

    /**
     * 获取：最近点击时间
     */
    public Date getClicktime() {
        return clicktime;
    }

    /**
     * 设置：点击次数
     */
    public void setClicknum(Integer clicknum) {
        this.clicknum = clicknum;
    }

    /**
     * 获取：点击次数
     */
    public Integer getClicknum() {
        return clicknum;
    }

    /**
     * 设置：评论数
     */
    public void setDiscussnum(Integer discussnum) {
        this.discussnum = discussnum;
    }

    /**
     * 获取：评论数
     */
    public Integer getDiscussnum() {
        return discussnum;
    }

    /**
     * 设置：收藏数
     */
    public void setStoreupnum(Integer storeupnum) {
        this.storeupnum = storeupnum;
    }

    /**
     * 获取：收藏数
     */
    public Integer getStoreupnum() {
        return storeupnum;
    }

}
