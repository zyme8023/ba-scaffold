import {t, api, message, bs} from "@/service/index.js"


export default {
    url: {
        find: "/role/find",
        edit: "/role/edit",
        del: "/role/del"
    },
    find(data) {
        return api.post(this.url.find,data);
    },
    edit(data){
        return api.post(this.url.edit,data);
    },
    del(data){
        return api.post(this.url.del,data);
    }
}