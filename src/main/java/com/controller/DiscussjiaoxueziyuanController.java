package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.DiscussjiaoxueziyuanEntity;
import com.entity.view.DiscussjiaoxueziyuanView;
import com.service.DiscussjiaoxueziyuanService;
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
 * 教学资源评论表
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:44
 */
@RestController
@RequestMapping("/discussjiaoxueziyuan")
public class DiscussjiaoxueziyuanController {
    @Autowired
    private DiscussjiaoxueziyuanService discussjiaoxueziyuanService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, DiscussjiaoxueziyuanEntity discussjiaoxueziyuan,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<DiscussjiaoxueziyuanEntity> ew = new EntityWrapper<DiscussjiaoxueziyuanEntity>();


        //查询结果
        PageUtils page = discussjiaoxueziyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjiaoxueziyuan), params), params));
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
    public R list(@RequestParam Map<String, Object> params, DiscussjiaoxueziyuanEntity discussjiaoxueziyuan,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<DiscussjiaoxueziyuanEntity> ew = new EntityWrapper<DiscussjiaoxueziyuanEntity>();

        //查询结果
        PageUtils page = discussjiaoxueziyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjiaoxueziyuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(DiscussjiaoxueziyuanEntity discussjiaoxueziyuan) {
        EntityWrapper<DiscussjiaoxueziyuanEntity> ew = new EntityWrapper<DiscussjiaoxueziyuanEntity>();
        ew.allEq(MPUtil.allEQMapPre(discussjiaoxueziyuan, "discussjiaoxueziyuan"));
        return R.ok().put("data", discussjiaoxueziyuanService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussjiaoxueziyuanEntity discussjiaoxueziyuan) {
        EntityWrapper<DiscussjiaoxueziyuanEntity> ew = new EntityWrapper<DiscussjiaoxueziyuanEntity>();
        ew.allEq(MPUtil.allEQMapPre(discussjiaoxueziyuan, "discussjiaoxueziyuan"));
        DiscussjiaoxueziyuanView discussjiaoxueziyuanView = discussjiaoxueziyuanService.selectView(ew);
        return R.ok("查询教学资源评论表成功").put("data", discussjiaoxueziyuanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        DiscussjiaoxueziyuanEntity discussjiaoxueziyuan = discussjiaoxueziyuanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussjiaoxueziyuan, deSens);
        return R.ok().put("data", discussjiaoxueziyuan);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        DiscussjiaoxueziyuanEntity discussjiaoxueziyuan = discussjiaoxueziyuanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussjiaoxueziyuan, deSens);
        return R.ok().put("data", discussjiaoxueziyuan);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增教学资源评论表")
    public R save(@RequestBody DiscussjiaoxueziyuanEntity discussjiaoxueziyuan, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discussjiaoxueziyuan);
        discussjiaoxueziyuanService.insert(discussjiaoxueziyuan);
        return R.ok().put("data", discussjiaoxueziyuan.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增教学资源评论表")
    @RequestMapping("/add")
    public R add(@RequestBody DiscussjiaoxueziyuanEntity discussjiaoxueziyuan, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discussjiaoxueziyuan);
        discussjiaoxueziyuanService.insert(discussjiaoxueziyuan);
        return R.ok().put("data", discussjiaoxueziyuan.getId());
    }


    /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username) {
        DiscussjiaoxueziyuanEntity discussjiaoxueziyuan = discussjiaoxueziyuanService.selectOne(new EntityWrapper<DiscussjiaoxueziyuanEntity>().eq("", username));
        return R.ok().put("data", discussjiaoxueziyuan);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussjiaoxueziyuanEntity discussjiaoxueziyuan, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discussjiaoxueziyuan);
        //全部更新
        discussjiaoxueziyuanService.updateById(discussjiaoxueziyuan);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除教学资源评论表")
    public R delete(@RequestBody Long[] ids) {
        discussjiaoxueziyuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 前台智能排序
     */
    @IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params, DiscussjiaoxueziyuanEntity discussjiaoxueziyuan, HttpServletRequest request, String pre) {
        EntityWrapper<DiscussjiaoxueziyuanEntity> ew = new EntityWrapper<DiscussjiaoxueziyuanEntity>();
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

        PageUtils page = discussjiaoxueziyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussjiaoxueziyuan), params), params));
        return R.ok().put("data", page);
    }


}
