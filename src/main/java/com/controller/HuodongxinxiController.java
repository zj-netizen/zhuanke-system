package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.HuodongxinxiEntity;
import com.entity.view.HuodongxinxiView;
import com.service.HuodongxinxiService;
import com.service.StoreupService;
import com.utils.DeSensUtil;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * 活动信息
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
@RestController
@RequestMapping("/huodongxinxi")
public class HuodongxinxiController {
    @Autowired
    private HuodongxinxiService huodongxinxiService;

    @Autowired
    private StoreupService storeupService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, HuodongxinxiEntity huodongxinxi,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<HuodongxinxiEntity> ew = new EntityWrapper<HuodongxinxiEntity>();


        //查询结果
        PageUtils page = huodongxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huodongxinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params, HuodongxinxiEntity huodongxinxi,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<HuodongxinxiEntity> ew = new EntityWrapper<HuodongxinxiEntity>();

        //查询结果
        PageUtils page = huodongxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huodongxinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(HuodongxinxiEntity huodongxinxi) {
        EntityWrapper<HuodongxinxiEntity> ew = new EntityWrapper<HuodongxinxiEntity>();
        ew.allEq(MPUtil.allEQMapPre(huodongxinxi, "huodongxinxi"));
        return R.ok().put("data", huodongxinxiService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuodongxinxiEntity huodongxinxi) {
        EntityWrapper<HuodongxinxiEntity> ew = new EntityWrapper<HuodongxinxiEntity>();
        ew.allEq(MPUtil.allEQMapPre(huodongxinxi, "huodongxinxi"));
        HuodongxinxiView huodongxinxiView = huodongxinxiService.selectView(ew);
        return R.ok("查询活动信息成功").put("data", huodongxinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        HuodongxinxiEntity huodongxinxi = huodongxinxiService.selectById(id);
        if (null == huodongxinxi.getClicknum()) {
            huodongxinxi.setClicknum(0);
        }
        huodongxinxi.setClicknum(huodongxinxi.getClicknum() + 1);
        huodongxinxi.setClicktime(new Date());
        huodongxinxiService.updateById(huodongxinxi);
        huodongxinxi = huodongxinxiService.selectView(new EntityWrapper<HuodongxinxiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(huodongxinxi, deSens);
        return R.ok().put("data", huodongxinxi);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        HuodongxinxiEntity huodongxinxi = huodongxinxiService.selectById(id);
        if (null == huodongxinxi.getClicknum()) {
            huodongxinxi.setClicknum(0);
        }
        huodongxinxi.setClicknum(huodongxinxi.getClicknum() + 1);
        huodongxinxi.setClicktime(new Date());
        huodongxinxiService.updateById(huodongxinxi);
        huodongxinxi = huodongxinxiService.selectView(new EntityWrapper<HuodongxinxiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(huodongxinxi, deSens);
        return R.ok().put("data", huodongxinxi);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增活动信息")
    public R save(@RequestBody HuodongxinxiEntity huodongxinxi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(huodongxinxi);
        huodongxinxiService.insert(huodongxinxi);
        return R.ok().put("data", huodongxinxi.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增活动信息")
    @RequestMapping("/add")
    public R add(@RequestBody HuodongxinxiEntity huodongxinxi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(huodongxinxi);
        huodongxinxiService.insert(huodongxinxi);
        return R.ok().put("data", huodongxinxi.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改活动信息")
    public R update(@RequestBody HuodongxinxiEntity huodongxinxi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(huodongxinxi);
        //全部更新
        huodongxinxiService.updateById(huodongxinxi);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除活动信息")
    public R delete(@RequestBody Long[] ids) {
        huodongxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 前台智能排序
     */
    @IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params, HuodongxinxiEntity huodongxinxi, HttpServletRequest request, String pre) {
        EntityWrapper<HuodongxinxiEntity> ew = new EntityWrapper<HuodongxinxiEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
        Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Object> entry = it.next();
            String key = entry.getKey();
            String newKey = entry.getKey();
            if (pre.endsWith(".")) {
                newMap.put(pre + newKey, entry.getValue());
            } else if (StringUtils.isEmpty(pre)) {
                newMap.put(newKey, entry.getValue());
            } else {
                newMap.put(pre + "." + newKey, entry.getValue());
            }
        }
        params.put("sort", "clicknum");
        params.put("order", "desc");

        PageUtils page = huodongxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huodongxinxi), params), params));
        return R.ok().put("data", page);
    }


}
