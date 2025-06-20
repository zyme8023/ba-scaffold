# http-server
如果在一个html文件中调试h5微信登录之类的问题的话，此时需要将html以服务的名义启动起来，此时就需要用到http-server
可以快速测试我们build的文件，启动一个服务来访问他。
```
# 设置阿里镜像
npm config set registry https://registry.npmmirror.com/
# 安装
npm install http-server -g
```
进入需要启动的项目根目录（index.html所在的文件夹），按住shift,右击鼠标选择在此处打开Powershell

输入http-server，这样就算启动了

如果需要修改默认端口，比如修改默认的8080为80
```
http-server -a 127.0.0.1 -p 80
```
