package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.ZuoyechengjiEntity;
import com.entity.view.ZuoyechengjiView;
import com.service.ZuoyechengjiService;
import com.utils.DeSensUtil;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * 作业成绩
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:41
 */
@RestController
@RequestMapping("/zuoyechengji")
public class ZuoyechengjiController {
    @Autowired
    private ZuoyechengjiService zuoyechengjiService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, ZuoyechengjiEntity zuoyechengji,
                  HttpServletRequest request) {
        String tableName = request.getSession().getAttribute("tableName").toString();
        if (tableName.equals("jiaoshi")) {
            zuoyechengji.setJiaoshizhanghao((String) request.getSession().getAttribute("username"));
        }
        if (tableName.equals("yonghu")) {
            zuoyechengji.setYonghuzhanghao((String) request.getSession().getAttribute("username"));
        }
        //设置查询条件
        EntityWrapper<ZuoyechengjiEntity> ew = new EntityWrapper<ZuoyechengjiEntity>();


        //查询结果
        PageUtils page = zuoyechengjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuoyechengji), params), params));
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
    public R list(@RequestParam Map<String, Object> params, ZuoyechengjiEntity zuoyechengji,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<ZuoyechengjiEntity> ew = new EntityWrapper<ZuoyechengjiEntity>();

        //查询结果
        PageUtils page = zuoyechengjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuoyechengji), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(ZuoyechengjiEntity zuoyechengji) {
        EntityWrapper<ZuoyechengjiEntity> ew = new EntityWrapper<ZuoyechengjiEntity>();
        ew.allEq(MPUtil.allEQMapPre(zuoyechengji, "zuoyechengji"));
        return R.ok().put("data", zuoyechengjiService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZuoyechengjiEntity zuoyechengji) {
        EntityWrapper<ZuoyechengjiEntity> ew = new EntityWrapper<ZuoyechengjiEntity>();
        ew.allEq(MPUtil.allEQMapPre(zuoyechengji, "zuoyechengji"));
        ZuoyechengjiView zuoyechengjiView = zuoyechengjiService.selectView(ew);
        return R.ok("查询作业成绩成功").put("data", zuoyechengjiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        ZuoyechengjiEntity zuoyechengji = zuoyechengjiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zuoyechengji, deSens);
        return R.ok().put("data", zuoyechengji);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        ZuoyechengjiEntity zuoyechengji = zuoyechengjiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zuoyechengji, deSens);
        return R.ok().put("data", zuoyechengji);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增作业成绩")
    public R save(@RequestBody ZuoyechengjiEntity zuoyechengji, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(zuoyechengji);
        zuoyechengjiService.insert(zuoyechengji);
        return R.ok().put("data", zuoyechengji.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增作业成绩")
    @RequestMapping("/add")
    public R add(@RequestBody ZuoyechengjiEntity zuoyechengji, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(zuoyechengji);
        zuoyechengjiService.insert(zuoyechengji);
        return R.ok().put("data", zuoyechengji.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改作业成绩")
    public R update(@RequestBody ZuoyechengjiEntity zuoyechengji, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(zuoyechengji);
        //全部更新
        zuoyechengjiService.updateById(zuoyechengji);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除作业成绩")
    public R delete(@RequestBody Long[] ids) {
        zuoyechengjiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


}
