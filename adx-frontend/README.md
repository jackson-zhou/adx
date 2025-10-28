# Web前端代码规范

## 一、目的
为了利于项目维护以及规范开发，促进成员之间代码评审的效率，故提出以下开发规范，如有更好的建议，欢迎提出。  
本文档的预期读者包括：Web前端开发人员。

## 二、编程规约
### 2.1 命名规范
#### 2.1.1 项目命名
全部采用小写方式， 以中划线分隔。

**正例**: `mall-management-system`

**反例**: `mall_management-system / mallManagementSystem`

#### 2.1.2 目录命名
全部采用小写方式， 以中划线分隔，有复数结构时，要采用复数命名法， 缩写不用复数

**正例**: `scripts / styles / components / images / utils / layouts / demo-styles / demo-scripts / img / doc`

**反例**: `script / style / demo_scripts / demoStyles / imgs / docs`

【**特殊**】VUE 的项目中的 components 中的组件目录，使用 kebab-case 命名；VUE 的项目中的除 components 组件目录外的所有目录也使用 kebab-case 命名

**正例**: `head-search / page-loading / authorized / notice-icon`

**反例**: `HeadSearch / PageLoading`

#### 2.1.3 JS、CSS、SCSS、HTML、PNG 文件命名

全部采用小写方式， 以中划线分隔

**正例**: `render-dom.js / signup.css / index.html / company-logo.png`

**反例**: `renderDom.js / UserManagement.html`

#### 2.1.4 命名严谨性

代码中的命名严禁使用拼音与英文混合的方式，更不允许直接使用中文的方式。 说明：正确的英文拼写和语法可以让阅读者易于理解，避免歧义。注意，即使纯拼音命名方式也要避免采用

**正例**: `henan / luoyang / rmb 等国际通用的名称，可视同英文。`

**反例**: `DaZhePromotion [打折] / getPingfenByName() [评分] / int 某变量 = 3`

### 2.3 CSS 规范
#### 2.3.1 命名

* 类名使用小写字母，以中划线分隔
* id 采用驼峰式命名
* scss(less) 中的变量、函数、混合、placeholder 采用驼峰式命名

ID 和 class 的名称总是使用可以反应元素目的和用途的名称，或其他通用的名称，代替表象和晦涩难懂的名称

**不推荐**
```css
.fw-800 {
  font-weight: 800;
}

.red {
  color: red;
}
```

**推荐**

```css
.heavy {
  font-weight: 800;
}

.important {
  color: red;
}
```

#### 2.3.2 选择器

* css 选择器中避免使用标签名
  从结构、表现、行为分离的原则来看，应该尽量避免 css 中出现 HTML 标签，并且在 css 选择器中出现标签名会存在潜在的问题。

* 很多前端开发人员写选择器链的时候不使用 直接子选择器（注：直接子选择器和后代选择器的区别）。有时，这可能会导致疼痛的设计问题并且有时候可能会很耗性能。然而，在任何情况下，这是一个非常不好的做法。如果你不写很通用的，需要匹配到 DOM 末端的选择器， 你应该总是考虑直接子选择器。

**不推荐**
```
.content .title {
  font-size: 2rem;
}
```

**推荐**
```
.content > .title {
  font-size: 2rem;
}
```

#### 2.3.3 尽量使用缩写属性


**不推荐**
```
border-top-style: none;
font-family: palatino, georgia, serif;
font-size: 100%;
line-height: 1.6;
padding-bottom: 2em;
padding-left: 1em;
padding-right: 1em;
padding-top: 0;
```

**推荐**
```
border-top: 0;
font: 100%/1.6 palatino, georgia, serif;
padding: 0 1em 2em;
```

#### 2.3.4 每个选择器及属性独占一行

**不推荐**
```
button{
  width:100px;height:50px;color:#fff;background:#00a0e9;
}
```

**推荐**
```
button{
  width:100px;
  height:50px;
  color:#fff;
  background:#00a0e9;
}
```

#### 2.3.5 省略0后面的单位

**不推荐**
```
div{
  padding-bottom: 0px;
  margin: 0em;
}
```

**推荐**
```
div{
  padding-bottom: 0;
  margin: 0;
}
```
### 2.4 BEM 命名规范
#### 2.4.1 什么是 BEM 命名规范

- Bem 是块（block）、元素（element）、修饰符（modifier）的简写，由 Yandex 团队提出的一种前端 CSS 命名方法论。

