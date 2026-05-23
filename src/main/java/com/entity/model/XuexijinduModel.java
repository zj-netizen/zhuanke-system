package com.entity.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;


/**
 * 学习进度
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public class XuexijinduModel implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 课程分类
     */

    private String kechengfenlei;

    /**
     * 图片
     */

    private String tupian;

    /**
     * 记录时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date jilushijian;

    /**
     * 学习进度
     */

    private String xuexijindu;

    /**
     * 学习内容
     */

    private String xuexineirong;

    /**
     * 用户账号
     */

    private String yonghuzhanghao;

    /**
     * 用户姓名
     */

    private String yonghuxingming;

    /**
     * 教师账号
     */

    private String jiaoshizhanghao;

    /**
     * 教师姓名
     */

    private String jiaoshixingming;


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
     * 设置：记录时间
     */

    public void setJilushijian(Date jilushijian) {
        this.jilushijian = jilushijian;
    }

    /**
     * 获取：记录时间
     */
    public Date getJilushijian() {
        return jilushijian;
    }


    /**
     * 设置：学习进度
     */

    public void setXuexijindu(String xuexijindu) {
        this.xuexijindu = xuexijindu;
    }

    /**
     * 获取：学习进度
     */
    public String getXuexijindu() {
        return xuexijindu;
    }


    /**
     * 设置：学习内容
     */

    public void setXuexineirong(String xuexineirong) {
        this.xuexineirong = xuexineirong;
    }

    /**
     * 获取：学习内容
     */
    public String getXuexineirong() {
        return xuexineirong;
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

}
