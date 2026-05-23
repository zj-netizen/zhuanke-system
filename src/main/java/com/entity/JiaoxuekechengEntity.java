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
 * 教学课程
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
@TableName("jiaoxuekecheng")
public class JiaoxuekechengEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


    public JiaoxuekechengEntity() {

    }

    public JiaoxuekechengEntity(T t) {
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
     * 课程名称
     */

    private String kechengmingcheng;

    /**
     * 课程分类
     */

    private String kechengfenlei;

    /**
     * 课程封面
     */

    private String kechengfengmian;

    /**
     * 课程附件
     */

    private String kechengfujian;

    /**
     * 上课时间
     */

    private String shangkeshijian;

    /**
     * 发布时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat
    private Date fabushijian;

    /**
     * 教师账号
     */

    private String jiaoshizhanghao;

    /**
     * 教师姓名
     */

    private String jiaoshixingming;

    /**
     * 课程介绍
     */

    private String kechengjieshao;

    /**
     * 教学大纲
     */

    private String jiaoxuedagang;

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
     * 设置：课程名称
     */
    public void setKechengmingcheng(String kechengmingcheng) {
        this.kechengmingcheng = kechengmingcheng;
    }

    /**
     * 获取：课程名称
     */
    public String getKechengmingcheng() {
        return kechengmingcheng;
    }

    /**
     * 设置：课程分类
     */
    public void setKechengfenlei(String kechengfenlei) {
        this.kechengfenlei = kechengfenlei;
    }

    /**
     * 获取：课程分类
     */
    public String getKechengfenlei() {
        return kechengfenlei;
    }

    /**
     * 设置：课程封面
     */
    public void setKechengfengmian(String kechengfengmian) {
        this.kechengfengmian = kechengfengmian;
    }

    /**
     * 获取：课程封面
     */
    public String getKechengfengmian() {
        return kechengfengmian;
    }

    /**
     * 设置：课程附件
     */
    public void setKechengfujian(String kechengfujian) {
        this.kechengfujian = kechengfujian;
    }

    /**
     * 获取：课程附件
     */
    public String getKechengfujian() {
        return kechengfujian;
    }

    /**
     * 设置：上课时间
     */
    public void setShangkeshijian(String shangkeshijian) {
        this.shangkeshijian = shangkeshijian;
    }

    /**
     * 获取：上课时间
     */
    public String getShangkeshijian() {
        return shangkeshijian;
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
     * 设置：教师账号
     */
    public void setJiaoshizhanghao(String jiaoshizhanghao) {
        this.jiaoshizhanghao = jiaoshizhanghao;
    }

    /**
     * 获取：教师账号
     */
    public String getJiaoshizhanghao() {
        return jiaoshizhanghao;
    }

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
     * 设置：课程介绍
     */
    public void setKechengjieshao(String kechengjieshao) {
        this.kechengjieshao = kechengjieshao;
    }

    /**
     * 获取：课程介绍
     */
    public String getKechengjieshao() {
        return kechengjieshao;
    }

    /**
     * 设置：教学大纲
     */
    public void setJiaoxuedagang(String jiaoxuedagang) {
        this.jiaoxuedagang = jiaoxuedagang;
    }

    /**
     * 获取：教学大纲
     */
    public String getJiaoxuedagang() {
        return jiaoxuedagang;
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