> \-  中划线 ：仅作为连字符使用，表示某个块或者某个子元素的多单词之间的连接记号。

> __  双下划线：双下划线用来连接块和块的子元素

> _   单下划线：单下划线用来描述一个块或者块的子元素的一种状态

- BEM 是一个简单又非常有用的命名约定。让你的前端代码更容易阅读和理解，更容易协作，更容易控制，更加健壮和明确，而且更加严密。


#### 2.4.2 BEM 命名模式

BEM 命名约定的模式是：

```javascript
.block {}

.block__element {}

.block_modifier {}
```

- 每一个块(block)名应该有一个命名空间（前缀）
    - `block` 代表了更高级别的抽象或组件。
    - `block__element` 代表 .block 的后代，用于形成一个完整的 .block 的整体。
    - `block--modifier` 代表 .block 的不同状态或不同版本。

使用两个连字符和下划线而不是一个，是为了让你自己的块可以用单个连字符来界定。如：

```javascript
.sub-block__element {}

.sub-block_modifier {}
复制代码
```

#### 2.4.3 BEM 命名法的好处

BEM的关键是，可以获得更多的描述和更加清晰的结构，从其名字可以知道某个标记的含义。于是，通过查看 HTML 代码中的 class 属性，就能知道元素之间的关联。

常规的命名法示例：

```javascript
<div class="article">
    <div class="body">
        <button class="button-primary"></button>
        <button class="button-success"></button>
    </div>
</div>
复制代码
```

- 这种写法从 DOM 结构和类命名上可以了解每个元素的意义，但无法明确其真实的层级关系。在 css 定义时，也必须依靠层级选择器来限定约束作用域，以避免跨组件的样式污染。

使用了 BEM 命名方法的示例：

```javascript
<div class="article">
    <div class="article__body">
        <div class="tag"></div>
        <button class="article__button--primary"></button>
        <button class="article__button--success"></button>
    </div>
</div>
复制代码
```

- 通过 BEM 命名方式，模块层级关系简单清晰，而且 css 书写上也不必作过多的层级选择。

#### 2.4.4 什么时候应该用 BEM 格式

- 使用 BEM 的诀窍是，你要知道什么时候哪些东西是应该写成 BEM 格式的。
- 并不是每个地方都应该使用 BEM 命名方式。当需要明确关联性的模块关系时，应当使用 BEM 格式。
- 比如只是一条公共的单独的样式，就没有使用 BEM 格式的意义：

```javascript
.hide {
    display: none !important;
}
复制代码
```

#### 2.4.5  在 CSS 预处理器中使用 BEM 格式

- BEM 的一个槽点是，命名方式长而难看，书写不雅。相比 BEM 格式带来的便利来说，我们应客观看待。
- 而且，一般来说会使用通过 LESS/SASS 等预处理器语言来编写 CSS，利用其语言特性书写起来要简单很多。

> 以 LESS 为例：

```javascript
.article {
    max-width: 1200px;
    &__body {
        padding: 20px;
    }
    &__button {
        padding: 5px 8px;
        &--primary {background: blue;}
        &--success {background: green;}
    }
}
复制代码
```

#### 2.4.6  在流行框架的组件中使用 BEM 格式

- 在当前流行的 `Vue.js` / `React` / `Angular` 等前端框架中，都有 CSS 组件级作用域的编译实现，其基本原理均为利用 CSS 属性选择器特性，为不同的组件生成不同的属性选择器。
- 当你选择了这种局部作用域的写法时，在较小的组件中，BEM 格式可能显得没那么重要。但对于公共的、全局性的模块样式定义，还是推荐使用 BEM 格式。
- 另外，对于对外发布的公共组件来说，一般为了风格的可定制性，都不会使用这种局部作用域方式来定义组件样式。此时使用 BEM 格式也会大显其彩。

#### 2.4.7 避免 .block__el1__el2 的格式

- 在深层次嵌套的 DOM
- 结构下，应避免过长的样式名称定义。
- 层级最后不要超过 4 级，不然增加阅读的理解难度

#### 2.4.8 推荐写法和风格

```javascript
.form { }
.form--theme-xmas { }
.form--simple { }
.form__input { }
.form__submit { }
.form__submit--disabled { }

//对应的HTML结构如下：
<form class="form form--theme-xmas form--simple">
  <input class="form__input" type="text" />
  <input
    class="form__submit form__submit--disabled"
    type="submit" />
</form>
```


