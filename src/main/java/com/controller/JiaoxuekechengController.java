package com.controller;

import com.annotation.IgnoreAuth;
import com.annotation.SysLog;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.JiaoxuekechengEntity;
import com.entity.view.JiaoxuekechengView;
import com.service.JiaoxuekechengService;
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
 * 教学课程
 * 后端接口
 *
 * @author
 * @email
 * @date 2025-03-31 16:30:40
 */
@RestController
@RequestMapping("/jiaoxuekecheng")
public class JiaoxuekechengController {
    @Autowired
    private JiaoxuekechengService jiaoxuekechengService;

    @Autowired
    private StoreupService storeupService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, JiaoxuekechengEntity jiaoxuekecheng,
                  HttpServletRequest request) {
        String tableName = request.getSession().getAttribute("tableName").toString();
        if (tableName.equals("jiaoshi")) {
            jiaoxuekecheng.setJiaoshizhanghao((String) request.getSession().getAttribute("username"));
        }
        //设置查询条件
        EntityWrapper<JiaoxuekechengEntity> ew = new EntityWrapper<JiaoxuekechengEntity>();


        //查询结果
        PageUtils page = jiaoxuekechengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaoxuekecheng), params), params));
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
    public R list(@RequestParam Map<String, Object> params, JiaoxuekechengEntity jiaoxuekecheng,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<JiaoxuekechengEntity> ew = new EntityWrapper<JiaoxuekechengEntity>();

        //查询结果
        PageUtils page = jiaoxuekechengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaoxuekecheng), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(JiaoxuekechengEntity jiaoxuekecheng) {
        EntityWrapper<JiaoxuekechengEntity> ew = new EntityWrapper<JiaoxuekechengEntity>();
        ew.allEq(MPUtil.allEQMapPre(jiaoxuekecheng, "jiaoxuekecheng"));
        return R.ok().put("data", jiaoxuekechengService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiaoxuekechengEntity jiaoxuekecheng) {
        EntityWrapper<JiaoxuekechengEntity> ew = new EntityWrapper<JiaoxuekechengEntity>();
        ew.allEq(MPUtil.allEQMapPre(jiaoxuekecheng, "jiaoxuekecheng"));
        JiaoxuekechengView jiaoxuekechengView = jiaoxuekechengService.selectView(ew);
        return R.ok("查询教学课程成功").put("data", jiaoxuekechengView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        JiaoxuekechengEntity jiaoxuekecheng = jiaoxuekechengService.selectById(id);
        if (null == jiaoxuekecheng.getClicknum()) {
            jiaoxuekecheng.setClicknum(0);
        }
        jiaoxuekecheng.setClicknum(jiaoxuekecheng.getClicknum() + 1);
        jiaoxuekecheng.setClicktime(new Date());
        jiaoxuekechengService.updateById(jiaoxuekecheng);
        jiaoxuekecheng = jiaoxuekechengService.selectView(new EntityWrapper<JiaoxuekechengEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiaoxuekecheng, deSens);
        return R.ok().put("data", jiaoxuekecheng);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        JiaoxuekechengEntity jiaoxuekecheng = jiaoxuekechengService.selectById(id);
        if (null == jiaoxuekecheng.getClicknum()) {
            jiaoxuekecheng.setClicknum(0);
        }
        jiaoxuekecheng.setClicknum(jiaoxuekecheng.getClicknum() + 1);
        jiaoxuekecheng.setClicktime(new Date());
        jiaoxuekechengService.updateById(jiaoxuekecheng);
        jiaoxuekecheng = jiaoxuekechengService.selectView(new EntityWrapper<JiaoxuekechengEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiaoxuekecheng, deSens);
        return R.ok().put("data", jiaoxuekecheng);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增教学课程")
    public R save(@RequestBody JiaoxuekechengEntity jiaoxuekecheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(jiaoxuekecheng);
        jiaoxuekechengService.insert(jiaoxuekecheng);
        return R.ok().put("data", jiaoxuekecheng.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增教学课程")
    @RequestMapping("/add")
    public R add(@RequestBody JiaoxuekechengEntity jiaoxuekecheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(jiaoxuekecheng);
        jiaoxuekechengService.insert(jiaoxuekecheng);
        return R.ok().put("data", jiaoxuekecheng.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改教学课程")
    public R update(@RequestBody JiaoxuekechengEntity jiaoxuekecheng, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(jiaoxuekecheng);
        //全部更新
        jiaoxuekechengService.updateById(jiaoxuekecheng);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除教学课程")
    public R delete(@RequestBody Long[] ids) {
        jiaoxuekechengService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 前台智能排序
     */
    @IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params, JiaoxuekechengEntity jiaoxuekecheng, HttpServletRequest request, String pre) {
        EntityWrapper<JiaoxuekechengEntity> ew = new EntityWrapper<JiaoxuekechengEntity>();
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

        PageUtils page = jiaoxuekechengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaoxuekecheng), params), params));
        return R.ok().put("data", page);
    }


}
