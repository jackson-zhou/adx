<template>
  <div class="table-page-wrapper">
    <div v-show="searchStatus" class="search-wrapper">
      <date-format-select @changeDateFormatData="changeDateFormatData($event.dateFormatId)" />
      <search-channel-select v-model="tableParams.channelId" />
      <search-channel-slot-select v-model="tableParams.slotId" :channel-id="tableParams.channelId" />
      <search-dsp-select v-model="tableParams.dspId" :dspType="null" />
      <search-dsp-slot-select v-model="tableParams.dspSlotId" :dsp-id="tableParams.dspId" />
      <el-date-picker v-model="date" type="datetimerange" @change="changeDate" :shortcuts="shortcuts" :editable="false"
        unlink-panels style="width: 270px; margin-right: 15px" range-separator="至" start-placeholder="开始日期"
        end-placeholder="结束日期">
      </el-date-picker>
      <el-button @click="toQuery" type="primary" size="medium">搜索</el-button>
      <el-button @click="
        downExcel(
          '/logBidResInfo/view/excel',
          '数据显示报表',
          downParam
        )
      " type="warning" size="medium" style="margin-left: 10px">下载
      </el-button>
    </div>

    <div class="table-wrapper">
      <table-column @search="searchColumn" @refresh="toQuery" @change="changeColumn" :column="columns"
        style="padding-bottom: 10px">
      </table-column>

      <el-table v-loading="tableLoading" :data="tableData" height="80vh" :header-cell-style="{ background: '#fafafa' }"
        highlight-current-row size="small" class="js-table" style="width: 100%">
        <el-table-column v-for="(v, i) in checkColumns" :label="v.title" :width="v.width" :min-width="v.minWidth"
          :key="i" align="center">
          <template v-slot="scope">
            <template v-if="v.field == 'clickUrl'">
              <el-popover placement="left" :width="1000" :show-after="200" trigger="click">
                <template #reference>
                  <span style="color: #409eff; cursor: pointer">查看</span>
                </template>
                <div>{{ scope.row[v.field] }}</div>
              </el-popover>
            </template>
            <template v-else-if="v.field === 'imgUrl'">
              <el-popover placement="left-start" width="350" trigger="click" ref="popover">
                <template #reference>
                  <div v-if="scope.row.imgUrl && scope.row.imgUrl.length > 0">
                    <el-image :src="
                      scope.row.imgUrl[0].indexOf('http') == 0
                        ? scope.row.imgUrl[0]
                        : $imgURL + scope.row.imgUrl[0]
                    " style="height: 100px" />
                  </div>
                  <div v-else>-</div>
                </template>
                <div v-if="scope.row.imgUrl && scope.row.imgUrl.length > 0">
                  <div>
                    <el-image v-for="(v, i) in scope.row.imgUrl" :src="v.indexOf('http') == 0 ? v : $imgURL + v"
                      :key="i" style="width: 300px" />
                  </div>
                </div>
              </el-popover>
            </template>
            <template v-else-if="v.field === 'imgSize'">
              <div>{{scope.row[v.field].join(',')}}</div>
            </template>
            <span v-else>{{ scope.row[v.field] }}</span>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination @size-change="sizeChange" @current-change="currentChange" :total="pagination.total"
        :pager-count="6" :current-page="pagination.pageNum" :page-size="pagination.pageSize"
        :page-sizes="[10, 30, 60, 100, 200]" background layout="total,sizes,prev,pager,next" style="margin-top: 40px" />
    </div>
  </div>
</template>

<script>
import DateFormatSelect from '@/components/DateFormatSelect'
import SearchChannelSelect from '@/components/SearchChannelSelect'
import SearchDspSlotSelect from '@/components/SearchDspSlotSelect'
import SearchDspSelect from '@/components/SearchDspSelect'
import SearchChannelSlotSelect from '@/components/SearchChannelSlotSelect'
import { formatDate, PURE_DATETIME_H_PATTERN } from '@/util/format'
import TableColumn from '@/components/TableColumn'
import { downExcelMixin } from '@/mixins/downExcel'

import initTableMixin from '@/mixins/initTable'

