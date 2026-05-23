const base = {
    get() {
        return {
            url: "http://localhost:8080/zhuanke/",
            name: "zhuanke",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/zhuanke/front/dist/index.html'
        };
    },
    getProjectName() {
        return {
            projectName: "中国篆刻文化推广系统"
        }
    }
}
export default base
