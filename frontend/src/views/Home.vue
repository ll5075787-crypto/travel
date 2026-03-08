<template>
  <div class="home">
    <el-row :gutter="20">
      <el-col :span="24">
        <div class="banner">
          <h1>发现精彩旅程</h1>
          <p>分享你的旅行故事，探索更多美好目的地</p>
        </div>
      </el-col>
    </el-row>
    <el-divider>热门路线</el-divider>
    <el-row :gutter="20" v-loading="loading">
      <el-col :span="8" v-for="route in routes" :key="route.id">
        <el-card shadow="hover" class="route-card" @click="goToRoute(route.id)">
          <template #header>
            <span>{{ route.name }}</span>
          </template>
          <p class="route-desc">{{ route.description }}</p>
          <el-tag type="info" size="small">{{ route.guides?.length || 0 }} 篇攻略</el-tag>
        </el-card>
      </el-col>
    </el-row>
    <el-divider>最新攻略</el-divider>
    <el-row :gutter="20">
      <el-col :span="24">
        <el-table :data="guides" style="width: 100%" v-loading="loading">
          <el-table-column prop="title" label="攻略标题" />
          <el-table-column prop="routeName" label="所属路线" width="180" />
          <el-table-column prop="createdAt" label="发布时间" width="180">
            <template #default="{ row }">
              {{ formatDate(row.createdAt) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" width="120">
            <template #default="{ row }">
              <el-button type="primary" link @click="goToGuide(row.id)">查看详情</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getRoutes, getGuides } from '../api'

const router = useRouter()
const routes = ref([])
const guides = ref([])
const loading = ref(false)

const loadData = async () => {
  loading.value = true
  try {
    const [rRes, gRes] = await Promise.all([getRoutes(), getGuides()])
    routes.value = rRes.data
    guides.value = gRes.data.slice(0, 6)
  } finally {
    loading.value = false
  }
}

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleString('zh-CN')
}

const goToRoute = (id) => router.push(`/routes?id=${id}`)
const goToGuide = (id) => router.push(`/guide/${id}`)

onMounted(loadData)
</script>

<style scoped>
.banner {
  text-align: center;
  padding: 60px 20px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 12px;
  color: #fff;
  margin-bottom: 24px;
}

.banner h1 {
  font-size: 36px;
  margin-bottom: 12px;
}

.banner p {
  font-size: 16px;
  opacity: 0.9;
}

.route-card {
  cursor: pointer;
  margin-bottom: 20px;
}

.route-card:hover {
  transform: translateY(-4px);
  transition: transform 0.3s;
}

.route-desc {
  color: #666;
  font-size: 14px;
  margin-bottom: 12px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}
</style>
