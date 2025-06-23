<script setup>

import Page from "@/components/page/Page.vue";
import moduleJson from "@/components/page/moduleJson.js";
import {onMounted} from "vue";
import menuService from "@/service/impl/MenuService.js";


const module = moduleJson()

onMounted(() => {
    module.value.layout = {
        tableLeft: false,
        width: "0px",
        page: false,
        table: false,
        refresh: false
    }
    module.value.search.show = false
})

</script>

<template>
    <Page
        :module="module"
    >
        <template #operate-before>
            <el-button type="primary">保存</el-button>
        </template>
        <template #table>
            <el-tabs type="border-card" style="height: 100vh">
                <el-tab-pane label="用户安全设置">

                </el-tab-pane>
            </el-tabs>
        </template>
    </Page>

</template>

<style scoped lang="scss">

</style>