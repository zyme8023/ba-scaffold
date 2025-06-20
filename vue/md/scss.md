# scss

### 嵌套
```
scss
#main p {
  color: #00ff00;
  width: 97%;

  .redbox {
    background-color: #ff0000;
    color: #000000;
  }
}
```

### 父选择器
```
<div class="home">
    <div class="home-title"></div>
     <div class="home-content"></div>
     <div class="home-footer"></div>
</div>

scss
.home{
    &-title{
        background:red;
    }
     &-content{
        background:black;
    }
      &-footer{
        background:green;
    }
}

css
.home-title{
     background:red;
}
.home-content{
     background:red;
}
.home-footer{
     background:red;
}
```

### 继承
```
.container {
   color:purple;
   border:2px dashed purple;
}
.myText {
   @extend .container; //这里将继承.container类的所有样式
   font-size: 22px;
}
```

### 变量
```
//声明默认变量 $color，默认变量得值可以被相同变量得值覆盖，全局建议使用默认变量
$color:red !default; 
// 声明变量 $color
$color:red;

$height:200px; //全局变量声明不在大花括号内
$bgcolor:blue;
body {
   .father01 {  //嵌套
      width:$width;
      height:$height;
      //局部变量是声明在元素内的
      $border:1px solid red; 
      border: $border;
      //全局变量和局部变量名一致时，调用局部变量进行覆盖
      $bgcolor:purple; 
      background-color: $bgcolor;
   }
}

body {
   .father01 {
      width:200px;
      height:200px;
      //使用global关键词将$border变为了全局变量
      $border:1px solid red !global; 
      border:$border;
   }
   .father02 {
      width: 300px;
      height:300px;
      //使用全局变量
      border:$border; 
   }
}

$left:left;
.father02 {
   width: 300px;
   height:300px;
   //使用全局变量
   border:$border; 
   //使用字符串插值之前必须先声明
   border-#{$left}: 2px solid purple; 
}
```

### 函数
```
//SCSS允许自定义函数
@function double($sn){ 
   @return $sn*2;
}
//使用在SCSS中自定义的函数
.myText {
   border:1px solid red;
   width:double(200px); 
}
```

### 占位符
```
%m5 { 
    background-color: lightblue;
}
.P1 { 
    @extend %m5; 
}
```

### 重复代码消除
```
//使用 @mixin 命令定义可重复使用的代码块
@mixin normalStyle {
   width:300px;
   height:100px;
   color:black;
   background-color:lightblue;
}
.container {
    //使用@include 命令引用@mixin定义的代码块
    @include normalStyle;
    font-size: 14px
}
```

### 内置函数
```
.myText {
   color:black;
   &:hover{
      //以下的 lighten()、darken() 等是SCSS内置的颜色函数
      // #d6d65c颜色变浅
      color:lighten(#cc3, 10%);
      // #a3a329颜色加深 
      color:darken(#cc3, 10%);
      // #d6d65c 
      color:grayscale(#cc3); 
      // #a3a329
      color:complement(#cc3); 
   }
}

$social-colors: (
    dribble: #ea4c89,
    facebook: #3b5998,
    github: #171515,
    google: #db4437,
    twitter: #55acee
);
//假设要获取 facebook 键值对应的值 #3b5998，我们就可以使用 map-get() 函数来实现：
.btn-dribble{
  color: map-get($social-colors,facebook);
}
```

### 导入css
```
@import "foo.scss"
```

### 条件运算
```
// @if 运算
$num:1;
h3{
    @if $num == 1 { color: #ee78da; }
    @if $num == 2 { color: #65e3e7; }
}

$num:1;
h3{
    @if $num == 2 { color: #ee78da; }
    @else { color: #65e3e7; }
}

$num: 3;
h3{
    @if $num == 1 { 
        font-size: 12px;
        color: red;
    }
    @else if $num == 2{
        font-size: 14px;
        color: green;
    }
    @else if $num == 3{
        font-size: 16px;
        color: yellow;
    }
    @else {
        font-size: 18px;
        color: pink;
    }
}
```
```
// scss
// @while 运算
$types: 4;
$type-width: 20px;
@while $types > 0 {
    .while-#{$types} {
        width: $type-width + $types;
    }
    $types: $types - 1;
}

// css
.while-4 {
  width: 24px;
}
.while-3 {
  width: 23px;
}
.while-2 {
  width: 22px;
}
.while-1 {
  width: 21px;
}
```
```
// scss
@for $i from 1 through 3 {
  .foo-#{$i} { width: 10px * $i; }
}

// CSS输出
.foo-1 { width: 10px; }
.foo-2 { width: 20px; }
.foo-3 { width: 30px; }
```
```
$list-bg:red,orange,blue,skyblue;
ul{
    >li{
      height: 30px;
      @each $c in $list-bg{
             $i:index($list-bg,$c);
             //+1是除了第一个以外的li
             &:nth-child(#{$i+1}){
                background: nth($list-bg,$i);
             }
        }
    }
}
```
