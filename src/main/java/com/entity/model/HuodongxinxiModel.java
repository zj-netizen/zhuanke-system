package com.entity.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;


/**
 * 活动信息
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
public class HuodongxinxiModel implements Serializable {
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

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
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
