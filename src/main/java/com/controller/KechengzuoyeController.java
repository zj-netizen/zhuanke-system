package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.KechengzuoyeEntity;
import com.entity.view.KechengzuoyeView;
import com.service.KechengzuoyeService;
import com.utils.DeSensUtil;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * 课程作业
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
@RestController
@RequestMapping("/kechengzuoye")
public class KechengzuoyeController {
    @Autowired
    private KechengzuoyeService kechengzuoyeService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, KechengzuoyeEntity kechengzuoye,
                  HttpServletRequest request) {
        String tableName = request.getSession().getAttribute("tableName").toString();
        if (tableName.equals("jiaoshi")) {
            kechengzuoye.setJiaoshizhanghao((String) request.getSession().getAttribute("username"));
        }
        if (tableName.equals("yonghu")) {
            kechengzuoye.setYonghuzhanghao((String) request.getSession().getAttribute("username"));
        }
        //设置查询条件
        EntityWrapper<KechengzuoyeEntity> ew = new EntityWrapper<KechengzuoyeEntity>();


        //查询结果
        PageUtils page = kechengzuoyeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kechengzuoye), params), params));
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
    public R list(@RequestParam Map<String, Object> params, KechengzuoyeEntity kechengzuoye,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<KechengzuoyeEntity> ew = new EntityWrapper<KechengzuoyeEntity>();

        //查询结果
        PageUtils page = kechengzuoyeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kechengzuoye), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(KechengzuoyeEntity kechengzuoye) {
        EntityWrapper<KechengzuoyeEntity> ew = new EntityWrapper<KechengzuoyeEntity>();
        ew.allEq(MPUtil.allEQMapPre(kechengzuoye, "kechengzuoye"));
        return R.ok().put("data", kechengzuoyeService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KechengzuoyeEntity kechengzuoye) {
        EntityWrapper<KechengzuoyeEntity> ew = new EntityWrapper<KechengzuoyeEntity>();
        ew.allEq(MPUtil.allEQMapPre(kechengzuoye, "kechengzuoye"));
        KechengzuoyeView kechengzuoyeView = kechengzuoyeService.selectView(ew);
        return R.ok("查询课程作业成功").put("data", kechengzuoyeView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        KechengzuoyeEntity kechengzuoye = kechengzuoyeService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kechengzuoye, deSens);
        return R.ok().put("data", kechengzuoye);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        KechengzuoyeEntity kechengzuoye = kechengzuoyeService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kechengzuoye, deSens);
        return R.ok().put("data", kechengzuoye);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增课程作业")
    public R save(@RequestBody KechengzuoyeEntity kechengzuoye, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(kechengzuoye);
        kechengzuoyeService.insert(kechengzuoye);
        return R.ok().put("data", kechengzuoye.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增课程作业")
    @RequestMapping("/add")
    public R add(@RequestBody KechengzuoyeEntity kechengzuoye, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(kechengzuoye);
        kechengzuoyeService.insert(kechengzuoye);
        return R.ok().put("data", kechengzuoye.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改课程作业")
    public R update(@RequestBody KechengzuoyeEntity kechengzuoye, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(kechengzuoye);
        //全部更新
        kechengzuoyeService.updateById(kechengzuoye);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除课程作业")
    public R delete(@RequestBody Long[] ids) {
        kechengzuoyeService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


}
