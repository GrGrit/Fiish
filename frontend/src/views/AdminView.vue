<script setup>
import {ref, onMounted} from 'vue';
import apiClient from '@/services/api'
const shopItems = ref([])
const loading = ref(false)
const error = ref(null)

const fetchShopItems = async () => {
  loading.value = true
  try {
    const response = await apiClient.get('/shop')
    shopItems.value = response.data
  } catch (err) {
    error.value = 'Failed to load Shop Items'
    console.error('Error:', err)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchShopItems()
})

const deleteItem = async (id) => {
  if (confirm('Delete this item?')) {
    await apiClient.delete(`/admin/${id}`)
    await fetchShopItems() // Reload list
  }
}
const newShopItem = ref({
  firstName: '',
  lastName: '',
  organizationId: null
})

const addShopItem = async () => {
  const response = await apiClient.post('/admin', newShopItem.value)
  shopItems.value.push(response.data)  // Add to list
  // Reset form
  Object.assign(newShopItem.value, { name: '', description: '', price: null })
  alert('Shop item added successfully!');
}

</script>
<template>
  <div class="admin_shop_container">
    <h1>Shop management</h1>
    <p>This is where we'll manage items in our shop!</p>
    <form @submit.prevent="addShopItem">
      <input v-model="newShopItem.name" placeholder="Name" required>
      <input v-model="newShopItem.description" placeholder="Description">
      <input v-model.number="newShopItem.price" type="number" step="0.01" placeholder="price">
      <button type="submit">Create Shop Item</button>
    </form>

    <div v-if="loading">Loading items...</div>
    <table v-else-if="shopItems.length > 0">
      <tbody>
      <tr v-for="shopItem in shopItems" :key="shopItem.id">
        <td>{{ shopItem.id }}</td>
        <td>{{ shopItem.name }}</td>
        <td>{{ shopItem.description }}</td>
        <td>{{ shopItem.price }}</td>
        <td>
          <button @click="deleteItem(shopItem.id)">Delete item</button>
        </td>
      </tr>
      </tbody>
    </table>
    <p v-else>No items found.</p>

  </div>
</template>




<style scoped>
.admin_shop_container {
  padding: 20px;
}
</style>