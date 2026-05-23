package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.ZhuankegongjushangchengEntity;
import com.entity.view.ZhuankegongjushangchengView;
import com.service.StoreupService;
import com.service.ZhuankegongjushangchengService;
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
 * 篆刻工具商城
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:41
 */
@RestController
@RequestMapping("/zhuankegongjushangcheng")
public class ZhuankegongjushangchengController {
    @Autowired
    private ZhuankegongjushangchengService zhuankegongjushangchengService;

    @Autowired
    private StoreupService storeupService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, ZhuankegongjushangchengEntity zhuankegongjushangcheng,
                  @RequestParam(required = false) Double pricestart,
                  @RequestParam(required = false) Double priceend,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<ZhuankegongjushangchengEntity> ew = new EntityWrapper<ZhuankegongjushangchengEntity>();
        if (pricestart != null) ew.ge("price", pricestart);
        if (priceend != null) ew.le("price", priceend);


        //查询结果
        PageUtils page = zhuankegongjushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuankegongjushangcheng), params), params));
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
    public R list(@RequestParam Map<String, Object> params, ZhuankegongjushangchengEntity zhuankegongjushangcheng,
                  @RequestParam(required = false) Double pricestart,
                  @RequestParam(required = false) Double priceend,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<ZhuankegongjushangchengEntity> ew = new EntityWrapper<ZhuankegongjushangchengEntity>();
        if (pricestart != null) ew.ge("price", pricestart);
        if (priceend != null) ew.le("price", priceend);

        //查询结果
        PageUtils page = zhuankegongjushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuankegongjushangcheng), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(ZhuankegongjushangchengEntity zhuankegongjushangcheng) {
        EntityWrapper<ZhuankegongjushangchengEntity> ew = new EntityWrapper<ZhuankegongjushangchengEntity>();
        ew.allEq(MPUtil.allEQMapPre(zhuankegongjushangcheng, "zhuankegongjushangcheng"));
        return R.ok().put("data", zhuankegongjushangchengService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhuankegongjushangchengEntity zhuankegongjushangcheng) {
        EntityWrapper<ZhuankegongjushangchengEntity> ew = new EntityWrapper<ZhuankegongjushangchengEntity>();
        ew.allEq(MPUtil.allEQMapPre(zhuankegongjushangcheng, "zhuankegongjushangcheng"));
        ZhuankegongjushangchengView zhuankegongjushangchengView = zhuankegongjushangchengService.selectView(ew);
        return R.ok("查询篆刻工具商城成功").put("data", zhuankegongjushangchengView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        ZhuankegongjushangchengEntity zhuankegongjushangcheng = zhuankegongjushangchengService.selectById(id);
        if (null == zhuankegongjushangcheng.getClicknum()) {
            zhuankegongjushangcheng.setClicknum(0);
        }
        zhuankegongjushangcheng.setClicknum(zhuankegongjushangcheng.getClicknum() + 1);
        zhuankegongjushangcheng.setClicktime(new Date());
        zhuankegongjushangchengService.updateById(zhuankegongjushangcheng);
        zhuankegongjushangcheng = zhuankegongjushangchengService.selectView(new EntityWrapper<ZhuankegongjushangchengEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhuankegongjushangcheng, deSens);
        return R.ok().put("data", zhuankegongjushangcheng);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        ZhuankegongjushangchengEntity zhuankegongjushangcheng = zhuankegongjushangchengService.selectById(id);
        if (null == zhuankegongjushangcheng.getClicknum()) {
            zhuankegongjushangcheng.setClicknum(0);
        }
        zhuankegongjushangcheng.setClicknum(zhuankegongjushangcheng.getClicknum() + 1);
        zhuankegongjushangcheng.setClicktime(new Date());
        zhuankegongjushangchengService.updateById(zhuankegongjushangcheng);
        zhuankegongjushangcheng = zhuankegongjushangchengService.selectView(new EntityWrapper<ZhuankegongjushangchengEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhuankegongjushangcheng, deSens);
        return R.ok().put("data", zhuankegongjushangcheng);
    }


    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id, String type) {
        ZhuankegongjushangchengEntity zhuankegongjushangcheng = zhuankegongjushangchengService.selectById(id);
        if (type.equals("1")) {
            zhuankegongjushangcheng.setThumbsupnum(zhuankegongjushangcheng.getThumbsupnum() + 1);
        } else {
            zhuankegongjushangcheng.setCrazilynum(zhuankegongjushangcheng.getCrazilynum() + 1);
        }
        zhuankegongjushangchengService.updateById(zhuankegongjushangcheng);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增篆刻工具商城")
    public R save(@RequestBody ZhuankegongjushangchengEntity zhuankegongjushangcheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(zhuankegongjushangcheng);
        zhuankegongjushangchengService.insert(zhuankegongjushangcheng);
        return R.ok().put("data", zhuankegongjushangcheng.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增篆刻工具商城")
    @RequestMapping("/add")
    public R add(@RequestBody ZhuankegongjushangchengEntity zhuankegongjushangcheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(zhuankegongjushangcheng);
        zhuankegongjushangchengService.insert(zhuankegongjushangcheng);
        return R.ok().put("data", zhuankegongjushangcheng.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改篆刻工具商城")
    public R update(@RequestBody ZhuankegongjushangchengEntity zhuankegongjushangcheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(zhuankegongjushangcheng);
        //全部更新
        zhuankegongjushangchengService.updateById(zhuankegongjushangcheng);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除篆刻工具商城")
    public R delete(@RequestBody Long[] ids) {
        zhuankegongjushangchengService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 前台智能排序
     */
    @IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params, ZhuankegongjushangchengEntity zhuankegongjushangcheng, HttpServletRequest request, String pre) {
        EntityWrapper<ZhuankegongjushangchengEntity> ew = new EntityWrapper<ZhuankegongjushangchengEntity>();
        ew.eq("onshelves", "1");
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

        PageUtils page = zhuankegongjushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuankegongjushangcheng), params), params));
        return R.ok().put("data", page);
    }


}
