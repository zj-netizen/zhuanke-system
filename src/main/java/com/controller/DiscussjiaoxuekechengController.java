package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.DiscussjiaoxuekechengEntity;
import com.entity.view.DiscussjiaoxuekechengView;
import com.service.DiscussjiaoxuekechengService;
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
 * 教学课程评论表
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:45
 */
@RestController
@RequestMapping("/discussjiaoxuekecheng")
public class DiscussjiaoxuekechengController {
    @Autowired
    private DiscussjiaoxuekechengService discussjiaoxuekechengService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, DiscussjiaoxuekechengEntity discussjiaoxuekecheng,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<DiscussjiaoxuekechengEntity> ew = new EntityWrapper<DiscussjiaoxuekechengEntity>();


        //查询结果
        PageUtils page = discussjiaoxuekechengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjiaoxuekecheng), params), params));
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
    public R list(@RequestParam Map<String, Object> params, DiscussjiaoxuekechengEntity discussjiaoxuekecheng,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<DiscussjiaoxuekechengEntity> ew = new EntityWrapper<DiscussjiaoxuekechengEntity>();

        //查询结果
        PageUtils page = discussjiaoxuekechengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjiaoxuekecheng), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(DiscussjiaoxuekechengEntity discussjiaoxuekecheng) {
        EntityWrapper<DiscussjiaoxuekechengEntity> ew = new EntityWrapper<DiscussjiaoxuekechengEntity>();
        ew.allEq(MPUtil.allEQMapPre(discussjiaoxuekecheng, "discussjiaoxuekecheng"));
        return R.ok().put("data", discussjiaoxuekechengService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussjiaoxuekechengEntity discussjiaoxuekecheng) {
        EntityWrapper<DiscussjiaoxuekechengEntity> ew = new EntityWrapper<DiscussjiaoxuekechengEntity>();
        ew.allEq(MPUtil.allEQMapPre(discussjiaoxuekecheng, "discussjiaoxuekecheng"));
        DiscussjiaoxuekechengView discussjiaoxuekechengView = discussjiaoxuekechengService.selectView(ew);
        return R.ok("查询教学课程评论表成功").put("data", discussjiaoxuekechengView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        DiscussjiaoxuekechengEntity discussjiaoxuekecheng = discussjiaoxuekechengService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussjiaoxuekecheng, deSens);
        return R.ok().put("data", discussjiaoxuekecheng);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        DiscussjiaoxuekechengEntity discussjiaoxuekecheng = discussjiaoxuekechengService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussjiaoxuekecheng, deSens);
        return R.ok().put("data", discussjiaoxuekecheng);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增教学课程评论表")
    public R save(@RequestBody DiscussjiaoxuekechengEntity discussjiaoxuekecheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discussjiaoxuekecheng);
        discussjiaoxuekechengService.insert(discussjiaoxuekecheng);
        return R.ok().put("data", discussjiaoxuekecheng.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增教学课程评论表")
    @RequestMapping("/add")
    public R add(@RequestBody DiscussjiaoxuekechengEntity discussjiaoxuekecheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discussjiaoxuekecheng);
        discussjiaoxuekechengService.insert(discussjiaoxuekecheng);
        return R.ok().put("data", discussjiaoxuekecheng.getId());
    }


    /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username) {
        DiscussjiaoxuekechengEntity discussjiaoxuekecheng = discussjiaoxuekechengService.selectOne(new EntityWrapper<DiscussjiaoxuekechengEntity>().eq("", username));
        return R.ok().put("data", discussjiaoxuekecheng);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussjiaoxuekechengEntity discussjiaoxuekecheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discussjiaoxuekecheng);
        //全部更新
        discussjiaoxuekechengService.updateById(discussjiaoxuekecheng);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除教学课程评论表")
    public R delete(@RequestBody Long[] ids) {
        discussjiaoxuekechengService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 前台智能排序
     */
    @IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params, DiscussjiaoxuekechengEntity discussjiaoxuekecheng, HttpServletRequest request, String pre) {
        EntityWrapper<DiscussjiaoxuekechengEntity> ew = new EntityWrapper<DiscussjiaoxuekechengEntity>();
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

        PageUtils page = discussjiaoxuekechengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjiaoxuekecheng), params), params));
        return R.ok().put("data", page);
    }


}
