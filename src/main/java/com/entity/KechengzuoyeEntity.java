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
 * 课程作业
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
@TableName("kechengzuoye")
public class KechengzuoyeEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


    public KechengzuoyeEntity() {

    }

    public KechengzuoyeEntity(T t) {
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
     * 作业名称
     */

    private String zuoyemingcheng;

    /**
     * 作业要求
     */

    private String zuoyeyaoqiu;

    /**
     * 作业文件
     */

    private String zuoyewenjian;

    /**
     * 发布日期
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat
    private Date faburiqi;

    /**
     * 作业图片
     */

    private String zuoyetupian;

    /**
     * 教师账号
     */

    private String jiaoshizhanghao;

    /**
     * 教师姓名
     */

    private String jiaoshixingming;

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
     * 设置：作业名称
     */
    public void setZuoyemingcheng(String zuoyemingcheng) {
        this.zuoyemingcheng = zuoyemingcheng;
    }

    /**
     * 获取：作业名称
     */
    public String getZuoyemingcheng() {
        return zuoyemingcheng;
    }

    /**
     * 设置：作业要求
     */
    public void setZuoyeyaoqiu(String zuoyeyaoqiu) {
        this.zuoyeyaoqiu = zuoyeyaoqiu;
    }

    /**
     * 获取：作业要求
     */
    public String getZuoyeyaoqiu() {
        return zuoyeyaoqiu;
    }

    /**
     * 设置：作业文件
     */
    public void setZuoyewenjian(String zuoyewenjian) {
        this.zuoyewenjian = zuoyewenjian;
    }

    /**
     * 获取：作业文件
     */
    public String getZuoyewenjian() {
        return zuoyewenjian;
    }

    /**
     * 设置：发布日期
     */
    public void setFaburiqi(Date faburiqi) {
        this.faburiqi = faburiqi;
    }

    /**
     * 获取：发布日期
     */
    public Date getFaburiqi() {
        return faburiqi;
    }

    /**
     * 设置：作业图片
     */
    public void setZuoyetupian(String zuoyetupian) {
        this.zuoyetupian = zuoyetupian;
    }

    /**
     * 获取：作业图片
     */
    public String getZuoyetupian() {
        return zuoyetupian;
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
