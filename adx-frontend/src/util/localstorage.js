const mystorage = (function mystorage () {
  const ms = 'mystorage'
  const storage = window.localStorage
  if (!window.localStorage) {
    alert('浏览器支持localstorage')
    return false
  }

  const set = function (key, value) {
    // 存储
    let mydata = storage.getItem(ms)
    if (!mydata) {
      this.init()
      mydata = storage.getItem(ms)
    }
    mydata = JSON.parse(mydata)
    mydata.data[key] = value
    storage.setItem(ms, JSON.stringify(mydata))
    return mydata.data
  }

  const get = function (key) {
    // 读取
    let mydata = storage.getItem(ms)
    if (!mydata) {
      return false
    }
    mydata = JSON.parse(mydata)

    return mydata.data[key]
  }

  const remove = function (key) {
    // 读取
    let mydata = storage.getItem(ms)
    if (!mydata) {
      return false
    }

    mydata = JSON.parse(mydata)
    delete mydata.data[key]
    storage.setItem(ms, JSON.stringify(mydata))
    return mydata.data
  }

  const clear = function () {
    // 清除对象
    storage.removeItem(ms)
  }

  const init = function () {
    storage.setItem(ms, '{"data":{}}')
  }

  return {
    set: set,
    get: get,
    remove: remove,
    init: init,
    clear: clear
  }
})()

export default mystorage
