<template>
  <div class="guide-detail">
    <div v-loading="loading">
      <el-page-header @back="$router.back()" title="返回" />
      <el-card v-if="guide" class="guide-card">
        <template #header>
          <h2>{{ guide.title }}</h2>
          <el-tag type="info">{{ guide.routeName }}</el-tag>
          <span class="guide-date">{{ formatDate(guide.createdAt) }}</span>
        </template>
        <div class="guide-content" v-html="guide.content?.replace(/\n/g, '<br>')"></div>
      </el-card>

      <el-card class="comments-card">
        <template #header>
          <span>评论交流区</span>
        </template>
        <div class="comment-form">
          <el-input v-model="commentForm.author" placeholder="昵称" style="width: 200px; margin-right: 12px" />
          <el-input v-model="commentForm.content" placeholder="写下你的评论..." type="textarea" :rows="3" style="margin-bottom: 12px" />
          <el-button type="primary" @click="submitComment">发表评论</el-button>
        </div>
        <el-divider />
        <div class="comment-list">
          <div v-for="c in comments" :key="c.id" class="comment-item">
            <div class="comment-author">{{ c.author }}</div>
            <div class="comment-content">{{ c.content }}</div>
            <div class="comment-date">{{ formatDate(c.createdAt) }}</div>
          </div>
          <el-empty v-if="comments.length === 0 && !loading" description="暂无评论，快来抢沙发" />
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute } from 'vue-router'
import { getGuideById, createComment } from '../api'

const route = useRoute()
const guide = ref(null)
const comments = ref([])
const loading = ref(false)
const commentForm = ref({ author: '', content: '' })

const loadGuide = async () => {
  const id = route.params.id
  if (!id) return
  loading.value = true
  try {
    const res = await getGuideById(id)
    guide.value = res.data
    comments.value = res.data.comments || []
  } finally {
    loading.value = false
  }
}

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleString('zh-CN')
}

const submitComment = async () => {
  if (!commentForm.value.author || !commentForm.value.content) {
    return
  }
  try {
    await createComment({
      guideId: Number(guide.value.id),
      author: commentForm.value.author,
      content: commentForm.value.content
    })
    commentForm.value = { author: '', content: '' }
    await loadGuide()
  } catch (e) {
    console.error(e)
  }
}

onMounted(loadGuide)
watch(() => route.params.id, loadGuide)
</script>

<style scoped>
.guide-card {
  margin-top: 20px;
}

.guide-date {
  color: #999;
  font-size: 14px;
  margin-left: 12px;
}

.guide-content {
  line-height: 1.8;
  font-size: 16px;
}

.comments-card {
  margin-top: 24px;
}

.comment-form {
  margin-bottom: 20px;
}

.comment-item {
  padding: 16px;
  border-bottom: 1px solid #eee;
}

.comment-item:last-child {
  border-bottom: none;
}

.comment-author {
  font-weight: bold;
  color: #409EFF;
  margin-bottom: 8px;
}

.comment-content {
  color: #333;
  margin-bottom: 4px;
}

.comment-date {
  font-size: 12px;
  color: #999;
}
</style>
