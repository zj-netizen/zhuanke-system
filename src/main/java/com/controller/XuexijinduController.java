package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.XuexijinduEntity;
import com.entity.view.XuexijinduView;
import com.service.XuexijinduService;
import com.utils.DeSensUtil;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * 学习进度
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
@RestController
@RequestMapping("/xuexijindu")
public class XuexijinduController {
    @Autowired
    private XuexijinduService xuexijinduService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, XuexijinduEntity xuexijindu,
                  HttpServletRequest request) {
        String tableName = request.getSession().getAttribute("tableName").toString();
        if (tableName.equals("yonghu")) {
            xuexijindu.setYonghuzhanghao((String) request.getSession().getAttribute("username"));
        }
        if (tableName.equals("jiaoshi")) {
            xuexijindu.setJiaoshizhanghao((String) request.getSession().getAttribute("username"));
        }
        //设置查询条件
        EntityWrapper<XuexijinduEntity> ew = new EntityWrapper<XuexijinduEntity>();


        //查询结果
        PageUtils page = xuexijinduService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuexijindu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }

    /**
     * 前台列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, XuexijinduEntity xuexijindu,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<XuexijinduEntity> ew = new EntityWrapper<XuexijinduEntity>();

        //查询结果
        PageUtils page = xuexijinduService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuexijindu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(XuexijinduEntity xuexijindu) {
        EntityWrapper<XuexijinduEntity> ew = new EntityWrapper<XuexijinduEntity>();
        ew.allEq(MPUtil.allEQMapPre(xuexijindu, "xuexijindu"));
        return R.ok().put("data", xuexijinduService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XuexijinduEntity xuexijindu) {
        EntityWrapper<XuexijinduEntity> ew = new EntityWrapper<XuexijinduEntity>();
        ew.allEq(MPUtil.allEQMapPre(xuexijindu, "xuexijindu"));
        XuexijinduView xuexijinduView = xuexijinduService.selectView(ew);
        return R.ok("查询学习进度成功").put("data", xuexijinduView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        XuexijinduEntity xuexijindu = xuexijinduService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xuexijindu, deSens);
        return R.ok().put("data", xuexijindu);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        XuexijinduEntity xuexijindu = xuexijinduService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xuexijindu, deSens);
        return R.ok().put("data", xuexijindu);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增学习进度")
    public R save(@RequestBody XuexijinduEntity xuexijindu, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(xuexijindu);
        xuexijinduService.insert(xuexijindu);
        return R.ok().put("data", xuexijindu.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增学习进度")
    @RequestMapping("/add")
    public R add(@RequestBody XuexijinduEntity xuexijindu, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(xuexijindu);
        xuexijinduService.insert(xuexijindu);
        return R.ok().put("data", xuexijindu.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改学习进度")
    public R update(@RequestBody XuexijinduEntity xuexijindu, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(xuexijindu);
        //全部更新
        xuexijinduService.updateById(xuexijindu);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除学习进度")
    public R delete(@RequestBody Long[] ids) {
        xuexijinduService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


}
