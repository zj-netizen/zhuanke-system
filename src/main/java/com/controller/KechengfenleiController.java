package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.KechengfenleiEntity;
import com.entity.view.KechengfenleiView;
import com.service.KechengfenleiService;
import com.utils.DeSensUtil;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * 课程分类
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
@RestController
@RequestMapping("/kechengfenlei")
public class KechengfenleiController {
    @Autowired
    private KechengfenleiService kechengfenleiService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, KechengfenleiEntity kechengfenlei,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<KechengfenleiEntity> ew = new EntityWrapper<KechengfenleiEntity>();


        //查询结果
        PageUtils page = kechengfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kechengfenlei), params), params));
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
    public R list(@RequestParam Map<String, Object> params, KechengfenleiEntity kechengfenlei,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<KechengfenleiEntity> ew = new EntityWrapper<KechengfenleiEntity>();

        //查询结果
        PageUtils page = kechengfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kechengfenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(KechengfenleiEntity kechengfenlei) {
        EntityWrapper<KechengfenleiEntity> ew = new EntityWrapper<KechengfenleiEntity>();
        ew.allEq(MPUtil.allEQMapPre(kechengfenlei, "kechengfenlei"));
        return R.ok().put("data", kechengfenleiService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KechengfenleiEntity kechengfenlei) {
        EntityWrapper<KechengfenleiEntity> ew = new EntityWrapper<KechengfenleiEntity>();
        ew.allEq(MPUtil.allEQMapPre(kechengfenlei, "kechengfenlei"));
        KechengfenleiView kechengfenleiView = kechengfenleiService.selectView(ew);
        return R.ok("查询课程分类成功").put("data", kechengfenleiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        KechengfenleiEntity kechengfenlei = kechengfenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kechengfenlei, deSens);
        return R.ok().put("data", kechengfenlei);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        KechengfenleiEntity kechengfenlei = kechengfenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kechengfenlei, deSens);
        return R.ok().put("data", kechengfenlei);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增课程分类")
    public R save(@RequestBody KechengfenleiEntity kechengfenlei, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(kechengfenlei);
        kechengfenleiService.insert(kechengfenlei);
        return R.ok().put("data", kechengfenlei.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增课程分类")
    @RequestMapping("/add")
    public R add(@RequestBody KechengfenleiEntity kechengfenlei, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(kechengfenlei);
        kechengfenleiService.insert(kechengfenlei);
        return R.ok().put("data", kechengfenlei.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改课程分类")
    public R update(@RequestBody KechengfenleiEntity kechengfenlei, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(kechengfenlei);
        //全部更新
        kechengfenleiService.updateById(kechengfenlei);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除课程分类")
    public R delete(@RequestBody Long[] ids) {
        kechengfenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


}
