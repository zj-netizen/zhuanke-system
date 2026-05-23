const menu = {
    list() {
        return [{
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "私聊"],
                    "appFrontIcon": "cuIcon-camera",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "用户",
                    "menuJump": "列表",
                    "tableName": "yonghu"
                }], "menu": "用户管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "私聊"],
                    "appFrontIcon": "cuIcon-goodsnew",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "教师",
                    "menuJump": "列表",
                    "tableName": "jiaoshi"
                }], "menu": "教师管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-camera",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "作品展示",
                    "menuJump": "列表",
                    "tableName": "zuopinzhanshi"
                }], "menu": "作品展示管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-clothes",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "资源类型",
                    "menuJump": "列表",
                    "tableName": "ziyuanleixing"
                }], "menu": "资源类型管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "教学资源",
                    "menuJump": "列表",
                    "tableName": "jiaoxueziyuan"
                }], "menu": "教学资源管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-send",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "活动类型",
                    "menuJump": "列表",
                    "tableName": "huodongleixing"
                }], "menu": "活动类型管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "报名"],
                    "appFrontIcon": "cuIcon-skin",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "活动信息",
                    "menuJump": "列表",
                    "tableName": "huodongxinxi"
                }], "menu": "活动信息管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-qrcode",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "报名活动",
                    "menuJump": "列表",
                    "tableName": "baominghuodong"
                }], "menu": "报名活动管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "课程分类",
                    "menuJump": "列表",
                    "tableName": "kechengfenlei"
                }], "menu": "课程分类管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "私聊", "选课"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "教学课程",
                    "menuJump": "列表",
                    "tableName": "jiaoxuekecheng"
                }], "menu": "教学课程管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "进度", "作业"],
                    "appFrontIcon": "cuIcon-paint",
                    "buttons": ["删除", "查看", "修改"],
                    "menu": "选课信息",
                    "menuJump": "列表",
                    "tableName": "xuankexinxi"
                }], "menu": "选课信息管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-goods",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "学习进度",
                    "menuJump": "列表",
                    "tableName": "xuexijindu"
                }], "menu": "学习进度管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "提交"],
                    "appFrontIcon": "cuIcon-pay",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "课程作业",
                    "menuJump": "列表",
                    "tableName": "kechengzuoye"
                }], "menu": "课程作业管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "成绩"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["删除", "修改", "查看"],
                    "menu": "提交作业",
                    "menuJump": "列表",
                    "tableName": "tijiaozuoye"
                }], "menu": "提交作业管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-goods",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "作业成绩",
                    "menuJump": "列表",
                    "tableName": "zuoyechengji"
                }], "menu": "作业成绩管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "商品分类",
                    "menuJump": "列表",
                    "tableName": "shangpinfenlei"
                }], "menu": "商品分类管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-paint",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "篆刻工具商城",
                    "menuJump": "列表",
                    "tableName": "zhuankegongjushangcheng"
                }], "menu": "篆刻工具商城管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-group",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "交流互动",
                    "tableName": "forum"
                }], "menu": "交流互动"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-vip",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "充值记录",
                    "tableName": "chargerecord"
                }], "menu": "充值记录管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-wenzi",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "论坛分类",
                    "tableName": "forumtype"
                }], "menu": "论坛分类管理"
            }, {
                "child": [{
                    "allButtons": ["查看", "修改"],
                    "appFrontIcon": "cuIcon-pay",
                    "buttons": ["查看", "修改"],
                    "menu": "关于我们",
                    "tableName": "aboutus"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-goods",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "轮播图管理",
                    "tableName": "config"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-service",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "AI智能咨询",
                    "tableName": "chat"
                }, {
                    "allButtons": ["查看", "删除"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "删除"],
                    "menu": "系统日志",
                    "tableName": "syslog"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "知识科普分类",
                    "tableName": "newstype"
                }, {
                    "allButtons": ["查看", "修改"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "修改"],
                    "menu": "系统简介",
                    "tableName": "systemintro"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "知识科普",
                    "tableName": "news"
                }], "menu": "系统管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额", "物流", "退货审核"],
                    "appFrontIcon": "cuIcon-attentionfavor",
                    "buttons": ["查看", "修改", "删除", "日销量", "月销量", "品销量", "日销额", "月销额", "品销额", "退货审核"],
                    "menu": "已完成订单",
                    "tableName": "orders/已完成"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额", "发货", "物流", "核销"],
                    "appFrontIcon": "cuIcon-form",
                    "buttons": ["删除", "修改", "查看", "发货"],
                    "menu": "已支付订单",
                    "tableName": "orders/已支付"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额", "确认收货", "物流"],
                    "appFrontIcon": "cuIcon-addressbook",
                    "buttons": ["删除", "修改", "查看"],
                    "menu": "已发货订单",
                    "tableName": "orders/已发货"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额"],
                    "appFrontIcon": "cuIcon-medal",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "未支付订单",
                    "tableName": "orders/未支付"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额", "物流"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "已退款订单",
                    "tableName": "orders/已退款"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额"],
                    "appFrontIcon": "cuIcon-similar",
                    "buttons": ["删除", "修改", "查看"],
                    "menu": "已取消订单",
                    "tableName": "orders/已取消"
                }], "menu": "订单管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "查看评论"],
                    "menu": "作品展示列表",
                    "menuJump": "列表",
                    "tableName": "zuopinzhanshi"
                }], "menu": "作品展示模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-paint",
                    "buttons": ["查看", "查看评论"],
                    "menu": "教学资源列表",
                    "menuJump": "列表",
                    "tableName": "jiaoxueziyuan"
                }], "menu": "教学资源模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "报名"],
                    "appFrontIcon": "cuIcon-link",
                    "buttons": ["查看", "查看评论", "报名"],
                    "menu": "活动信息列表",
                    "menuJump": "列表",
                    "tableName": "huodongxinxi"
                }], "menu": "活动信息模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "私聊", "选课"],
                    "appFrontIcon": "cuIcon-phone",
                    "buttons": ["查看", "查看评论", "私聊", "选课"],
                    "menu": "教学课程列表",
                    "menuJump": "列表",
                    "tableName": "jiaoxuekecheng"
                }], "menu": "教学课程模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": ["查看", "查看评论"],
                    "menu": "篆刻工具商城列表",
                    "menuJump": "列表",
                    "tableName": "zhuankegongjushangcheng"
                }], "menu": "篆刻工具商城模块"
            }],
            "hasBackLogin": "是",
            "hasBackRegister": "否",
            "hasFrontLogin": "否",
            "hasFrontRegister": "否",
            "roleName": "管理员",
            "tableName": "users"
        }, {
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-qrcode",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "报名活动",
                    "menuJump": "列表",
                    "tableName": "baominghuodong"
                }], "menu": "报名活动管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "进度", "作业"],
                    "appFrontIcon": "cuIcon-paint",
                    "buttons": ["查看", "修改", "删除", "进度"],
                    "menu": "选课信息",
                    "menuJump": "列表",
                    "tableName": "xuankexinxi"
                }], "menu": "选课信息管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-goods",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "学习进度",
                    "menuJump": "列表",
                    "tableName": "xuexijindu"
                }], "menu": "学习进度管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "提交"],
                    "appFrontIcon": "cuIcon-pay",
                    "buttons": ["查看", "提交"],
                    "menu": "课程作业",
                    "menuJump": "列表",
                    "tableName": "kechengzuoye"
                }], "menu": "课程作业管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "成绩"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "提交作业",
                    "menuJump": "列表",
                    "tableName": "tijiaozuoye"
                }], "menu": "提交作业管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-goods",
                    "buttons": ["查看"],
                    "menu": "作业成绩",
                    "menuJump": "列表",
                    "tableName": "zuoyechengji"
                }], "menu": "作业成绩管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额"],
                    "appFrontIcon": "cuIcon-similar",
                    "buttons": ["删除", "查看"],
                    "menu": "已取消订单",
                    "tableName": "orders/已取消"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额", "物流", "退货审核"],
                    "appFrontIcon": "cuIcon-attentionfavor",
                    "buttons": ["查看", "删除"],
                    "menu": "已完成订单",
                    "tableName": "orders/已完成"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额", "发货", "物流", "核销"],
                    "appFrontIcon": "cuIcon-form",
                    "buttons": ["删除", "查看"],
                    "menu": "已支付订单",
                    "tableName": "orders/已支付"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额", "确认收货", "物流"],
                    "appFrontIcon": "cuIcon-addressbook",
                    "buttons": ["删除", "查看", "确认收货"],
                    "menu": "已发货订单",
                    "tableName": "orders/已发货"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额"],
                    "appFrontIcon": "cuIcon-medal",
                    "buttons": ["查看", "删除"],
                    "menu": "未支付订单",
                    "tableName": "orders/未支付"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "季销量", "年销量", "品销量", "类销量", "日销额", "月销额", "季销额", "年销额", "品销额", "类销额", "物流"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看", "删除"],
                    "menu": "已退款订单",
                    "tableName": "orders/已退款"
                }], "menu": "订单管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "查看评论"],
                    "menu": "作品展示列表",
                    "menuJump": "列表",
                    "tableName": "zuopinzhanshi"
                }], "menu": "作品展示模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-paint",
                    "buttons": ["查看", "查看评论"],
                    "menu": "教学资源列表",
                    "menuJump": "列表",
                    "tableName": "jiaoxueziyuan"
                }], "menu": "教学资源模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "报名"],
                    "appFrontIcon": "cuIcon-link",
                    "buttons": ["查看", "查看评论", "报名"],
                    "menu": "活动信息列表",
                    "menuJump": "列表",
                    "tableName": "huodongxinxi"
                }], "menu": "活动信息模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "私聊", "选课"],
                    "appFrontIcon": "cuIcon-phone",
                    "buttons": ["查看", "查看评论", "私聊", "选课"],
                    "menu": "教学课程列表",
                    "menuJump": "列表",
                    "tableName": "jiaoxuekecheng"
                }], "menu": "教学课程模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": ["查看", "查看评论"],
                    "menu": "篆刻工具商城列表",
                    "menuJump": "列表",
                    "tableName": "zhuankegongjushangcheng"
                }], "menu": "篆刻工具商城模块"
            }],
            "hasBackLogin": "否",
            "hasBackRegister": "否",
            "hasFrontLogin": "是",
            "hasFrontRegister": "是",
            "roleName": "用户",
            "tableName": "yonghu"
        }, {
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["查看", "新增", "修改", "删除", "查看评论"],
                    "menu": "教学资源",
                    "menuJump": "列表",
                    "tableName": "jiaoxueziyuan"
                }], "menu": "教学资源管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "私聊", "选课"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看", "新增", "修改", "删除", "查看评论"],
                    "menu": "教学课程",
                    "menuJump": "列表",
                    "tableName": "jiaoxuekecheng"
                }], "menu": "教学课程管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "进度", "作业"],
                    "appFrontIcon": "cuIcon-paint",
                    "buttons": ["查看", "作业"],
                    "menu": "选课信息",
                    "menuJump": "列表",
                    "tableName": "xuankexinxi"
                }], "menu": "选课信息管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-goods",
                    "buttons": ["查看"],
                    "menu": "学习进度",
                    "menuJump": "列表",
                    "tableName": "xuexijindu"
                }], "menu": "学习进度管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "提交"],
                    "appFrontIcon": "cuIcon-pay",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "课程作业",
                    "menuJump": "列表",
                    "tableName": "kechengzuoye"
                }], "menu": "课程作业管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "成绩"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["查看", "成绩"],
                    "menu": "提交作业",
                    "menuJump": "列表",
                    "tableName": "tijiaozuoye"
                }], "menu": "提交作业管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-goods",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "作业成绩",
                    "menuJump": "列表",
                    "tableName": "zuoyechengji"
                }], "menu": "作业成绩管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "查看评论"],
                    "menu": "作品展示列表",
                    "menuJump": "列表",
                    "tableName": "zuopinzhanshi"
                }], "menu": "作品展示模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-paint",
                    "buttons": ["查看", "查看评论"],
                    "menu": "教学资源列表",
                    "menuJump": "列表",
                    "tableName": "jiaoxueziyuan"
                }], "menu": "教学资源模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "报名"],
                    "appFrontIcon": "cuIcon-link",
                    "buttons": ["查看", "查看评论", "报名"],
                    "menu": "活动信息列表",
                    "menuJump": "列表",
                    "tableName": "huodongxinxi"
                }], "menu": "活动信息模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "私聊", "选课"],
                    "appFrontIcon": "cuIcon-phone",
                    "buttons": ["查看", "查看评论", "私聊", "选课"],
                    "menu": "教学课程列表",
                    "menuJump": "列表",
                    "tableName": "jiaoxuekecheng"
                }], "menu": "教学课程模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-flashlightopen",
                    "buttons": ["查看", "查看评论"],
                    "menu": "篆刻工具商城列表",
                    "menuJump": "列表",
                    "tableName": "zhuankegongjushangcheng"
                }], "menu": "篆刻工具商城模块"
            }],
            "hasBackLogin": "是",
            "hasBackRegister": "是",
            "hasFrontLogin": "否",
            "hasFrontRegister": "否",
            "roleName": "教师",
            "tableName": "jiaoshi"
        }]
    }
}
export default menu;
