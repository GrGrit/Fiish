<script setup>

import {ref, onMounted} from 'vue';
import apiClient from '@/services/api'
const items = ref([])
const loading = ref(false)
const error = ref(null)

const fetchItems = async () => {
  loading.value = true
  try {
    const response = await apiClient.get('/items')
    console.log(response)
    items.value = response.data
    console.log(response.data)
    console.log('Loaded items:', items.value)
  } catch (err) {
    error.value = 'Failed to load items in cart'
    console.error('Error:', err)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchItems()
})

const removeItem = async (id) => {
  console.log('Removing item with ID:', id)
  console.log(id)
  if (confirm('Remove this item from cart?')) {
    await apiClient.delete(`/items/${id}`)
    await fetchItems() // Reload list
  }
}

const newItem = ref({
  itemId: null,
  itemName: '',
  itemDescription: '',
  itemPrice: null
})

const addItem = async () => {
  error.value = null

  if (!newItem.value.itemName || !newItem.value.itemDescription || !newItem.value.itemPrice) {
    error.value = 'Please fill all fields'
    return
  }

  try {
    await apiClient.post('/items', newItem.value)
    await fetchItems()
    newItem.value = { itemName: '', itemDescription: '', itemPrice: null }
  } catch (err) {
    error.value = `Failed to add item: ${err.response?.data?.message || err.message}`
    console.error('Full error:', err)
  }
}

</script>

<template>
<div class="items-container">
  <h1>Shopping Cart</h1>
  <div v-if="error" class="error">{{ error }}</div>

  <h2>Add new item</h2>
  <form @submit.prevent="addItem">
    <input v-model="newItem.itemName" placeholder="name" required>
    <input v-model="newItem.itemDescription" placeholder="description" required>
    <input v-model.number="newItem.itemPrice" type="number" step="0.01" placeholder="price" required>
    <button type="submit">Add item</button>
  </form>

  <h2>My items:</h2>
  <div v-if="loading">Loading items...</div>
  <table v-else-if="items.length > 0">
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
    <tr v-for="item in items" :key="item.itemId">
      <td>{{ item.itemId }}</td>
      <td>{{ item.itemName }}</td>
      <td>{{ item.itemDescription }}</td>
      <td>{{item.itemPrice?.toFixed(2)}}</td>
      <td>
        <button @click="removeItem(item.itemId)">Remove item</button>
      </td>
    </tr>
    </tbody>
  </table>
  <p v-else>No items in cart.</p>

</div>
</template>

<style scoped>

</style>