import {t, api, message, bs} from "@/service/index.js"


export default {
    url: {
        find: "/operationLog/find",
    },
    find(data) {
        return api.post(this.url.find, data)
    },
}