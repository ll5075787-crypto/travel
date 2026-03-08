<template>
  <div class="routes-page">
    <h2>旅游路线</h2>
    <el-row :gutter="20" v-loading="loading">
      <el-col :span="8" v-for="route in routes" :key="route.id">
        <el-card shadow="hover" class="route-card">
          <template #header>
            <span>{{ route.name }}</span>
          </template>
          <p class="route-desc">{{ route.description }}</p>
          <el-button type="primary" @click="viewGuides(route)">查看攻略 ({{ route.guides?.length || 0 }})</el-button>
        </el-card>
      </el-col>
    </el-row>
    <el-dialog v-model="dialogVisible" :title="selectedRoute?.name">
      <el-list v-if="selectedRoute">
        <el-list-item v-for="guide in selectedRoute.guides" :key="guide.id">
          <el-link type="primary" @click="goToGuide(guide.id)">{{ guide.title }}</el-link>
        </el-list-item>
      </el-list>
      <template #footer>
        <el-button @click="dialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getRoutes } from '../api'

const route = useRoute()
const router = useRouter()
const routes = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const selectedRoute = ref(null)

const loadData = async () => {
  loading.value = true
  try {
    const res = await getRoutes()
    routes.value = res.data
    const routeId = route.query.id
    if (routeId) {
      const r = routes.value.find(x => x.id == routeId)
      if (r) viewGuides(r)
    }
  } finally {
    loading.value = false
  }
}

const viewGuides = (r) => {
  selectedRoute.value = r
  dialogVisible.value = true
}

const goToGuide = (id) => {
  dialogVisible.value = false
  router.push(`/guide/${id}`)
}

onMounted(loadData)
</script>

<style scoped>
.route-card {
  margin-bottom: 20px;
}

.route-desc {
  color: #666;
  font-size: 14px;
  margin-bottom: 12px;
}
</style>
