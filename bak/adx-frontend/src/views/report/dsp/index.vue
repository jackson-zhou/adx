<template>
  <div class="table-page-wrapper">
    <div v-show="searchStatus" class="search-wrapper">
      <date-format-select
        @changeDateFormatData="changeDateFormatData($event.dateFormatId)"
        :isMonthly="true"
      />
      <search-dsp-select v-model="tableParams.dspId" />
      <search-dsp-slot-select
        v-model="dspSlotIdList"
        :dsp-id="tableParams.dspId"
        multiple
      />
      <search-dsp-label-select
        v-model="tableParams.tag"
        :dsp-id="tableParams.dspId"
        :dsp-slot-id="dspSlotIdList"
        @upTag="upTag"
      />
      <search-budget-type v-model="tableParams.budget" />
      <search-slot-Type-select v-model="tableParams.slotTypeId" />
      <el-select
        v-model="tableParams.appType"
        clearable
        placeholder="请选择设备类型"
        size="medium"
      >
        <el-option label="Android" :value="1"></el-option>
        <el-option label="ios " :value="2"></el-option>
        <el-option label="鸿蒙" :value="3"></el-option>
        <el-option label="其他" :value="4"></el-option>
      </el-select>
      <el-select
        v-model="tableParams.subjectId"
        clearable
        placeholder="请选择主体"
        size="medium"
      >
        <el-option
          v-for="item in subjectList"
          :label="item.subjectName"
          :value="item.subjectId"
        ></el-option>
      </el-select>
      <base-date-picker @changeDate="changeDate" style="margin-right: 15px" />
      <el-button @click="toQuery" type="primary" size="medium">搜索</el-button>
    </div>

    <div class="table-wrapper">
      <table-column
        @search="searchColumn"
        @refresh="toQuery"
        @change="changeColumn"
        :column="columns"
        :hide="hides"
        table-id="dspReport"
        style="padding-bottom: 10px"
      >
        <el-button
          @click="downExcel('/report/dsp/list/xlsx', 'DSP报表', tableParams)"
          type="warning"
          size="small"
          >下载
        </el-button>
        <el-button @click="inspectDau" type="warning" size="small"
          >检查dau</el-button
        >
      </table-column>

      <el-table
        v-loading="tableLoading"
        :data="tableData"
        height="80vh"
        :header-cell-style="{ background: '#fafafa' }"
        :summary-method="tableSummary"
        show-summary
        highlight-current-row
        :load="load"
        :tree-props="{ children: 'children', hasChildren: 'hasChildren' }"
        ref="report"
        row-key="id"
        lazy
        size="small"
        class="js-table"
        style="width: 100%"
        @sort-change="sortChange"
        @selection-change="selectionChange"
      >
        <el-table-column
          type="selection"
          width="55"
          :selectable="handleDisable"
        >
        </el-table-column>

        <el-table-column
          v-if="
            tableParams.isDay === 1 ||
            tableParams.isHour === 1 ||
            tableParams.isMonth === 1
          "
          prop="reportTime"
          :label="
            tableParams.isDay === 1 || tableParams.isMonth === 1
              ? '日期'
              : '时间'
          "
          sortable
          align="center"
        />
        <el-table-column
          v-for="(v, i) in checkColumns"
          :prop="v.field"
          :label="v.title"
          :width="v.width"
          :sortable="
            v.field === 'reportTime' ||
            v.field === 'dspSlotName' ||
            v.field === 'uniClkSmt' ||
            v.field === 'reqSmt' ||
            v.field === 'dauDspSlotReqSmt' ||
            v.field === 'effectiveFillingRate' ||
            v.field === 'effectiveShowRat' ||
            v.field === 'time' ||
            v.field === 'showRat' ||
            v.field === 'uniShowSmt' ||
            v.field === 'repSmt' ||
            v.field === 'fillingRate' ||
            v.field === 'clickRate' ||
            v.field === 'dpRate' ||
            v.field === 'dpSmt' ||
            v.field === 'resSmt' ||
            v.field === 'uniWinSmt' ||
            v.field === 'channelEcpm' ||
            v.field === 'ecpmAverage' ||
            v.field === 'auctionPrice' ||
            v.field === 'cpcPrice' ||
            v.field === 'profit' ||
            v.field === 'effectiveResSmt' ||
            v.field === 'winPrice'
          "
          :min-width="v.minWidth"
          :key="i"
          align="center"
        >
          <template v-slot="scope">
            <el-tag
              v-if="
                v.field === 'deeplinkNumberProportion' ||
                v.field === 'timeoutNumberProportion'
              "
              type="info"
            >
              {{ scope.row[v.field] }}</el-tag
            >
            <el-tag
              v-else-if="
                v.field === 'fillingRate' ||
                v.field === 'showRat' ||
                v.field === 'clickRate' ||
                v.field === 'dpRate' ||
                v.field === 'bidRate' ||
                v.field === 'effectiveFillingRate' ||
                v.field === 'effectiveShowRat'
              "
              type="info"
              >{{ scope.row[v.field] }}%</el-tag
            >
            <span v-else>{{ scope.row[v.field] }}</span>
          </template>
        </el-table-column>
        <el-table-column label="图表">
          <template v-slot="scope" align="center">
            <el-button
              size="mini"
              @click="openMyEchart(scope.row)"
              :disabled="scope.row['slotName']"
              >查看</el-button
            >
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        @size-change="sizeChange"
        @current-change="currentChange"
        :total="pagination.total"
        :pager-count="6"
        :current-page="pagination.pageNum"
        :page-size="pagination.pageSize"
        :page-sizes="[10, 30, 60]"
        background
        layout="total,sizes,prev,pager,next"
        style="margin-top: 40px"
      />
    </div>

    <el-dialog
      v-model="dialogStatus"
      :close-on-click-modal="false"
      @close="close"
      width="80%"
      append-to-body
    >
      <my-echart :listData="listData" :title="'报表图'" />
      <div id="dauPic" ref="dauPic" style="height: 80vh"></div>
    </el-dialog>
    <el-dialog
      v-model="checkDialog"
      :close-on-click-modal="false"
      @close="closeCheckDialog"
      width="50%"
      append-to-body
    >
      <div>
        <div>
          日期:{{ this.tableParams.startTime }}-{{ this.tableParams.endTime }}
        </div>
        <div
          v-for="item in checkDauData.slotDauNumList"
          :key="item.slotId"
          style="padding: 10px"
        >
          <span style="margin-right: 10px">广告位:{{ item.slotName }},</span
          ><span>dau: {{ item.dauNum }}</span>
        </div>
        <div>合并后dau数为:{{ checkDauData.sumDauNum }}</div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import DateFormatSelect from "@/components/DateFormatSelect";
