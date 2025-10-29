<template>
	<Person/>
</template>

<script lang="ts">
	  import Person from './pages/index/index.vue'
	    export default {
	      name:'App', //组件名
	      components:{Person} //注册组件
	    }
	
	
</script>

<style>
	/* Tailwind 入口 */
	@tailwind base;
	@tailwind components;
	@tailwind utilities;
</style>