<script setup>
import { ref, onMounted} from 'vue'
import apiClient from '@/services/api'

const items = ref([])
const loading = ref(false)
const error = ref(null)

const fetchItems = async () => {
  loading.value = true
  error.value = null
  try {
    const response = await apiClient.get('/cart')
    items.value = response.data
    console.log('Loaded cart items:', items.value)
  } catch (err) {
    error.value = 'Failed to load items in cart'
    console.error('Error fetching cart:', err)
  } finally {
    loading.value = false
  }
}

const removeItem = async (id) => {
  if (confirm('Remove this item from cart?')) {
    try {
      await apiClient.delete(`/cart/${id}`)
      await fetchItems()
    } catch (err) {
      console.error('Error removing item:', err)
      error.value = 'Failed to remove item'
    }
  }
}

onMounted(() => {
  fetchItems()
})

</script>

<template>
  <div class="items-container">
    <h1>Shopping Cart</h1>
    <div v-if="error" class="error">{{ error }}</div>

    <div v-if="loading">Loading items...</div>
    <div v-else-if="items.length > 0">
      <table>
        <thead>
        <tr>
          <th>ID</th>
          <th>Name</th>
          <th>Description</th>
          <th>Price</th>
          <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <tr v-for="item in items" :key="item.id">
          <td>{{ item.id }}</td>
          <td>{{ item.name }}</td>
          <td>{{ item.description }}</td>
          <td>€{{ item.price?.toFixed(2) }}</td>
          <td>
            <button @click="removeItem(item.id)">Remove</button>
          </td>
        </tr>
        </tbody>
      </table>
    </div>
    <p v-else>No items in cart.</p>
  </div>
</template>

<style scoped>

</style>