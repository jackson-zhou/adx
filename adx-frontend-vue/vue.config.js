/**
 * 配置该文件可以参考:
 * https://cli.vuejs.org/zh/config/#%E7%9B%AE%E6%A0%87%E6%B5%8F%E8%A7%88%E5%99%A8
 */
const resolve = dir => require('path').join(__dirname, dir)
// 对process.env.NODE_ENV做判断看当前是在那个环境中，不同环境加载不同的element ui主题
if (process.env.NODE_ENV === 'development') {
  module.exports = {
    lintOnSave: false,
    // devServer: {
    //   proxy: 'http://localhost:8081',
    //   public: '192.168.0.17:8081'  // 本地ip
    //  },
    // 基本路径
    publicPath: '/',
    // 输出文件目录
    outputDir: 'dist',
    // 放置生成的静态资源 (js、css、img、fonts) 的 (相对于 outputDir 的) 目录。
    assetsDir: 'static',
    chainWebpack: config => {
    // 这里是对环境的配置，不同的环境对应不同的BASE_URL
      config.plugin('define').tap(args => {
        args[0]['process.env'].VUE_APP_BASE_API = JSON.stringify(
          process.env.VUE_APP_BASE_API
        )
        return args
      })
      config.plugin('html').tap(args => {
        args[0].title = process.env.HTML_TITLE
        args[0].iconuri = process.env.HTML_ICON_URI
        return args
      })
      // 设置别名
      config.resolve.alias
        .set('@', resolve('src'))

      const svgRule = config.module.rule('svg')
      svgRule.uses.clear()
      svgRule
        .use('svg-sprite-loader')
        .loader('svg-sprite-loader')
        .options({
          symbolId: 'icon-[name]'
        })
    },
    // 定义scss全局变量
    css: {
    // 是否使用css分离插件 ExtractTextPlugin
      extract: true,
      // 开启 CSS source maps?
      sourceMap: false,
      loaderOptions: {
        sass: {
        // 向预处理器 Loader 传递选项
        // doc : https://cli.vuejs.org/zh/guide/css.html#%E5%90%91%E9%A2%84%E5%A4%84%E7%90%86%E5%99%A8-loader-%E4%BC%A0%E9%80%92%E9%80%89%E9%A1%B9
          prependData: '@import "~@/styles/global2.scss";'// 根据环境加载不同的element ui主题
        }
      }
    }
  }
} else if (process.env.NODE_ENV === 'production') {
  module.exports = {
    lintOnSave: false,
    // devServer: {
    //   proxy: 'http://localhost:8081',
    //   public: '192.168.0.17:8081'  // 本地ip
    //  },
    // 基本路径
    publicPath: '/',
    // 输出文件目录
    outputDir: 'dist',
    // 放置生成的静态资源 (js、css、img、fonts) 的 (相对于 outputDir 的) 目录。
    assetsDir: 'static',
    chainWebpack: config => {
      config.optimization.minimizer('terser').tap((args) => {
        args[0].terserOptions.compress.drop_console = true
        return args
      })
      // 这里是对环境的配置，不同的环境对应不同的BASE_URL
      config.plugin('define').tap(args => {
        args[0]['process.env'].VUE_APP_BASE_API = JSON.stringify(
          process.env.VUE_APP_BASE_API
        )
        return args
      })
      config.plugin('html').tap(args => {
        args[0].title = process.env.HTML_TITLE
        args[0].iconuri = process.env.HTML_ICON_URI
        return args
      })
      // 设置别名
      config.resolve.alias
        .set('@', resolve('src'))

      const svgRule = config.module.rule('svg')
      svgRule.uses.clear()
      svgRule
        .use('svg-sprite-loader')
        .loader('svg-sprite-loader')
        .options({
          symbolId: 'icon-[name]'
        })
    },
    // 定义scss全局变量
    css: {
    // 是否使用css分离插件 ExtractTextPlugin
      extract: true,
      // 开启 CSS source maps?
      sourceMap: false,
      loaderOptions: {
        sass: {
        // 向预处理器 Loader 传递选项
        // doc : https://cli.vuejs.org/zh/guide/css.html#%E5%90%91%E9%A2%84%E5%A4%84%E7%90%86%E5%99%A8-loader-%E4%BC%A0%E9%80%92%E9%80%89%E9%A1%B9
          prependData: '@import "~@/styles/global2.scss";'
        }
      }
    }
  }
} else {
  module.exports = {
    lintOnSave: false,
    // devServer: {
    //   proxy: 'http://localhost:8081',
    //   public: '192.168.0.17:8081'  // 本地ip
    //  },
    // 基本路径
    publicPath: '/',
    // 输出文件目录
    outputDir: 'dist',
    // 放置生成的静态资源 (js、css、img、fonts) 的 (相对于 outputDir 的) 目录。
    assetsDir: 'static',
    chainWebpack: config => {
    // 这里是对环境的配置，不同的环境对应不同的BASE_URL
      config.plugin('define').tap(args => {
        args[0]['process.env'].VUE_APP_BASE_API = JSON.stringify(
          process.env.VUE_APP_BASE_API
        )
        return args
      })
      config.plugin('html').tap(args => {
        args[0].title = process.env.HTML_TITLE
        args[0].iconuri = process.env.HTML_ICON_URI
        return args
      })
      // 设置别名
      config.resolve.alias
        .set('@', resolve('src'))

      const svgRule = config.module.rule('svg')
      svgRule.uses.clear()
      svgRule
        .use('svg-sprite-loader')
        .loader('svg-sprite-loader')
        .options({
          symbolId: 'icon-[name]'
        })
    },
    // 定义scss全局变量
    css: {
    // 是否使用css分离插件 ExtractTextPlugin
      extract: true,
      // 开启 CSS source maps?
      sourceMap: false,
      loaderOptions: {
        sass: {
        // 向预处理器 Loader 传递选项
        // doc : https://cli.vuejs.org/zh/guide/css.html#%E5%90%91%E9%A2%84%E5%A4%84%E7%90%86%E5%99%A8-loader-%E4%BC%A0%E9%80%92%E9%80%89%E9%A1%B9
          prependData: '@import "~@/styles/global.scss";'
        }
      }
    }
  }
}
