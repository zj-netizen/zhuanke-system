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
 * 作品展示
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
@TableName("zuopinzhanshi")
public class ZuopinzhanshiEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


    public ZuopinzhanshiEntity() {

    }

    public ZuopinzhanshiEntity(T t) {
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
     * 作品名称
     */

    private String zuopinmingcheng;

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

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd")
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
     * 设置：作品名称
     */
    public void setZuopinmingcheng(String zuopinmingcheng) {
        this.zuopinmingcheng = zuopinmingcheng;
    }

    /**
     * 获取：作品名称
     */
    public String getZuopinmingcheng() {
        return zuopinmingcheng;
    }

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