import SearchDspSelect from "@/components/SearchDspSelect";
import SearchDspLabelSelect from "@/components/SearchDspLabelSelect";
import SearchDspSlotSelect from "@/components/SearchDspSlotSelect";
import BaseDatePicker from "@/components/BaseDatePicker";
import TableColumn from "@/components/TableColumn";
import SearchBudgetType from "@/components/SearchBudgetType";
import SearchSlotTypeSelect from "@/components/SearchSlotTypeSelect";
import { getDspDetailReportList, getDspList } from "@/api/manage/dsp/dsp";
import { uuid } from "@/util/util";
import { dauDspInspect, getMasterSubjectInfo } from "@/api/report/dsp";

import initTableMixin from "@/mixins/initTable";
import { downExcelMixin } from "@/mixins/downExcel";
import myEchart from "@/components/myEchart";
import * as echarts from "echarts";
import { LineChart, BarChart } from "echarts/charts";
import { CanvasRenderer } from "echarts/renderers";
import {
  GridComponent,
  TooltipComponent,
  TitleComponent,
  LegendComponent,
  ToolboxComponent,
} from "echarts/components";
echarts.use([
  CanvasRenderer,
  LineChart,
  BarChart,
  TooltipComponent,
  GridComponent,
  TitleComponent,
  LegendComponent,
  ToolboxComponent,
]);

