package com.entity.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;


/**
 * 提交作业
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:41
 */
public class TijiaozuoyeModel implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 作业名称
     */

    private String zuoyemingcheng;

    /**
     * 提交文件
     */

    private String tijiaowenjian;

    /**
     * 提交时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date tijiaoshijian;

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
     * 设置：提交文件
     */

    public void setTijiaowenjian(String tijiaowenjian) {
        this.tijiaowenjian = tijiaowenjian;
    }

    /**
     * 获取：提交文件
     */
    public String getTijiaowenjian() {
        return tijiaowenjian;
    }


    /**
     * 设置：提交时间
     */

    public void setTijiaoshijian(Date tijiaoshijian) {
        this.tijiaoshijian = tijiaoshijian;
    }

    /**
     * 获取：提交时间
     */
    public Date getTijiaoshijian() {
        return tijiaoshijian;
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
