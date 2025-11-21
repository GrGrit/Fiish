<script setup>
import {ref, onMounted} from 'vue';
import apiClient from '@/services/api'
const shopItem = ref([])
const loading = ref(false)
const error = ref(null)

const fetchShopItems = async () => {
  loading.value = true
  try {
    const response = await apiClient.get('/shop')
    shopItem.value = response.data
  } catch (err) {
    error.value = 'Failed to load books'
    console.error('Error:', err)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchShopItems()
})

const addItemToCart = async (id) => {
  try {
    const token = localStorage.getItem('user-token')
    await apiClient.post(`/cart`,
        { shopItemId: id, quantity: 1 },  // body - AddToCartDto
        {
          headers: {
            'Authorization': `Bearer ${token}`
          }
        }
    )
    alert("Item added to cart!")
  } catch (err) {
    console.error('Error adding to cart:', err)
    alert("Failed to add item to cart")
  }
}

</script>
<template>
  <div class="shop_view">
<h1>Here's my Shop!</h1>
  <div v-if="loading">Loading Shop...</div>
  <table v-else-if="shopItem.length > 0">
    <thead>
    <tr>
      <th>ID</th>
      <th>Name</th>
      <th>Description</th>
      <th>Cost</th>
    </tr>
    </thead>
    <tbody>
    <tr v-for="item in shopItem" :key="item.id">
      <td>{{ item.id }}</td>
      <td>{{ item.name }}</td>
      <td>{{ item.description }}</td>
      <td>{{ item.price }}</td>
      <td>
        <button @click="addItemToCart(item.id)">Add to cart</button>
      </td>
    </tr>
    </tbody>
  </table>
  <p v-else>No books found.</p>
  </div>
</template>