export default {
  name: "Dsp",
  components: {
    DateFormatSelect,
    SearchDspSelect,
    SearchDspLabelSelect,
    SearchDspSlotSelect,
    BaseDatePicker,
    TableColumn,
    SearchBudgetType,
    myEchart,
    SearchSlotTypeSelect,
  },
  mixins: [initTableMixin, downExcelMixin],
  data() {
    return {
      columns: [
        { field: "dspName", title: "DSP平台" },
        { field: "dspSlotName", title: "广告位名称" },
        { field: "dspSlotCode", title: "广告位Code" },
        { field: "reqSmt", title: "请求数" },
        { field: "dauDspSlotReqSmt", title: "请求dau" },
        { field: "resSmt", title: "填充数" },
        { field: "effectiveResSmt", title: "有效填充" },
        { field: "fillingRate", title: "填充率" },
        { field: "effectiveFillingRate", title: "有效填充率" },
        { field: "uniShowSmt", title: "展示数" },
        { field: "showRat", title: "展示率" },
        { field: "effectiveShowRat", title: "有效展示率" },
        { field: "uniClkSmt", title: "点击数" },
        { field: "clickRate", title: "点击率" },
        { field: "deeplinkNumberProportion", title: "dp填充率" },
        { field: "timeoutNumberProportion", title: "超时率" },
        { field: "dpRate", title: "dp唤起率" },
        { field: "dpSmt", title: "唤起数" },
        { field: "cpcPrice", title: "CPC单价" },
        { field: "auctionPrice", title: "支出" },
        { field: "channelEcpm", title: "支出ecpm" },
        { field: "winPrice", title: "收入" },
        { field: "ecpmAverage", title: "收入ecpm" },
        { field: "profit", title: "利润" },
        { field: "time", title: "时长(毫秒)" },
        { field: "uniWinSmt", title: "竞得数" },
        { field: "bidRate", title: "竞得率" },
      ],
      hides: [
        "uniWinSmt",
        "bidRate",
        "cpcPrice",
        "effectiveResSmt",
        "effectiveShowRat",
        "effectiveFillingRate",
      ],
      listData: [],
      dateId: undefined,
      dialogStatus: false,
      dspSlotIdList: [],
      selectionColumn: [],
      checkDialog: false,
      checkDauData: [],
      slotIdLists: [],
      dauData: {
        data1: [],
        data2: [],
      },
      subjectList: [],
    };
  },
  created() {
    this.getSubjectInfo();
  },
  mounted() {
    this.$nextTick(() => {
      this.init();
    });
  },
  methods: {
    getSubjectInfo() {
      getMasterSubjectInfo().then((res) => {
        this.subjectList = res.data;
      });
    },
    getDauData(x, y) {
      const myChart = echarts.init(this.$refs.dauPic);
      const option = {
        title: {
          text: "DAU图表",
          left: "center",
          textStyle: {
            color: "#333",
            lineHeight: 50,
          },
        },

        legend: {
          data: ["非DAU占比", "DAU占比"],
          top: "50",
          right: "20",
          textStyle: {
            fontSize: 15,
          },
          itemHeight: 15,
          bottom: "20",
          height: "20",
        },
        // tooltip提示  trigger触发器 axis轴线触发，item 当前项触发
        tooltip: { trigger: "axis" },
        yAxis: {},
        xAxis: {
          data: ["请求DAU"],
          boundaryGap: ["40%", "40%"],
        },
        series: [
          {
            name: "非DAU占比",
            type: "bar",
            data: y,
            stack: true,
            // stack堆叠，label 标签，position位置，inside内部，right右侧，formmater格式
            // \n 代表换行，{a}系列名 "蓝蓝" {b}数值名 "vue"  {c}数值  80
            label: {
              show: false,
              position: "insideRight",
            },
          },
          {
            name: "DAU占比",
            type: "bar",
            data: x,
            stack: true,
            label: {
              show: false,
              position: "insideRight",
            },
          },
        ],
      };
      option && myChart.setOption(option);
    },
    beforeInit() {
      this.tableUrl = "/report/dsp/list";
      this.tableParams.pageNum = this.pagination.pageNum;
      this.tableParams.pageSize = this.pagination.pageSize;
      return true;
    },
    afterInit(res) {
      this.tableData = this.generateTableId(res.data.records, 0);
    },
    handleDisable(row) {
      return !row.slotName;
    },
    upTag(tag) {
      this.tableParams.tag = tag;
    },
    sizeChange(e) {
      this.pagination.pageSize = e;
      this.tableParams.pageSize = e;
      this.init();
    },
    currentChange(e) {
      this.pagination.pageNum = e;
      this.tableParams.pageNum = e;
      this.init();
    },
    toQuery() {
      // if (this.dateId !== 2) {
      //   this.tableParams.desc = ''
      //   this.tableParams.asc = ''
      // }
      if (this.dspSlotIdList) {
        this.tableParams.dspSlotIdList = this.dspSlotIdList.join(",");
      }
      this.init();
    },
    changeDate(date) {
      this.tableParams.startTime = date.startTime;
      this.tableParams.endTime = date.endTime;
    },
    changeDateFormatData(dateFormatId) {
      // this.dateId = dateFormatId
      this.tableParams.isDay = null;
      this.tableParams.isHour = null;
      this.tableParams.isMonth = null;
      if (dateFormatId === 0) {
        this.tableParams.isDay = 2;
        this.tableParams.isHour = 2;
        this.tableParams.isMonth = 2;
        this.tableParams.desc = "";
      } else if (dateFormatId === 1) {
        this.tableParams.isDay = 1;
        this.tableParams.desc = "reportTime";
      } else if (dateFormatId === 2) {
        this.tableParams.isHour = 1;
        this.tableParams.desc = "reportTime";
      } else if (dateFormatId === 3) {
        this.tableParams.isMonth = 1;
        this.tableParams.desc = "reportTime";
      }
    },
    selectionChange(selection) {
      this.selectionColumn = selection;
    },
    // 检查dau
    inspectDau() {
      if (this.selectionColumn.length > 0) {
        const slotIdList = [];
        this.selectionColumn.forEach((index) => {
          slotIdList.push(index.dspSlotId);
        });
        this.slotIdLists = slotIdList.toString();
        dauDspInspect({
          slotIdList: this.slotIdLists,
          pageNum: this.tableParams.pageNum,
          pageSize: this.tableParams.pageSize,
          startTime: this.tableParams.startTime,
          endTime: this.tableParams.endTime,
        }).then((res) => {
          if (res.code === 200) {
            this.checkDauData = res.data;
            this.checkDialog = true;
          } else {
            this.$message.error(res.msg);
          }
        });
      } else {
        this.$message.error("请先选择检查项");
      }
    },
    load(tree, treeNode, resolve) {
      this.$nextTick(() => {
        let time;
        if (this.tableParams.isDay === 1) {
          time = 2;
        } else if (this.tableParams.isHour === 1) {
          time = 1;
        } else {
          time = 2;
        }
        const search = {
          dspSlotId: tree.dspSlotId,
          timeType: time,
          // budget:this.tableParams.budget,
          asc: this.tableParams.asc,
          desc: this.tableParams.desc,
        };
        if (tree.reportTime === undefined) {
          search.finishTime = this.tableParams.endTime;
          search.startTime = this.tableParams.startTime;
        } else {
          search.finishTime = tree.reportTime;
          search.startTime = tree.reportTime;
        }
        getDspDetailReportList(search).then((res) => {
          if (res.code === 200) {
            resolve(this.generateTableId(res.data, tree.id));
          }
        });
      });
    },
    generateTableId(data, base) {
      if (!data) return [];
      for (let i = 0; i < data.length; i++) {
        data[i].id = uuid();

        if (base === 0) {
          data[i].hasChildren = true;
        } else {
          data[i].dspSlotCode = data[i].slotId;
          data[i].dspName = data[i].channelName;
          data[i].dspSlotName = data[i].slotName;
          data[i].dauDspSlotReqSmt = data[i].dauReqSmt;
        }
      }
      return data;
    },
    tableSummary(row) {
      const arr = [
        "reqSmt",
        "resSmt",
        "dauDspSlotReqSmt",
        "uniShowSmt",
        "uniClkSmt",
        "dpSmt",
        "uniWinSmt",
        "auctionPrice",
        "profit",
        "winPrice",
      ];
      const fixedArr = ["auctionPrice", "winPrice", "profit"];
      const fixed2Arr = [
        "channelEcpm",
        "ecpmAverage",
        "fillingRate",
        "showRat",
        "clickRate",
        "dpRate",
        "bidRate",
      ];
      const { data } = row;
      const checklists = this.checkColumns.map((item) => {
        return item.field;
      });
      checklists.unshift("0");
      if (this.tableParams.isDay === 1 || this.tableParams.isHour === 1) {
        checklists.unshift("0");
      }
      const out = [];
      for (let i = 0; i < checklists.length; i++) {
        if (i === 0) {
          out[i] = "合计";
        } else {
          if (fixedArr.indexOf(checklists[i]) > -1) {
            out[i] =
              arr.indexOf(checklists[i]) > -1
                ? data
                    .reduce((total, item) => {
                      return total + Number(item[checklists[i]]);
                    }, 0)
                    .toFixed(4)
                : "-";
          } else if (fixed2Arr.indexOf(checklists[i]) > -1) {
            switch (checklists[i]) {
              case "channelEcpm":
                out[i] = (
                  (data.reduce((total, item) => {
                    return total + Number(item.auctionPrice);
                  }, 0) /
                    data.reduce((total, item) => {
                      return total + Number(item.uniShowSmt);
                    }, 0)) *
                  1000
                ).toFixed(4);
                break;
              case "ecpmAverage":
                out[i] = (
                  (data
                    .reduce((total, item) => {
                      return total + Number(item.winPrice);
                    }, 0)
                    .toFixed(4) /
                    data.reduce((total, item) => {
                      return total + Number(item.uniShowSmt);
                    }, 0)) *
                  1000
                ).toFixed(2);
                break;
              case "fillingRate":
                out[i] = (
                  (data.reduce((total, item) => {
                    return total + Number(item.resSmt);
                  }, 0) /
                    data.reduce((total, item) => {
                      return total + Number(item.reqSmt);
                    }, 0)) *
                  100
                ).toFixed(2);
                break;
              case "showRat":
                out[i] = (
                  (data.reduce((total, item) => {
                    return total + Number(item.uniShowSmt);
                  }, 0) /
                    data.reduce((total, item) => {
                      return total + Number(item.resSmt);
                    }, 0)) *
                  100
                ).toFixed(2);
                break;
              case "clickRate":
                out[i] = (
                  (data.reduce((total, item) => {
                    return total + Number(item.uniClkSmt);
                  }, 0) /
                    data.reduce((total, item) => {
                      return total + Number(item.uniShowSmt);
                    }, 0)) *
                  100
                ).toFixed(2);
                break;
              case "dpRate":
                out[i] = (
                  (data.reduce((total, item) => {
                    return total + Number(item.dpSmt);
                  }, 0) /
                    data.reduce((total, item) => {
                      return total + Number(item.uniClkSmt);
                    }, 0)) *
                  100
                ).toFixed(2);
                break;
              case "bidRate":
                out[i] = (
                  (data.reduce((total, item) => {
                    return total + Number(item.uniWinSmt);
                  }, 0) /
                    data.reduce((total, item) => {
                      return total + Number(item.resSmt);
                    }, 0)) *
                  100
                ).toFixed(2);
                break;
            }
          } else {
            out[i] =
              arr.indexOf(checklists[i]) > -1
                ? data.reduce((total, item) => {
                    return total + Number(item[checklists[i]]);
                  }, 0)
                : "-";
          }
        }
      }
      return out;
    },
    openMyEchart(data) {
      this.dialogStatus = true;
      const search = {
        dspSlotId: data.dspSlotId,
        dspId: data.dspId,
        isDay: 2,
        isHour: 1,
        pageNum: 1,
        pageSize: 1000,
        desc: "reportTime",
      };
      search.endTime = this.tableParams.endTime;
      search.startTime = this.tableParams.startTime;
      getDspList(search).then((res) => {
        if (res.code === 200) {
          this.listData = res.data.records;
          let sum1 = 0;
          let sum2 = 0;
          for (let i = 0; i < res.data.records.length; i++) {
            sum1 += res.data.records[i].reqSmt;
            sum2 += res.data.records[i].dauDspSlotReqSmt;
          }
          const c = (sum2 / sum1) * 100;
          const d = [1 - sum2 / sum1] * 100;
          const a = c.toFixed(2);
          const b = d.toFixed(2);
          this.dauData.data1.push(a);
          this.dauData.data2.push(b);
          this.getDauData(this.dauData.data1, this.dauData.data2);
        }
        this.dauData.data1 = [];
        this.dauData.data2 = [];
      });
    },
    close() {
      this.listData = [];
      this.dialogStatus = false;
    },
    closeCheckDialog() {
      this.checkDialog = false;
    },
    sortChange(column) {
      this.tableParams.asc = "";
      this.tableParams.desc = "";
      if (column.order === "ascending") {
        this.tableParams.asc = column.prop;
      } else {
        this.tableParams.desc = column.prop;
      }
      this.init();
    },
  },
};
</script>

<style scoped lang="scss">
.search-wrapper {
  padding: 15px 15px 5px;
  margin-bottom: 10px;
  background: #ffffff;

  & > * {
    margin-right: 15px;
    margin-bottom: 10px;

    &:last-child {
      margin-right: 0;
    }
  }

  & > .el-select,
  & > .el-input {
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

::v-deep.el-table__expand-icon {
  width: auto !important;
}

::v-deep.el-table__body-wrapper {
  order: 0;
}
</style>
