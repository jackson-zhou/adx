<template>
  <div class='loading-component-wrapper' v-if="disabled">
    <div class="container"><i class="el-icon-loading" style="margin-right: 8px;"></i>{{ text }}</div>
  </div>
</template>

<script>
export default {
  props: {
    disabled: {
      type: Boolean,
      default: true
    },
    text: {
      type: String,
      default: '数据正在加载，请耐心等候'
    }
  }
}
</script>

<style lang='scss' scoped>
.loading-component-wrapper{
  position: fixed;
  top: 0;
  right: 0;
  bottom: 0;
  left: 0;
  display: flex;
  justify-content: center;
  align-items: center;
  color: rgba(0,0,0,.8);
  z-index: 9999;
  background: rgba(0,0,0,0.1);
  .container{
    padding: 15px 60px 15px 30px;
    font-size: 14px;
    border: 1px solid #ddd;
    background: #fff;
    box-shadow: 4px 4px 10px rgba(0,0,0,0.1);
  }
}
</style>
