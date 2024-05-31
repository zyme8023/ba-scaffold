<script setup>

</script>
<template>
    <el-result
        icon="warning"
        title="404"
        :sub-title="$t('notFound.title')"
    >
        <template #extra>
            <el-button type="primary" @click="$router.back()">{{ $t('btn.return') }}</el-button>
        </template>
    </el-result>
</template>

<style scoped>

</style>