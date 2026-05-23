package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.ShangpinfenleiEntity;
import com.entity.view.ShangpinfenleiView;
import com.service.ShangpinfenleiService;
import com.utils.DeSensUtil;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * 商品分类
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:41
 */
@RestController
@RequestMapping("/shangpinfenlei")
public class ShangpinfenleiController {
    @Autowired
    private ShangpinfenleiService shangpinfenleiService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, ShangpinfenleiEntity shangpinfenlei,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<ShangpinfenleiEntity> ew = new EntityWrapper<ShangpinfenleiEntity>();


        //查询结果
        PageUtils page = shangpinfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shangpinfenlei), params), params));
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
    public R list(@RequestParam Map<String, Object> params, ShangpinfenleiEntity shangpinfenlei,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<ShangpinfenleiEntity> ew = new EntityWrapper<ShangpinfenleiEntity>();

        //查询结果
        PageUtils page = shangpinfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shangpinfenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(ShangpinfenleiEntity shangpinfenlei) {
        EntityWrapper<ShangpinfenleiEntity> ew = new EntityWrapper<ShangpinfenleiEntity>();
        ew.allEq(MPUtil.allEQMapPre(shangpinfenlei, "shangpinfenlei"));
        return R.ok().put("data", shangpinfenleiService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShangpinfenleiEntity shangpinfenlei) {
        EntityWrapper<ShangpinfenleiEntity> ew = new EntityWrapper<ShangpinfenleiEntity>();
        ew.allEq(MPUtil.allEQMapPre(shangpinfenlei, "shangpinfenlei"));
        ShangpinfenleiView shangpinfenleiView = shangpinfenleiService.selectView(ew);
        return R.ok("查询商品分类成功").put("data", shangpinfenleiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        ShangpinfenleiEntity shangpinfenlei = shangpinfenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shangpinfenlei, deSens);
        return R.ok().put("data", shangpinfenlei);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        ShangpinfenleiEntity shangpinfenlei = shangpinfenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shangpinfenlei, deSens);
        return R.ok().put("data", shangpinfenlei);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增商品分类")
    public R save(@RequestBody ShangpinfenleiEntity shangpinfenlei, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(shangpinfenlei);
        shangpinfenleiService.insert(shangpinfenlei);
        return R.ok().put("data", shangpinfenlei.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增商品分类")
    @RequestMapping("/add")
    public R add(@RequestBody ShangpinfenleiEntity shangpinfenlei, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(shangpinfenlei);
        shangpinfenleiService.insert(shangpinfenlei);
        return R.ok().put("data", shangpinfenlei.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改商品分类")
    public R update(@RequestBody ShangpinfenleiEntity shangpinfenlei, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(shangpinfenlei);
        //全部更新
        shangpinfenleiService.updateById(shangpinfenlei);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除商品分类")
    public R delete(@RequestBody Long[] ids) {
        shangpinfenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


}
