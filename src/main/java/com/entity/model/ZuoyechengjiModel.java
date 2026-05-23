package com.entity.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;


/**
 * 作业成绩
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:41
 */
public class ZuoyechengjiModel implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 作业名称
     */

    private String zuoyemingcheng;

    /**
     * 图片
     */

    private String tupian;

    /**
     * 作业成绩
     */

    private String zuoyechengji;

    /**
     * 发布日期
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date faburiqi;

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

    /**
     * 成绩寄语
     */

    private String chengjijiyu;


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
     * 设置：作业成绩
     */

    public void setZuoyechengji(String zuoyechengji) {
        this.zuoyechengji = zuoyechengji;
    }

    /**
     * 获取：作业成绩
     */
    public String getZuoyechengji() {
        return zuoyechengji;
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


    /**
     * 设置：成绩寄语
     */

    public void setChengjijiyu(String chengjijiyu) {
        this.chengjijiyu = chengjijiyu;
    }

    /**
     * 获取：成绩寄语
     */
    public String getChengjijiyu() {
        return chengjijiyu;
    }

}
