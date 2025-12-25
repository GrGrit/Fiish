<script setup>
import {ref, onMounted} from 'vue';
import apiClient from '@/services/api'
import ShopItemCard from "@/components/ShopItemCard.vue";
const shopItems = ref([])
const loading = ref(false)
const error = ref(null)
const categories = ref([])
const reviewAvg = ref({})
const reviewCount = ref({})

const fetchShopItems = async () => {
  loading.value = true
  try {
    const response = await apiClient.get('/shop')
    shopItems.value = response.data
    await fetchReviewStats(shopItems.value)
  } catch (err) {
    error.value = 'Failed to load Shop Items'
    console.error('Error:', err)
  } finally {
    loading.value = false
  }
}

const fetchReviewStats = async (items) => {
  for (const item of items) {
    try {
      const avgRes = await apiClient.get(`reviews/${item.id}/Avg`)
      const countRes = await apiClient.get(`reviews/${item.id}/Amount`)

      reviewAvg.value[item.id] = avgRes.data
      reviewCount.value[item.id] = countRes.data
    } catch {
      reviewAvg.value[item.id] = 0
      reviewCount.value[item.id] = 0
    }
  }
}

onMounted(() => {
  fetchShopItems()
  fetchCategories()

})

const deleteItem = async (id) => {
  if (confirm('Delete this item?')) {
    await apiClient.delete(`/admin/${id}`)
    await fetchShopItems() // Reload list
  }
}
const newShopItem = ref({
  name: '',
  description: '',
  price: null,
  categoryId: null
})

const addShopItem = async () => {
  const response = await apiClient.post('/admin', newShopItem.value)
  shopItems.value.push(response.data)  // Add to list
  // Reset form
  Object.assign(newShopItem.value, { name: '', description: '', price: null, categoryId: null })
  alert('Shop item added successfully!');
}

const category = ref({
  name: '',
})

const fetchCategories = async () => {
  try {
    const response = await apiClient.get('/categories')
    categories.value = response.data
  } catch (err) {
    console.error('Failed to load categories', err)
  }
}

const addCategory = async () => {
  const response = await apiClient.post('categories', category.value)
  categories.value.push(response.data)  // Add to list
  // Reset form
  Object.assign(category.value, {name: ''})
  alert('Category added successfully!');
}

const coupon = ref({
  code: '',
  discount: null
})

const addCoupon = async () => {
  try {
    await apiClient.post('/coupons/add', coupon.value)
    alert('Coupon added successfully!');
    Object.assign(coupon.value, {code: '', discount: null})
  } catch (err) {
    console.error('Failed to add coupon', err)
    alert('Failed to add coupon')
  }
}

</script>
<template>
  <div class="page-container">
    <div class="page-card">
    <h1>Shop management</h1>
    <p>This is where we'll manage items in our shop!</p>
    <form @submit.prevent="addCategory">
      <input v-model="category.name" placeholder="Name" required>
      <button type="submit">Create new category!</button>
    </form>
    <form @submit.prevent="addShopItem">
      <input v-model="newShopItem.name" placeholder="Name" required>
      <input v-model="newShopItem.description" placeholder="Description">
      <input v-model.number="newShopItem.price" type="number" step="0.01" placeholder="price">
      <select v-model.number="newShopItem.categoryId" required >
        <option disabled :value="null">Select category</option>
        <option v-for="cat in categories" :key="cat.id" :value="cat.id">
          {{ cat.name }}
        </option>
      </select>
      <button type="submit">Create Shop Item</button>
    </form>
    <form @submit.prevent="addCoupon">
      <input type="text" v-model="coupon.code" placeholder="Enter coupon code" class="coupon-input" />
      <input type="number" v-model.number="coupon.discount" step="0.01" min="0" max="1" placeholder="Enter discount" class="discount-input" />
      <button type="submit" class="add-coupon-btn">Add Coupon</button>
    </form>

    <div v-if="shopItems.length > 0" class="product-grid">
      <ShopItemCard
          v-for="item in shopItems"
          :key="item.id"
          :item="item"
          :review-avg="reviewAvg[item.id]"
          :review-count="reviewCount[item.id]"
          :show-reviews="true"
          :is-logged-in="false"
      >
        <template #actions>
          <button @click="deleteItem(item.id)">Delete</button>
        </template>
      </ShopItemCard>
    </div>
    <p v-else>No items found.</p>
    </div>
  </div>
</template>

<style scoped>
table {
  width: 100%;
  border-collapse: collapse;
}
th, td {
  padding: 8px 12px;
  border: 1px solid #ddd;
  text-align: left;
}
</style>