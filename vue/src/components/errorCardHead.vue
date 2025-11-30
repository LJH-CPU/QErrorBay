<template>
  <div>
    <ErrorCardSearchBox @search="onSearch" @filter="onFilter"/>
  </div>

</template>

<script setup lang="ts">
import ErrorCardSearchBox from './errorCardSearchBox.vue';

// 搜索回调

function onSearch(item:{label:string,value:unknown}){
  console.log('选中:', item)
  // 这里去调接口 / 更新列表
}

// 筛选回调
function onFilter(cond:{category:string,status:string}){
  console.log('筛选条件:', cond)
  // 把条件拼到请求参数里重新拉数据
}
</script>
