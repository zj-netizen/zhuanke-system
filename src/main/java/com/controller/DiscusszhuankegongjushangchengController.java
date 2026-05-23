package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.DiscusszhuankegongjushangchengEntity;
import com.entity.view.DiscusszhuankegongjushangchengView;
import com.service.DiscusszhuankegongjushangchengService;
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
 * 篆刻工具商城评论表
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:45
 */
@RestController
@RequestMapping("/discusszhuankegongjushangcheng")
public class DiscusszhuankegongjushangchengController {
    @Autowired
    private DiscusszhuankegongjushangchengService discusszhuankegongjushangchengService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<DiscusszhuankegongjushangchengEntity> ew = new EntityWrapper<DiscusszhuankegongjushangchengEntity>();


        //查询结果
        PageUtils page = discusszhuankegongjushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusszhuankegongjushangcheng), params), params));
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
    public R list(@RequestParam Map<String, Object> params, DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<DiscusszhuankegongjushangchengEntity> ew = new EntityWrapper<DiscusszhuankegongjushangchengEntity>();

        //查询结果
        PageUtils page = discusszhuankegongjushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusszhuankegongjushangcheng), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng) {
        EntityWrapper<DiscusszhuankegongjushangchengEntity> ew = new EntityWrapper<DiscusszhuankegongjushangchengEntity>();
        ew.allEq(MPUtil.allEQMapPre(discusszhuankegongjushangcheng, "discusszhuankegongjushangcheng"));
        return R.ok().put("data", discusszhuankegongjushangchengService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng) {
        EntityWrapper<DiscusszhuankegongjushangchengEntity> ew = new EntityWrapper<DiscusszhuankegongjushangchengEntity>();
        ew.allEq(MPUtil.allEQMapPre(discusszhuankegongjushangcheng, "discusszhuankegongjushangcheng"));
        DiscusszhuankegongjushangchengView discusszhuankegongjushangchengView = discusszhuankegongjushangchengService.selectView(ew);
        return R.ok("查询篆刻工具商城评论表成功").put("data", discusszhuankegongjushangchengView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng = discusszhuankegongjushangchengService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discusszhuankegongjushangcheng, deSens);
        return R.ok().put("data", discusszhuankegongjushangcheng);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng = discusszhuankegongjushangchengService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discusszhuankegongjushangcheng, deSens);
        return R.ok().put("data", discusszhuankegongjushangcheng);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增篆刻工具商城评论表")
    public R save(@RequestBody DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discusszhuankegongjushangcheng);
        discusszhuankegongjushangchengService.insert(discusszhuankegongjushangcheng);
        return R.ok().put("data", discusszhuankegongjushangcheng.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增篆刻工具商城评论表")
    @RequestMapping("/add")
    public R add(@RequestBody DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discusszhuankegongjushangcheng);
        discusszhuankegongjushangchengService.insert(discusszhuankegongjushangcheng);
        return R.ok().put("data", discusszhuankegongjushangcheng.getId());
    }


    /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username) {
        DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng = discusszhuankegongjushangchengService.selectOne(new EntityWrapper<DiscusszhuankegongjushangchengEntity>().eq("", username));
        return R.ok().put("data", discusszhuankegongjushangcheng);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discusszhuankegongjushangcheng);
        //全部更新
        discusszhuankegongjushangchengService.updateById(discusszhuankegongjushangcheng);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除篆刻工具商城评论表")
    public R delete(@RequestBody Long[] ids) {
        discusszhuankegongjushangchengService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 前台智能排序
     */
    @IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params, DiscusszhuankegongjushangchengEntity discusszhuankegongjushangcheng, HttpServletRequest request, String pre) {
        EntityWrapper<DiscusszhuankegongjushangchengEntity> ew = new EntityWrapper<DiscusszhuankegongjushangchengEntity>();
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
        params.put("sort", "clicktime");
        params.put("order", "desc");

        PageUtils page = discusszhuankegongjushangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusszhuankegongjushangcheng), params), params));
        return R.ok().put("data", page);
    }


}
