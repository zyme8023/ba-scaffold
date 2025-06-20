import {t, api, message, bs} from "@/service/index.js"


export default {
    url: {
        toLocal: "/file/toLocal",
        uploadStrategy: "/file/uploadStrategy",

        uploadLocalBatch: "/file/uploadLocalBatch",
        uploadStrategyBatch: "/file/uploadStrategyBatch"
    },
    // data = {file: , ...}
    toLocal(data) {
        return api.upload(this.url.toLocal, data)
    },
    // data = {file: , ...}
    uploadStrategy(data) {
        return api.upload(this.url.uploadStrategy, data)
    },

    // data = {files: , ...}
    uploadLocalBatch(data) {
        return api.upload(this.url.uploadLocalBatch, data)
    },
    // data = {files: , ...}
    uploadStrategyBatch(data) {
        return api.upload(this.url.uploadStrategyBatch, data)
    },
}