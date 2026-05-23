export default {
    baseUrl: 'http://localhost:8080/zhuanke/',
    name: '/zhuanke',
    indexNav: [
        {
            name: '作品展示',
            url: '/index/zuopinzhanshi',
        },
        {
            name: '教学资源',
            url: '/index/jiaoxueziyuan',
        },
        {
            name: '活动信息',
            url: '/index/huodongxinxi',
        },
        {
            name: '教学课程',
            url: '/index/jiaoxuekecheng',
        },
        {
            name: '篆刻工具商城',
            url: '/index/zhuankegongjushangcheng',
        },
        {
            name: '交流互动',
            url: '/index/forum'
        },
        {
            name: '知识科普',
            url: '/index/news'
        },
    ],
    cateList: [
        {
            name: '交流互动',
            refTable: 'forumtype',
            refColumn: 'typename',
        },
        {
            name: '知识科普',
            refTable: 'newstype',
            refColumn: 'typename',
        },
    ]
}
