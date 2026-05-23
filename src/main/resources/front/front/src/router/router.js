import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import Storeup from '../pages/storeup/list'
import AddrList from '../pages/shop-address/list'
import AddrAdd from '../pages/shop-address/addOrUpdate'
import Order from '../pages/shop-order/list'
import OrderConfirm from '../pages/shop-order/confirm'
import Cart from '../pages/shop-cart/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import jiaoshiList from '../pages/jiaoshi/list'
import jiaoshiDetail from '../pages/jiaoshi/detail'
import jiaoshiAdd from '../pages/jiaoshi/add'
import zuopinzhanshiList from '../pages/zuopinzhanshi/list'
import zuopinzhanshiDetail from '../pages/zuopinzhanshi/detail'
import zuopinzhanshiAdd from '../pages/zuopinzhanshi/add'
import ziyuanleixingList from '../pages/ziyuanleixing/list'
import ziyuanleixingDetail from '../pages/ziyuanleixing/detail'
import ziyuanleixingAdd from '../pages/ziyuanleixing/add'
import jiaoxueziyuanList from '../pages/jiaoxueziyuan/list'
import jiaoxueziyuanDetail from '../pages/jiaoxueziyuan/detail'
import jiaoxueziyuanAdd from '../pages/jiaoxueziyuan/add'
import huodongleixingList from '../pages/huodongleixing/list'
import huodongleixingDetail from '../pages/huodongleixing/detail'
import huodongleixingAdd from '../pages/huodongleixing/add'
import huodongxinxiList from '../pages/huodongxinxi/list'
import huodongxinxiDetail from '../pages/huodongxinxi/detail'
import huodongxinxiAdd from '../pages/huodongxinxi/add'
import baominghuodongList from '../pages/baominghuodong/list'
import baominghuodongDetail from '../pages/baominghuodong/detail'
import baominghuodongAdd from '../pages/baominghuodong/add'
import kechengfenleiList from '../pages/kechengfenlei/list'
import kechengfenleiDetail from '../pages/kechengfenlei/detail'
import kechengfenleiAdd from '../pages/kechengfenlei/add'
import jiaoxuekechengList from '../pages/jiaoxuekecheng/list'
import jiaoxuekechengDetail from '../pages/jiaoxuekecheng/detail'
import jiaoxuekechengAdd from '../pages/jiaoxuekecheng/add'
import xuankexinxiList from '../pages/xuankexinxi/list'
import xuankexinxiDetail from '../pages/xuankexinxi/detail'
import xuankexinxiAdd from '../pages/xuankexinxi/add'
import xuexijinduList from '../pages/xuexijindu/list'
import xuexijinduDetail from '../pages/xuexijindu/detail'
import xuexijinduAdd from '../pages/xuexijindu/add'
import kechengzuoyeList from '../pages/kechengzuoye/list'
import kechengzuoyeDetail from '../pages/kechengzuoye/detail'
import kechengzuoyeAdd from '../pages/kechengzuoye/add'
import tijiaozuoyeList from '../pages/tijiaozuoye/list'
import tijiaozuoyeDetail from '../pages/tijiaozuoye/detail'
import tijiaozuoyeAdd from '../pages/tijiaozuoye/add'
import zuoyechengjiList from '../pages/zuoyechengji/list'
import zuoyechengjiDetail from '../pages/zuoyechengji/detail'
import zuoyechengjiAdd from '../pages/zuoyechengji/add'
import shangpinfenleiList from '../pages/shangpinfenlei/list'
import shangpinfenleiDetail from '../pages/shangpinfenlei/detail'
import shangpinfenleiAdd from '../pages/shangpinfenlei/add'
import zhuankegongjushangchengList from '../pages/zhuankegongjushangcheng/list'
import zhuankegongjushangchengDetail from '../pages/zhuankegongjushangcheng/detail'
import zhuankegongjushangchengAdd from '../pages/zhuankegongjushangcheng/add'
import chatmessageList from '../pages/chatmessage/list'
import chatmessageDetail from '../pages/chatmessage/detail'
import chatmessageAdd from '../pages/chatmessage/add'
import friendList from '../pages/friend/list'
import friendDetail from '../pages/friend/detail'
import friendAdd from '../pages/friend/add'
import forumtypeList from '../pages/forumtype/list'
import forumtypeDetail from '../pages/forumtype/detail'
import forumtypeAdd from '../pages/forumtype/add'
import forumreportList from '../pages/forumreport/list'
import forumreportDetail from '../pages/forumreport/detail'
import forumreportAdd from '../pages/forumreport/add'
import syslogList from '../pages/syslog/list'
import syslogDetail from '../pages/syslog/detail'
import syslogAdd from '../pages/syslog/add'
import chargerecordList from '../pages/chargerecord/list'
import chargerecordDetail from '../pages/chargerecord/detail'
import chargerecordAdd from '../pages/chargerecord/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import aboutusList from '../pages/aboutus/list'
import aboutusDetail from '../pages/aboutus/detail'
import aboutusAdd from '../pages/aboutus/add'
import systemintroList from '../pages/systemintro/list'
import systemintroDetail from '../pages/systemintro/detail'
import systemintroAdd from '../pages/systemintro/add'
import discusszuopinzhanshiList from '../pages/discusszuopinzhanshi/list'
import discusszuopinzhanshiDetail from '../pages/discusszuopinzhanshi/detail'
import discusszuopinzhanshiAdd from '../pages/discusszuopinzhanshi/add'
import discussjiaoxueziyuanList from '../pages/discussjiaoxueziyuan/list'
import discussjiaoxueziyuanDetail from '../pages/discussjiaoxueziyuan/detail'
import discussjiaoxueziyuanAdd from '../pages/discussjiaoxueziyuan/add'
import discusshuodongxinxiList from '../pages/discusshuodongxinxi/list'
import discusshuodongxinxiDetail from '../pages/discusshuodongxinxi/detail'
import discusshuodongxinxiAdd from '../pages/discusshuodongxinxi/add'
import discussjiaoxuekechengList from '../pages/discussjiaoxuekecheng/list'
import discussjiaoxuekechengDetail from '../pages/discussjiaoxuekecheng/detail'
import discussjiaoxuekechengAdd from '../pages/discussjiaoxuekecheng/add'
import discusszhuankegongjushangchengList from '../pages/discusszhuankegongjushangcheng/list'
import discusszhuankegongjushangchengDetail from '../pages/discusszhuankegongjushangcheng/detail'
import discusszhuankegongjushangchengAdd from '../pages/discusszhuankegongjushangcheng/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
    return originalPush.call(this, location).catch(err = > err
)
}

