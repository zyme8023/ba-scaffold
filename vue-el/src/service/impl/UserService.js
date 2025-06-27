import {t, api, message, bs} from "@/service/index.js"


export default {
    url: {
        find: "/user/find",
        edit: "/user/edit",
        del: "/user/del",
        updatePassword: "/user/updatePassword",
        info: '/user/info',
        updateInfo: '/user/updateInfo'
    },
    find(data) {
        return api.post(this.url.find,data);
    },
    edit(data){
        return api.post(this.url.edit,data)
    },
    del(data){
        return api.post(this.url.del,data);
    },
    updatePassword(data){
        return api.post(this.url.updatePassword,data)
    },
    info(){
        return api.post(this.url.info,{})
    },
    updateInfo(data){
        return api.post(this.url.updateInfo,data)
    }
}