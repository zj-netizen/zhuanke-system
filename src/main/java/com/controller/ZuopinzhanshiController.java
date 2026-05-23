package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.ZuopinzhanshiEntity;
import com.entity.view.ZuopinzhanshiView;
import com.service.StoreupService;
import com.service.ZuopinzhanshiService;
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
 * 作品展示
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:39
 */
@RestController
@RequestMapping("/zuopinzhanshi")
public class ZuopinzhanshiController {
    @Autowired
    private ZuopinzhanshiService zuopinzhanshiService;

    @Autowired
    private StoreupService storeupService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, ZuopinzhanshiEntity zuopinzhanshi,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<ZuopinzhanshiEntity> ew = new EntityWrapper<ZuopinzhanshiEntity>();


        //查询结果
        PageUtils page = zuopinzhanshiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuopinzhanshi), params), params));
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
    public R list(@RequestParam Map<String, Object> params, ZuopinzhanshiEntity zuopinzhanshi,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<ZuopinzhanshiEntity> ew = new EntityWrapper<ZuopinzhanshiEntity>();

        //查询结果
        PageUtils page = zuopinzhanshiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuopinzhanshi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(ZuopinzhanshiEntity zuopinzhanshi) {
        EntityWrapper<ZuopinzhanshiEntity> ew = new EntityWrapper<ZuopinzhanshiEntity>();
        ew.allEq(MPUtil.allEQMapPre(zuopinzhanshi, "zuopinzhanshi"));
        return R.ok().put("data", zuopinzhanshiService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZuopinzhanshiEntity zuopinzhanshi) {
        EntityWrapper<ZuopinzhanshiEntity> ew = new EntityWrapper<ZuopinzhanshiEntity>();
        ew.allEq(MPUtil.allEQMapPre(zuopinzhanshi, "zuopinzhanshi"));
        ZuopinzhanshiView zuopinzhanshiView = zuopinzhanshiService.selectView(ew);
        return R.ok("查询作品展示成功").put("data", zuopinzhanshiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        ZuopinzhanshiEntity zuopinzhanshi = zuopinzhanshiService.selectById(id);
        if (null == zuopinzhanshi.getClicknum()) {
            zuopinzhanshi.setClicknum(0);
        }
        zuopinzhanshi.setClicknum(zuopinzhanshi.getClicknum() + 1);
        zuopinzhanshi.setClicktime(new Date());
        zuopinzhanshiService.updateById(zuopinzhanshi);
        zuopinzhanshi = zuopinzhanshiService.selectView(new EntityWrapper<ZuopinzhanshiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zuopinzhanshi, deSens);
        return R.ok().put("data", zuopinzhanshi);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        ZuopinzhanshiEntity zuopinzhanshi = zuopinzhanshiService.selectById(id);
        if (null == zuopinzhanshi.getClicknum()) {
            zuopinzhanshi.setClicknum(0);
        }
        zuopinzhanshi.setClicknum(zuopinzhanshi.getClicknum() + 1);
        zuopinzhanshi.setClicktime(new Date());
        zuopinzhanshiService.updateById(zuopinzhanshi);
        zuopinzhanshi = zuopinzhanshiService.selectView(new EntityWrapper<ZuopinzhanshiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zuopinzhanshi, deSens);
        return R.ok().put("data", zuopinzhanshi);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增作品展示")
    public R save(@RequestBody ZuopinzhanshiEntity zuopinzhanshi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(zuopinzhanshi);
        zuopinzhanshiService.insert(zuopinzhanshi);
        return R.ok().put("data", zuopinzhanshi.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增作品展示")
    @RequestMapping("/add")
    public R add(@RequestBody ZuopinzhanshiEntity zuopinzhanshi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(zuopinzhanshi);
        zuopinzhanshiService.insert(zuopinzhanshi);
        return R.ok().put("data", zuopinzhanshi.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改作品展示")
    public R update(@RequestBody ZuopinzhanshiEntity zuopinzhanshi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(zuopinzhanshi);
        //全部更新
        zuopinzhanshiService.updateById(zuopinzhanshi);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除作品展示")
    public R delete(@RequestBody Long[] ids) {
        zuopinzhanshiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 前台智能排序
     */
    @IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params, ZuopinzhanshiEntity zuopinzhanshi, HttpServletRequest request, String pre) {
        EntityWrapper<ZuopinzhanshiEntity> ew = new EntityWrapper<ZuopinzhanshiEntity>();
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

        PageUtils page = zuopinzhanshiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuopinzhanshi), params), params));
        return R.ok().put("data", page);
    }


}
