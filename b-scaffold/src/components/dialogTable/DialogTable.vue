<script setup name="Dialog">
import {baseStore} from "@/store/baseStore.js";
import json from "./dialogTableJson.js";
import ZIndex from "@/components/dialog/zIndex.js";

let bs = baseStore()
let {menuFoldState} = storeToRefs(bs)

const props = defineProps({
    dialog: {
        type: Object,
        default: () => {
            return json
        }
    }
})
const emits = defineEmits([
    'close',
    'sizeChange',
    'currentChange'
])
const close = () => {
    emits('close')
    props.dialog.show = false
    ZIndex.subtract()
}
const sizeChange = () => {
    emits('sizeChange')
}
const currentChange = () => {
    emits('currentChange')
}
</script>
<template>
    <el-row :class="{'dialog-modal': true,'dialog-frame':dialog.frame,'dialog-menu-fold': menuFoldState }"
            v-if="dialog.show" :style="`z-index: ${ZIndex.add()}`">
        <el-row class="dialog-row" :style="{'width':dialog.width }">
            <el-row class="dialog-row-from">
                <el-row class="dialog-row-head">
                    <el-row class="dialog-row-head-title">
                        {{ dialog.title }}
                    </el-row>
                    <div class="flex-grow"/>
                    <el-row class="dialog-row-head-close" @click="close">
                        <el-icon style="margin: auto">
                            <Close/>
                        </el-icon>
                    </el-row>
                </el-row>
                <div class="dialog-row-content" v-if="!dialog.frame">
                    <el-table :data="dialog.data.list" height="100%"
                              border v-loading="dialog.load">
                        <slot name="dialog-table-column"></slot>
                        <template #append>
                            <el-row class="page">
                                <el-pagination
                                    v-model:current-page="dialog.data.current"
                                    v-model:page-size="dialog.data.size"
                                    :page-sizes="[15, 30, 50]"
                                    :small="false"
                                    :background="true"
                                    layout="total, sizes, prev, pager, next, jumper"
                                    :total="dialog.data.total"
                                    @size-change="sizeChange"
                                    @current-change="currentChange"
                                />
                            </el-row>
                        </template>
                    </el-table>
                </div>
                <slot v-else></slot>
                <el-row class="dialog-row-foot">
                    <slot name="table-dialog-btn"></slot>
                </el-row>
            </el-row>
        </el-row>
    </el-row>
</template>

<style lang="scss" scoped>
.dialog-menu-fold {
    left: 63px !important;
    width: calc(100% - 63px) !important;
    transition-property: left, width;
    transition-duration: .4s;
    transition-timing-function: ease;
}

.dialog-frame {
    width: 100% !important;
    height: calc(100vh - 59px);
    left: 0px !important;
}

.dialog-modal {
    width: calc(100% - 200px);
    height: calc(100vh - 59px);
    top: 59px;
    left: 200px;
    position: absolute;
    background-color: rgba(0, 0, 0, 0.5);
    z-index: 10;

    .dialog-row {
        margin: 100px auto auto auto;
    }

    .dialog-row-from {
        width: 100%;
        border-radius: 3px;
        padding: 0 20px;
        --el-dialog-bg-color: var(--el-bg-color);
        background: var(--el-dialog-bg-color);
    }

    .dialog-row-head {
        width: 100%;
        height: 60px;
        line-height: 60px;
    }

    .dialog-row-head-title {
        font-size: 18px;
        font-weight: 549;
    }

    .dialog-row-head-close {
        height: 60px;
        width: 20px;
    }

    .dialog-row-content {
        min-height: auto;
        max-height: calc(100vh / 2);
        overflow-y: auto;
        width: 100%;
    }

    .dialog-row-foot {
        padding: 20px 15px;
        width: 100%;
        display: flex;
        justify-content: end;
    }
}

.flex-grow {
    flex-grow: 1;
}

.dialog-row-head-close:hover {
    cursor: pointer;
}

.page {
    justify-content: center;
    align-items: center;
    height: 60px;
    background: var(--el-dialog-bg-color);
    --el-dialog-bg-color: var(--el-bg-color);
    margin-top: 1px;
    width: 100% !important;
}

:deep(.el-scrollbar__view) {
    width: 100% !important;

    .el-table__append-wrapper {
        position: sticky;
        bottom: 0;
        z-index: 1;
        left: 1px;
        width: calc(100% - 2px);
        border-top: var(--el-table-border);
    }
}

</style>