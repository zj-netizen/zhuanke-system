package com.entity.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;


/**
 * 教学资源
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
public class JiaoxueziyuanModel implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 资源类型
     */

    private String ziyuanleixing;

    /**
     * 资源图片
     */

    private String ziyuantupian;

    /**
     * 资源文件
     */

    private String ziyuanwenjian;

    /**
     * 资源视频
     */

    private String ziyuanshipin;

    /**
     * 资源详情
     */

    private String ziyuanxiangqing;

    /**
     * 发布时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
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
     * 设置：资源类型
     */

    public void setZiyuanleixing(String ziyuanleixing) {
        this.ziyuanleixing = ziyuanleixing;
    }

    /**
     * 获取：资源类型
     */
    public String getZiyuanleixing() {
        return ziyuanleixing;
    }


    /**
     * 设置：资源图片
     */

    public void setZiyuantupian(String ziyuantupian) {
        this.ziyuantupian = ziyuantupian;
    }

    /**
     * 获取：资源图片
     */
    public String getZiyuantupian() {
        return ziyuantupian;
    }


    /**
     * 设置：资源文件
     */

    public void setZiyuanwenjian(String ziyuanwenjian) {
        this.ziyuanwenjian = ziyuanwenjian;
    }

    /**
     * 获取：资源文件
     */
    public String getZiyuanwenjian() {
        return ziyuanwenjian;
    }


    /**
     * 设置：资源视频
     */

    public void setZiyuanshipin(String ziyuanshipin) {
        this.ziyuanshipin = ziyuanshipin;
    }

    /**
     * 获取：资源视频
     */
    public String getZiyuanshipin() {
        return ziyuanshipin;
    }


    /**
     * 设置：资源详情
     */

    public void setZiyuanxiangqing(String ziyuanxiangqing) {
        this.ziyuanxiangqing = ziyuanxiangqing;
    }

    /**
     * 获取：资源详情
     */
    public String getZiyuanxiangqing() {
        return ziyuanxiangqing;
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
