import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'

Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
import zuoyechengji from '@/views/modules/zuoyechengji/list'
import syslog from '@/views/modules/syslog/list'
import zhuankegongjushangcheng from '@/views/modules/zhuankegongjushangcheng/list'
import baominghuodong from '@/views/modules/baominghuodong/list'
import forumtype from '@/views/modules/forumtype/list'
import discusszuopinzhanshi from '@/views/modules/discusszuopinzhanshi/list'
import systemintro from '@/views/modules/systemintro/list'
import yonghu from '@/views/modules/yonghu/list'
import chargerecord from '@/views/modules/chargerecord/list'
import discussjiaoxuekecheng from '@/views/modules/discussjiaoxuekecheng/list'
import discussjiaoxueziyuan from '@/views/modules/discussjiaoxueziyuan/list'
import discusszhuankegongjushangcheng from '@/views/modules/discusszhuankegongjushangcheng/list'
import xuankexinxi from '@/views/modules/xuankexinxi/list'
import huodongleixing from '@/views/modules/huodongleixing/list'
import news from '@/views/modules/news/list'
import aboutus from '@/views/modules/aboutus/list'
import zuopinzhanshi from '@/views/modules/zuopinzhanshi/list'
import ziyuanleixing from '@/views/modules/ziyuanleixing/list'
import kechengzuoye from '@/views/modules/kechengzuoye/list'
import jiaoxuekecheng from '@/views/modules/jiaoxuekecheng/list'
import jiaoshi from '@/views/modules/jiaoshi/list'
import huodongxinxi from '@/views/modules/huodongxinxi/list'
import jiaoxueziyuan from '@/views/modules/jiaoxueziyuan/list'
import discusshuodongxinxi from '@/views/modules/discusshuodongxinxi/list'
import xuexijindu from '@/views/modules/xuexijindu/list'
import forum from '@/views/modules/forum/list'
import kechengfenlei from '@/views/modules/kechengfenlei/list'
import shangpinfenlei from '@/views/modules/shangpinfenlei/list'
import chat from '@/views/modules/chat/list'
import tijiaozuoye from '@/views/modules/tijiaozuoye/list'
import orders from '@/views/modules/orders/list'
import config from '@/views/modules/config/list'
import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
    path: '/',
    name: '系统首页',
    component: Index,
    children: [{
        // 这里不设置值，是把main作为默认页面
        path: '/',
        name: '系统首页',
        component: Home,
        meta: {icon: '', title: 'center', affix: true}
    }, {
        path: '/updatePassword',
        name: '修改密码',
        component: UpdatePassword,
        meta: {icon: '', title: 'updatePassword'}
    }, {
        path: '/pay',
        name: '支付',
        component: pay,
        meta: {icon: '', title: 'pay'}
    }, {
        path: '/center',
        name: '个人信息',
        component: center,
        meta: {icon: '', title: 'center'}
    }
        , {
            path: '/zuoyechengji',
            name: '作业成绩',
            component: zuoyechengji
        }
        , {
            path: '/syslog',
            name: '系统日志',
            component: syslog
        }
        , {
            path: '/zhuankegongjushangcheng',
            name: '篆刻工具商城',
            component: zhuankegongjushangcheng
        }
        , {
            path: '/baominghuodong',
            name: '报名活动',
            component: baominghuodong
        }
        , {
            path: '/forumtype',
            name: '论坛分类',
            component: forumtype
        }
        , {
            path: '/discusszuopinzhanshi',
            name: '作品展示评论',
            component: discusszuopinzhanshi
        }
        , {
            path: '/systemintro',
            name: '系统简介',
            component: systemintro
        }
        , {
            path: '/yonghu',
            name: '用户',
            component: yonghu
        }
        , {
            path: '/chargerecord',
            name: '充值记录',
            component: chargerecord
        }
        , {
            path: '/discussjiaoxuekecheng',
            name: '教学课程评论',
            component: discussjiaoxuekecheng
        }
        , {
            path: '/discussjiaoxueziyuan',
            name: '教学资源评论',
            component: discussjiaoxueziyuan
        }
        , {
            path: '/discusszhuankegongjushangcheng',
            name: '篆刻工具商城评论',
            component: discusszhuankegongjushangcheng
        }
        , {
            path: '/xuankexinxi',
            name: '选课信息',
            component: xuankexinxi
        }
        , {
            path: '/huodongleixing',
            name: '活动类型',
            component: huodongleixing
        }
        , {
            path: '/news',
            name: '知识科普',
            component: news
        }
        , {
            path: '/aboutus',
            name: '关于我们',
            component: aboutus
        }
        , {
            path: '/zuopinzhanshi',
            name: '作品展示',
            component: zuopinzhanshi
        }
        , {
            path: '/ziyuanleixing',
            name: '资源类型',
            component: ziyuanleixing
        }
        , {
            path: '/kechengzuoye',
            name: '课程作业',
            component: kechengzuoye
        }
        , {
            path: '/jiaoxuekecheng',
            name: '教学课程',
            component: jiaoxuekecheng
        }
        , {
            path: '/jiaoshi',
            name: '教师',
            component: jiaoshi
        }
        , {
            path: '/huodongxinxi',
            name: '活动信息',
            component: huodongxinxi
        }
        , {
            path: '/jiaoxueziyuan',
            name: '教学资源',
            component: jiaoxueziyuan
        }
        , {
            path: '/discusshuodongxinxi',
            name: '活动信息评论',
            component: discusshuodongxinxi
        }
        , {
            path: '/xuexijindu',
            name: '学习进度',
            component: xuexijindu
        }
        , {
            path: '/forum',
            name: '交流互动',
            component: forum
        }
        , {
            path: '/kechengfenlei',
            name: '课程分类',
            component: kechengfenlei
        }
        , {
            path: '/shangpinfenlei',
            name: '商品分类',
            component: shangpinfenlei
        }
        , {
            path: '/chat',
            name: 'AI智能咨询',
            component: chat
        }
        , {
            path: '/tijiaozuoye',
            name: '提交作业',
            component: tijiaozuoye
        }
        , {
            path: '/orders/:status',
            name: '订单管理',
            component: orders
        }
        , {
            path: '/config',
            name: '轮播图管理',
            component: config
        }
        , {
            path: '/newstype',
            name: '知识科普分类',
            component: newstype
        }
    ]
},
    {
        path: '/login',
        name: 'login',
        component: Login,
        meta: {icon: '', title: 'login'}
    },
    {
        path: '/register',
        name: 'register',
        component: register,
        meta: {icon: '', title: 'register'}
    },
    {
        path: '*',
        component: NotFound
    }
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
    mode: 'hash',
    /*hash模式改为history*/
    routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
    return originalPush.call(this, location).catch(err = > err
)
}
export default router;
