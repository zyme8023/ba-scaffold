# yarn
yarn是Facebook发布的一款npm包管理工具，个人感觉使用起来非常舒服：
1. 安全 在执行代码之前，Yarn会通过算法校验每个安装包的完整性。
2. 速度快 Yarn缓存了每个下载过的包，所以再次使用时无需重复下载。 同时利用并行下载以最大化资源利用率，因此安装速度更快。
3. 可靠 由于yarn.lock存在的机制，项目中的依赖的版本会被锁定，不用担心协同开发过程中出现版本不一致的问题。而npm永远都会给你下载最新的依赖版本，非常的狗血。

### npm和yarn区别
* 速度：yarn 是并行安装，npm 是按照队列执行每个 package，必须要等到当前 package 安装完成之后，才能继续后面的安装
* 离线模式：如果之前已经安装过一个软件包，用yarn再次安装时之间从缓存中获取，就不用像npm那样再从网络下载了。
* 安装版本统一：为了防止拉取到不同的版本，yarn 有一个锁定文件 记录了被确切安装上的模块的版本号。每次只要新增了一个模块，yarn 就会创建（或更新）yarn.lock 这个文件,每一次拉取同一个项目依赖时，使用的都是一样的模块版本;npm 其实也有办法实现处处使用相同版本的 packages，但需要开发者执行 npm shrinkwrap 命令,通过 shrinkwrap 命令生成 npm-shrinkwrap.json 文件，只有当这个文件存在的时候，packages 版本信息才会被记录和更新。
* 输出简洁：npm 的输出信息比较冗长。在执行 npm install 的时候，命令行里会不断地打印出所有被安装上的依赖。相比之下，yarn 简洁太多：默认情况下，结合了 emoji直观且直接地打印出必要的信息，也提供了一些命令供开发者查询额外的安装信息。
* 更好的语义化：yarn改变了一些npm命令的名称，比如 yarn add/remove，感觉上比 npm 原本的 install/uninstall 要更清晰。

### 安装yarn
```
npm install -g yarn

# yarn 换镜像源 npm 和 yarn 可以用一个地址 npm config set registry https://registry.npmmirror.com
yarn config set registry https://registry.npmmirror.com
```

### yarn 缓存位置重新制定
yarn 缓存目录默认是在 C 盘，这是一个不能忍受的事情，所以才需要重新指定
```
1. yarn cache dir // 查看缓存目录
2. yarn cache clean // 清楚缓存
3. yarn config set cache-folder <path> // 设置目录
```

### yarn命令
```
# 生成package.json文件
yarn init 
# 安装yarn.lock的所有依赖
yarn install 
# 重新安装依赖
yarn install --force 
# 删除依赖
yarn remove moduleName 
# 安装某个依赖
yarn add moduleName 
# 安装到开发环境
yarn add moduleName --dev/-D
# 执行package.json命名的脚本命令 
yarn run scriptName
#  查看全部配置项 
yarn config list

```

### PowerShell不能使用yarn处理办法
```
1. 以管理员运行 powershell
2. 输入 set-ExecutionPolicy RemoteSigned
3. 选择 A
4. get-ExecutionPolicy 查看是否获得 RemoteSigned
5. 重新打开powershell 输入 yarn -version 测试
```

### yarn创建项目不同方式
```
// 两种方式：这种方式创建vue3项目有 vite.config.js
yarn create vite vue3-framework --template vue
// 这种方式没有 vite.config.js 需要自己添加
yarn create vite-app vue3-framework
```
