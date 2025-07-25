<script setup>

import ApplicationSettingModel from "@/model/ApplicationSettingModel.js";
import UserSettingModel from "@/model/UserSettingModel.js";

defineProps({
    application: {
        type: Object,
        default:() => new ApplicationSettingModel()
    }
})

</script>

<template>
    <el-row style="width: 100%;">
        <!-- 左边 -->
        <el-col :span="11">
            <el-form-item label="操作日志保留时长 (天)">
                <el-input v-model="application.operationLogStored"/>
            </el-form-item>

        </el-col>
        <el-col :span="1"></el-col>
        <!-- 右边 -->
        <el-col :span="12">

        </el-col>
    </el-row>
</template>

<style scoped lang="scss">

</style>