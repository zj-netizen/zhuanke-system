package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.BaominghuodongEntity;
import com.entity.view.BaominghuodongView;
import com.service.BaominghuodongService;
import com.utils.DeSensUtil;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * 报名活动
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
@RestController
@RequestMapping("/baominghuodong")
public class BaominghuodongController {
    @Autowired
    private BaominghuodongService baominghuodongService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, BaominghuodongEntity baominghuodong,
                  HttpServletRequest request) {
        String tableName = request.getSession().getAttribute("tableName").toString();
        if (tableName.equals("yonghu")) {
            baominghuodong.setYonghuzhanghao((String) request.getSession().getAttribute("username"));
        }
        //设置查询条件
        EntityWrapper<BaominghuodongEntity> ew = new EntityWrapper<BaominghuodongEntity>();


        //查询结果
        PageUtils page = baominghuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baominghuodong), params), params));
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
    public R list(@RequestParam Map<String, Object> params, BaominghuodongEntity baominghuodong,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<BaominghuodongEntity> ew = new EntityWrapper<BaominghuodongEntity>();

        //查询结果
        PageUtils page = baominghuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baominghuodong), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(BaominghuodongEntity baominghuodong) {
        EntityWrapper<BaominghuodongEntity> ew = new EntityWrapper<BaominghuodongEntity>();
        ew.allEq(MPUtil.allEQMapPre(baominghuodong, "baominghuodong"));
        return R.ok().put("data", baominghuodongService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(BaominghuodongEntity baominghuodong) {
        EntityWrapper<BaominghuodongEntity> ew = new EntityWrapper<BaominghuodongEntity>();
        ew.allEq(MPUtil.allEQMapPre(baominghuodong, "baominghuodong"));
        BaominghuodongView baominghuodongView = baominghuodongService.selectView(ew);
        return R.ok("查询报名活动成功").put("data", baominghuodongView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        BaominghuodongEntity baominghuodong = baominghuodongService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(baominghuodong, deSens);
        return R.ok().put("data", baominghuodong);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        BaominghuodongEntity baominghuodong = baominghuodongService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(baominghuodong, deSens);
        return R.ok().put("data", baominghuodong);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增报名活动")
    public R save(@RequestBody BaominghuodongEntity baominghuodong, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(baominghuodong);
        baominghuodongService.insert(baominghuodong);
        return R.ok().put("data", baominghuodong.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增报名活动")
    @RequestMapping("/add")
    public R add(@RequestBody BaominghuodongEntity baominghuodong, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(baominghuodong);
        baominghuodongService.insert(baominghuodong);
        return R.ok().put("data", baominghuodong.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改报名活动")
    public R update(@RequestBody BaominghuodongEntity baominghuodong, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(baominghuodong);
        //全部更新
        baominghuodongService.updateById(baominghuodong);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除报名活动")
    public R delete(@RequestBody Long[] ids) {
        baominghuodongService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


}
