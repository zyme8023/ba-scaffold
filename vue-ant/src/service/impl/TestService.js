import service from '@/service/axios.js'


const url = {
    del: "/delete",
    edit: "/edit",
    info: "/info",
    other: "/other",
    find: "/find"
}

function del(data) {
    return service.post(url.del, data)
}

function edit(data) {
    return service.post(url.edit, data)
}

function info(data) {
    return service.post(url.info, data)
}

function other(data) {
    return service.post(url.other, data)
}

function find(data) {
    return service.post(url.find, data)
}

export default {
    url, edit, find, other
}