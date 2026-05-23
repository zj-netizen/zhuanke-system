package com.entity.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;


/**
 * 选课信息
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
public class XuankexinxiModel implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 课程分类
     */

    private String kechengfenlei;

    /**
     * 课程封面
     */

    private String kechengfengmian;

    /**
     * 教师账号
     */

    private String jiaoshizhanghao;

    /**
     * 教师姓名
     */

    private String jiaoshixingming;

    /**
     * 选课时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date xuankeshijian;

    /**
     * 用户账号
     */

    private String yonghuzhanghao;

    /**
     * 用户姓名
     */

    private String yonghuxingming;

    /**
     * 选课备注
     */

    private String xuankebeizhu;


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
     * 设置：选课时间
     */

    public void setXuankeshijian(Date xuankeshijian) {
        this.xuankeshijian = xuankeshijian;
    }

    /**
     * 获取：选课时间
     */
    public Date getXuankeshijian() {
        return xuankeshijian;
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
     * 设置：选课备注
     */

    public void setXuankebeizhu(String xuankebeizhu) {
        this.xuankebeizhu = xuankebeizhu;
    }

    /**
     * 获取：选课备注
     */
    public String getXuankebeizhu() {
        return xuankebeizhu;
    }

}
