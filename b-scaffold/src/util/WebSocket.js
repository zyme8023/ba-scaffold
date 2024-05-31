import bus from "@/util/Bus.js"
import {log} from "@/util/Log.js"

const debug = true
let connection = null
let heartbeatTimer = null
const reconnect = true
let address = null
let token = null

function init(key,fun){
    token = key
    let protocol = 'ws://';
    if (window.location.protocol === 'https:') {
        protocol = 'wss://';
    }
    if (!window.WebSocket) {
        //否则报错
        consol("不支持 socket 连接")
        return;
    }
    try {
        let host = window.location.hostname+':8080';
        address = protocol + host + '/webSocket?token=' + token;
        connection = new WebSocket(address);
    }catch (e){
        console.error(e)
    }
    // 打开连接
    connection.onopen = () => {
        consol("连接建立成功")
        // 自己维护心跳
        heartbeat()
        if(fun){
            fun()
        }
    };

    // 接收消息
    connection.onmessage = (message) => {
        consol("收到消息",message)
        let json = JSON.parse(message.data);
        if(json.type === 'ping'){
            heartbeat();
            return
        }
        bus.emit(json.type,json);
    };

    // 连接错误,会调用关闭连接
    connection.onerror = (evt) => {
        consol("连接建立出错",evt)
        clearInterval(heartbeatTimer)
    };

    // 关闭连接
    connection.onclose = (evt) => {
        consol("关闭连接",evt)
        clearInterval(heartbeatTimer)
        reConnect();
    };

}

function reConnect(){
    connection = null
    if(reconnect && !connection){
        init(token)
    }
}

function heartbeat(){
    let msg = {
        type: "ping",
    }
    heartbeatTimer = setInterval(() =>{
        connection.send(JSON.stringify(msg));
    },10000)
}

function send(msg){
    connection.send(JSON.stringify(msg));
}

function close(){
    clearInterval(heartbeatTimer)
    connection.close()
}

function consol(...args){
    if(debug){
        log.info(...args)
    }
}

export default{
    connection,init,send,close
}