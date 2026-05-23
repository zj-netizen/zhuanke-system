package com.entity.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;


/**
 * 作品展示
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
public class ZuopinzhanshiModel implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 作者
     */

    private String zuozhe;

    /**
     * 图片
     */

    private String tupian;

    /**
     * 创作年代
     */

    private String chuangzuoniandai;

    /**
     * 印文释义
     */

    private String yinwenshiyi;

    /**
     * 作品详情
     */

    private String zuopinxiangqing;

    /**
     * 发布时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date fabushijian;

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
     * 设置：作者
     */

    public void setZuozhe(String zuozhe) {
        this.zuozhe = zuozhe;
    }

    /**
     * 获取：作者
     */
    public String getZuozhe() {
        return zuozhe;
    }


    /**
     * 设置：图片
     */

    public void setTupian(String tupian) {
        this.tupian = tupian;
    }

    /**
     * 获取：图片
     */
    public String getTupian() {
        return tupian;
    }


    /**
     * 设置：创作年代
     */

    public void setChuangzuoniandai(String chuangzuoniandai) {
        this.chuangzuoniandai = chuangzuoniandai;
    }

    /**
     * 获取：创作年代
     */
    public String getChuangzuoniandai() {
        return chuangzuoniandai;
    }


    /**
     * 设置：印文释义
     */

    public void setYinwenshiyi(String yinwenshiyi) {
        this.yinwenshiyi = yinwenshiyi;
    }

    /**
     * 获取：印文释义
     */
    public String getYinwenshiyi() {
        return yinwenshiyi;
    }


    /**
     * 设置：作品详情
     */

    public void setZuopinxiangqing(String zuopinxiangqing) {
        this.zuopinxiangqing = zuopinxiangqing;
    }

    /**
     * 获取：作品详情
     */
    public String getZuopinxiangqing() {
        return zuopinxiangqing;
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
