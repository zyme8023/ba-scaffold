<script setup>

import {inject, onBeforeMount, onMounted, ref} from "vue";

const bus = inject('bus')
const list = ref({})


const onClose = (item) => {
    delete list.value[item.id]
}
const onOpen = () => {
    show.value = true
}

const handler = (json) => {
    list.value[json.data.id] = json.data
}

onMounted(() => {
    bus.on('progress', handler)
})

onBeforeMount(() => {
    bus.off('progress', handler)
})

</script>

<template>
    <el-row class="notification" v-if="Object.keys(list).length > 0">
        <el-row class="status" align="middle">
            <el-col :span="12">处理进度</el-col>
            <el-col :span="12" >
<!--                <el-row justify="end">-->
<!--                    <el-icon style="cursor: pointer" @click="onClose"><Close /></el-icon>-->
<!--                </el-row>-->
            </el-col>
        </el-row>
        <el-row class="content">
            <template v-for="(item,index) in list" :key="index">
                <el-row class="content-item" >
                    <el-row class="item-title">
                        <el-col :span="12">{{ item.title }}</el-col>
                        <el-col :span="12" >
                            <el-row justify="end" align="middle" style="margin-right: 10px">
                                <el-icon style="cursor: pointer" v-if="Math.abs(item.current) >=100"
                                         @click="onClose(item)"><Close /></el-icon>
                            </el-row>
                        </el-col>
                    </el-row>
                    <el-row class="item-con" >
                        <el-progress striped :percentage="Math.abs(item.current)" :status="item.status" style="width: 100%" />
                    </el-row>
                </el-row>
            </template>
        </el-row>
    </el-row>
</template>

<style scoped lang="scss">
.notification{
    user-select: none;
    position: absolute;
    z-index: 99;
    bottom: 0;
    right: 0;
    width: 350px;
    max-height: 200px;
    border: 1px solid var(--el-border-color);

    .status{
        font-weight: bold;
        font-size: 16px;
        width: 100%;
        height: 40px;
        padding: 0 10px;
        background-color: var(--el-color-primary-light-9);
    }

    .content{
        width: 100%;
        max-height: 150px;
        padding: 5px;
        display: flex;
        flex-direction: row; /* 保持垂直布局 */
        gap: 5px; /* 添加间距 */
        overflow-y: auto;
        background-color: var(--el-fill-color-blank);

        .content-item{

            width: 100%;
            height: 50px;

            .item-title,.item-con{
                width: 100%;
                padding-left: 5px;
                align-content: start;
                font-weight: bold;
                font-size: 14px;
            }
            .item-con{
                padding-left: 15px;
            }

        }
    }
}
</style>