//配置路由
export default new VueRouter({
    routes: [
        {
            path: '/',
            redirect: '/index/home'
        },
        {
            path: '/index',
            component: Index,
            children: [
                {
                    path: 'home',
                    component: Home
                },
                {
                    path: 'center',
                    component: Center,
                },
                {
                    path: 'pay',
                    component: payList,
                },
                {
                    path: 'forum',
                    component: Forum
                },
                {
                    path: 'forumAdd',
                    component: ForumAdd
                },
                {
                    path: 'forumDetail',
                    component: ForumDetail
                },
                {
                    path: 'myForumList',
                    component: MyForumList
                },
                {
                    path: 'storeup',
                    component: Storeup
                },
                {
                    path: 'shop-address/list',
                    component: AddrList
                },
                {
                    path: 'shop-address/addOrUpdate',
                    component: AddrAdd
                },
                {
                    path: 'shop-order/order',
                    component: Order
                },
                {
                    path: 'cart',
                    component: Cart
                },
                {
                    path: 'shop-order/orderConfirm',
                    component: OrderConfirm
                },
                {
                    path: 'news',
                    component: News
                },
                {
                    path: 'newsDetail',
                    component: NewsDetail
                },
                {
                    path: 'yonghu',
                    component: yonghuList
                },
                {
                    path: 'yonghuDetail',
                    component: yonghuDetail
                },
                {
                    path: 'yonghuAdd',
                    component: yonghuAdd
                },
                {
                    path: 'jiaoshi',
                    component: jiaoshiList
                },
                {
                    path: 'jiaoshiDetail',
                    component: jiaoshiDetail
                },
                {
                    path: 'jiaoshiAdd',
                    component: jiaoshiAdd
                },
                {
                    path: 'zuopinzhanshi',
                    component: zuopinzhanshiList
                },
                {
                    path: 'zuopinzhanshiDetail',
                    component: zuopinzhanshiDetail
                },
                {
                    path: 'zuopinzhanshiAdd',
                    component: zuopinzhanshiAdd
                },
                {
                    path: 'ziyuanleixing',
                    component: ziyuanleixingList
                },
                {
                    path: 'ziyuanleixingDetail',
                    component: ziyuanleixingDetail
                },
                {
                    path: 'ziyuanleixingAdd',
                    component: ziyuanleixingAdd
                },
                {
                    path: 'jiaoxueziyuan',
                    component: jiaoxueziyuanList
                },
                {
                    path: 'jiaoxueziyuanDetail',
                    component: jiaoxueziyuanDetail
                },
                {
                    path: 'jiaoxueziyuanAdd',
                    component: jiaoxueziyuanAdd
                },
                {
                    path: 'huodongleixing',
                    component: huodongleixingList
                },
                {
                    path: 'huodongleixingDetail',
                    component: huodongleixingDetail
                },
                {
                    path: 'huodongleixingAdd',
                    component: huodongleixingAdd
                },
                {
                    path: 'huodongxinxi',
                    component: huodongxinxiList
                },
                {
                    path: 'huodongxinxiDetail',
                    component: huodongxinxiDetail
                },
                {
                    path: 'huodongxinxiAdd',
                    component: huodongxinxiAdd
                },
                {
                    path: 'baominghuodong',
                    component: baominghuodongList
                },
                {
                    path: 'baominghuodongDetail',
                    component: baominghuodongDetail
                },
                {
                    path: 'baominghuodongAdd',
                    component: baominghuodongAdd
                },
                {
                    path: 'kechengfenlei',
                    component: kechengfenleiList
                },
                {
                    path: 'kechengfenleiDetail',
                    component: kechengfenleiDetail
                },
                {
                    path: 'kechengfenleiAdd',
                    component: kechengfenleiAdd
                },
                {
                    path: 'jiaoxuekecheng',
                    component: jiaoxuekechengList
                },
                {
                    path: 'jiaoxuekechengDetail',
                    component: jiaoxuekechengDetail
                },
                {
                    path: 'jiaoxuekechengAdd',
                    component: jiaoxuekechengAdd
                },
                {
                    path: 'xuankexinxi',
                    component: xuankexinxiList
                },
                {
                    path: 'xuankexinxiDetail',
                    component: xuankexinxiDetail
                },
                {
                    path: 'xuankexinxiAdd',
                    component: xuankexinxiAdd
                },
                {
                    path: 'xuexijindu',
                    component: xuexijinduList
                },
                {
                    path: 'xuexijinduDetail',
                    component: xuexijinduDetail
                },
                {
                    path: 'xuexijinduAdd',
                    component: xuexijinduAdd
                },
                {
                    path: 'kechengzuoye',
                    component: kechengzuoyeList
                },
                {
                    path: 'kechengzuoyeDetail',
                    component: kechengzuoyeDetail
                },
                {
                    path: 'kechengzuoyeAdd',
                    component: kechengzuoyeAdd
                },
                {
                    path: 'tijiaozuoye',
                    component: tijiaozuoyeList
                },
                {
                    path: 'tijiaozuoyeDetail',
                    component: tijiaozuoyeDetail
                },
                {
                    path: 'tijiaozuoyeAdd',
                    component: tijiaozuoyeAdd
                },
                {
                    path: 'zuoyechengji',
                    component: zuoyechengjiList
                },
                {
                    path: 'zuoyechengjiDetail',
                    component: zuoyechengjiDetail
                },
                {
                    path: 'zuoyechengjiAdd',
                    component: zuoyechengjiAdd
                },
                {
                    path: 'shangpinfenlei',
                    component: shangpinfenleiList
                },
                {
                    path: 'shangpinfenleiDetail',
                    component: shangpinfenleiDetail
                },
                {
                    path: 'shangpinfenleiAdd',
                    component: shangpinfenleiAdd
                },
                {
                    path: 'zhuankegongjushangcheng',
                    component: zhuankegongjushangchengList
                },
                {
                    path: 'zhuankegongjushangchengDetail',
                    component: zhuankegongjushangchengDetail
                },
                {
                    path: 'zhuankegongjushangchengAdd',
                    component: zhuankegongjushangchengAdd
                },
                {
                    path: 'chatmessage',
                    component: chatmessageList
                },
                {
                    path: 'chatmessageDetail',
                    component: chatmessageDetail
                },
                {
                    path: 'chatmessageAdd',
                    component: chatmessageAdd
                },
                {
                    path: 'friend',
                    component: friendList
                },
                {
                    path: 'friendDetail',
                    component: friendDetail
                },
                {
                    path: 'friendAdd',
                    component: friendAdd
                },
                {
                    path: 'forumtype',
                    component: forumtypeList
                },
                {
                    path: 'forumtypeDetail',
                    component: forumtypeDetail
                },
                {
                    path: 'forumtypeAdd',
                    component: forumtypeAdd
                },
                {
                    path: 'forumreport',
                    component: forumreportList
                },
                {
                    path: 'forumreportDetail',
                    component: forumreportDetail
                },
                {
                    path: 'forumreportAdd',
                    component: forumreportAdd
                },
                {
                    path: 'syslog',
                    component: syslogList
                },
                {
                    path: 'syslogDetail',
                    component: syslogDetail
                },
                {
                    path: 'syslogAdd',
                    component: syslogAdd
                },
                {
                    path: 'chargerecord',
                    component: chargerecordList
                },
                {
                    path: 'chargerecordDetail',
                    component: chargerecordDetail
                },
                {
                    path: 'chargerecordAdd',
                    component: chargerecordAdd
                },
                {
                    path: 'newstype',
                    component: newstypeList
                },
                {
                    path: 'newstypeDetail',
                    component: newstypeDetail
                },
                {
                    path: 'newstypeAdd',
                    component: newstypeAdd
                },
                {
                    path: 'aboutus',
                    component: aboutusList
                },
                {
                    path: 'aboutusDetail',
                    component: aboutusDetail
                },
                {
                    path: 'aboutusAdd',
                    component: aboutusAdd
                },
                {
                    path: 'systemintro',
                    component: systemintroList
                },
                {
                    path: 'systemintroDetail',
                    component: systemintroDetail
                },
                {
                    path: 'systemintroAdd',
                    component: systemintroAdd
                },
                {
                    path: 'discusszuopinzhanshi',
                    component: discusszuopinzhanshiList
                },
                {
                    path: 'discusszuopinzhanshiDetail',
                    component: discusszuopinzhanshiDetail
                },
                {
                    path: 'discusszuopinzhanshiAdd',
                    component: discusszuopinzhanshiAdd
                },
                {
                    path: 'discussjiaoxueziyuan',
                    component: discussjiaoxueziyuanList
                },
                {
                    path: 'discussjiaoxueziyuanDetail',
                    component: discussjiaoxueziyuanDetail
                },
                {
                    path: 'discussjiaoxueziyuanAdd',
                    component: discussjiaoxueziyuanAdd
                },
                {
                    path: 'discusshuodongxinxi',
                    component: discusshuodongxinxiList
                },
                {
                    path: 'discusshuodongxinxiDetail',
                    component: discusshuodongxinxiDetail
                },
                {
                    path: 'discusshuodongxinxiAdd',
                    component: discusshuodongxinxiAdd
                },
                {
                    path: 'discussjiaoxuekecheng',
                    component: discussjiaoxuekechengList
                },
                {
                    path: 'discussjiaoxuekechengDetail',
                    component: discussjiaoxuekechengDetail
                },
                {
                    path: 'discussjiaoxuekechengAdd',
                    component: discussjiaoxuekechengAdd
                },
                {
                    path: 'discusszhuankegongjushangcheng',
                    component: discusszhuankegongjushangchengList
                },
                {
                    path: 'discusszhuankegongjushangchengDetail',
                    component: discusszhuankegongjushangchengDetail
                },
                {
                    path: 'discusszhuankegongjushangchengAdd',
                    component: discusszhuankegongjushangchengAdd
                },
            ]
        },
        {
            path: '/login',
            component: Login
        },
        {
            path: '/register',
            component: Register
        },
    ]
})