export default {
  name: 'dataDisplay',
  components: {
    DateFormatSelect,
    SearchChannelSelect,
    SearchDspSelect,
    SearchDspSlotSelect,
    SearchChannelSlotSelect,
    TableColumn
  },
  mixins: [initTableMixin, downExcelMixin],
  data () {
    return {
      columns: [
        { field: 'channelName', title: '渠道名称' },
        { field: 'slotName', title: '渠道广告位' },
        { field: 'dspName', title: 'DSP名称' },
        { field: 'dspSlotName', title: 'DSP广告位' },
        { field: 'title', title: '标题' },
        { field: 'textDesc', title: '描述' },
        { field: 'imgSize', title: '尺寸大小' },
        { field: 'clickUrl', title: '落地页' },
        { field: 'imgUrl', title: '广告素材' }
      ],
      date: [new Date(), new Date()],
      listData: [],
      shortcuts: [
        {
          text: '今天',
          value: (() => {
            const end = new Date()
            const start = new Date()
            return [start, end]
          })()
        },
        {
          text: '昨天',
          value: (() => {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24)
            end.setTime(end.getTime() - 3600 * 1000 * 24)
            return [start, end]
          })()
        },
        {
          text: '最近一周',
          value: (() => {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 6)
            return [start, end]
          })()
        }
      ]
    }
  },
  computed: {
    downParam () {
      const params = Object.assign({}, this.pagination, this.tableParams)
      delete params.total
      params.hoursOrDays = 1
      return params
    }
  },
  mounted () {
    this.$nextTick(() => {
      this.tableParams.hoursOrDays = 1
      this.date = [new Date(), new Date()]
      this.changeDate(this.date)
      this.init()
    })
  },
  methods: {
    beforeInit () {
      this.tableUrl = '/logBidResInfo/data/view/list'
      return true
    },
    afterInit (res) {
      this.getData(res.data.records)
      setInterval(() => {
        this.$forceUpdate()
      }, 1)

      // 直接赋值

      // this.tableData[0].channelName = res.data.records[0].channelName
      this.tableData.forEach((index, item) => {
        index.channelName = res.data.records[0].channelName
        index.slotName = res.data.records[0].slotName
        index.dspName = res.data.records[0].dspName
        index.dspSlotName = res.data.records[0].dspSlotName
      })
    },
    getData (data) {
      this.listData = []
      this.tableData = []
      // 获取数据后传入图片url获取尺寸(宽高)
      data.map((item) => {
        item.creative.imgSize = []
        item.creative.imgUrl.map(async (imgItem) => {
          let size = ''
          if (imgItem.indexOf('https') == 0) {
            size = await this.getImgSize(imgItem)
          } else {
            size = await this.getImgSize(`${this.$imgURL}${imgItem}`)
          }
          item.creative.imgSize.push(size)
        })
        this.listData.push(item.creative)
      })
      this.tableData = this.listData
    },
    // 获取图片尺寸
    getImgSize (url) {
      return new Promise((resolve, reject) => {
        const imgObj = new Image()
        imgObj.src = url
        imgObj.onload = () => {
          resolve(`${imgObj.width}*${imgObj.height}`)
        }
      })
    },
    changeDateFormatData (dateFormatId) {
      if (dateFormatId == 0) {
        this.tableParams.hoursOrDays = 1
      } else {
        this.tableParams.hoursOrDays = dateFormatId
      }
    },
    changeDate (date) {
      if (date) {
        this.tableParams.startTime = formatDate(
          date[0],
          PURE_DATETIME_H_PATTERN
        )
        this.tableParams.endTime = formatDate(date[1], PURE_DATETIME_H_PATTERN)
      }
    }
  }
}
</script>

<style scoped lang="scss">
.search-wrapper {
  padding: 15px 15px 5px;
  margin-bottom: 10px;
  background: #ffffff;

  &>* {
    margin-right: 15px;
    margin-bottom: 10px;

    &:last-child {
      margin-right: 0;
    }
  }

  &>.el-select,
  &>.el-input {
    width: 220px;
  }
}

.table-wrapper {
  padding: 15px;
  background: #ffffff;

  .table__operation {
    padding-bottom: 10px;
  }
}

.el-pagination {
  text-align: right;
}

pre {
  white-space: pre-wrap;
  max-height: 500px;
  overflow-y: scroll;
  overflow-x: hidden;
}
</style>
