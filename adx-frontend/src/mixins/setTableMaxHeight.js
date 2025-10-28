export default {
  data () {
    return {
      tableMaxHeight: undefined
    }
  },
  mounted () {
    this.setTableMaxHeight()
    window.onresize = () => {
      clearTimeout(this.timer)
      this.timer = setTimeout(() => {
        this.setTableMaxHeight()
      }, 100)
    }
  },
  methods: {
    setTableMaxHeight () {
      const appMainDomHeight = document.getElementsByClassName('app-main')[0].clientHeight
      const tableTop = document.getElementsByClassName('js-table')[0].offsetTop
      this.tableMaxHeight = appMainDomHeight - tableTop - 20 - 95
    }
  },
  beforeUnmount () {
    window.onresize = null
  }
}
