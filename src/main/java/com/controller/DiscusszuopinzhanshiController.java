package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.DiscusszuopinzhanshiEntity;
import com.entity.view.DiscusszuopinzhanshiView;
import com.service.DiscusszuopinzhanshiService;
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
 * 作品展示评论表
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:44
 */
@RestController
@RequestMapping("/discusszuopinzhanshi")
public class DiscusszuopinzhanshiController {
    @Autowired
    private DiscusszuopinzhanshiService discusszuopinzhanshiService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, DiscusszuopinzhanshiEntity discusszuopinzhanshi,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<DiscusszuopinzhanshiEntity> ew = new EntityWrapper<DiscusszuopinzhanshiEntity>();


        //查询结果
        PageUtils page = discusszuopinzhanshiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusszuopinzhanshi), params), params));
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
    public R list(@RequestParam Map<String, Object> params, DiscusszuopinzhanshiEntity discusszuopinzhanshi,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<DiscusszuopinzhanshiEntity> ew = new EntityWrapper<DiscusszuopinzhanshiEntity>();

        //查询结果
        PageUtils page = discusszuopinzhanshiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusszuopinzhanshi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(DiscusszuopinzhanshiEntity discusszuopinzhanshi) {
        EntityWrapper<DiscusszuopinzhanshiEntity> ew = new EntityWrapper<DiscusszuopinzhanshiEntity>();
        ew.allEq(MPUtil.allEQMapPre(discusszuopinzhanshi, "discusszuopinzhanshi"));
        return R.ok().put("data", discusszuopinzhanshiService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscusszuopinzhanshiEntity discusszuopinzhanshi) {
        EntityWrapper<DiscusszuopinzhanshiEntity> ew = new EntityWrapper<DiscusszuopinzhanshiEntity>();
        ew.allEq(MPUtil.allEQMapPre(discusszuopinzhanshi, "discusszuopinzhanshi"));
        DiscusszuopinzhanshiView discusszuopinzhanshiView = discusszuopinzhanshiService.selectView(ew);
        return R.ok("查询作品展示评论表成功").put("data", discusszuopinzhanshiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        DiscusszuopinzhanshiEntity discusszuopinzhanshi = discusszuopinzhanshiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discusszuopinzhanshi, deSens);
        return R.ok().put("data", discusszuopinzhanshi);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        DiscusszuopinzhanshiEntity discusszuopinzhanshi = discusszuopinzhanshiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discusszuopinzhanshi, deSens);
        return R.ok().put("data", discusszuopinzhanshi);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增作品展示评论表")
    public R save(@RequestBody DiscusszuopinzhanshiEntity discusszuopinzhanshi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discusszuopinzhanshi);
        discusszuopinzhanshiService.insert(discusszuopinzhanshi);
        return R.ok().put("data", discusszuopinzhanshi.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增作品展示评论表")
    @RequestMapping("/add")
    public R add(@RequestBody DiscusszuopinzhanshiEntity discusszuopinzhanshi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discusszuopinzhanshi);
        discusszuopinzhanshiService.insert(discusszuopinzhanshi);
        return R.ok().put("data", discusszuopinzhanshi.getId());
    }


    /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username) {
        DiscusszuopinzhanshiEntity discusszuopinzhanshi = discusszuopinzhanshiService.selectOne(new EntityWrapper<DiscusszuopinzhanshiEntity>().eq("", username));
        return R.ok().put("data", discusszuopinzhanshi);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscusszuopinzhanshiEntity discusszuopinzhanshi, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(discusszuopinzhanshi);
        //全部更新
        discusszuopinzhanshiService.updateById(discusszuopinzhanshi);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除作品展示评论表")
    public R delete(@RequestBody Long[] ids) {
        discusszuopinzhanshiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 前台智能排序
     */
    @IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params, DiscusszuopinzhanshiEntity discusszuopinzhanshi, HttpServletRequest request, String pre) {
        EntityWrapper<DiscusszuopinzhanshiEntity> ew = new EntityWrapper<DiscusszuopinzhanshiEntity>();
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

        PageUtils page = discusszuopinzhanshiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusszuopinzhanshi), params), params));
        return R.ok().put("data", page);
    }


}
