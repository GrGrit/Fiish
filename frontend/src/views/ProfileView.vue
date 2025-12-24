<script setup>
import { ref, onMounted } from 'vue'
import apiClient from '@/services/api'

const profile = ref(null)
const orders = ref([])
const loading = ref(false)
const error = ref(null)
const isLoggedIn = ref(false)
const expandedOrderId = ref(null)

const fetchProfile = async () => {
  try {
    const response = await apiClient.get('/me')
    profile.value = response.data
    await fetchOrders(profile.value.username)
  } catch (err) {
    error.value = 'Failed to load profile'
    console.error(err)
  }
}

const fetchOrders = async (username) => {
  const token = localStorage.getItem('user-token')
  if (!token) {
    isLoggedIn.value = false
    return
  }
  loading.value = true
  try {
    const response = await apiClient.get(`/order/customer/${username}`)
    orders.value = response.data
  } catch (err) {
    error.value = 'Failed to load orders'
    console.error(err)
  } finally {
    loading.value = false
  }
}

const toggleOrder = async (orderId) => {
  if (expandedOrderId.value === orderId) {
    expandedOrderId.value = null
    return
  }

  expandedOrderId.value = orderId

  const order = orders.value.find(o => o.id === orderId)
  if (!order.items) {
    const res = await apiClient.get(`/order/${orderId}`)
    order.items = res.data.items
  }
}

onMounted(() => {
  fetchProfile()
})
</script>

<template>
  <div class="profile_container">
    <h1>My Profile</h1>

    <div v-if="profile">
      <div class="profile-info">
        <p><strong>Username:</strong> {{ profile.username }}</p>
      </div>

      <h2>Order History</h2>

      <div
          v-for="order in orders"
          :key="order.id"
          class="order_card"
      >
        <div class="order_summary" @click="toggleOrder(order.id)">
          <div>
            <h3>Order #{{ order.id }}</h3>
            <p><strong>Date:</strong> {{ new Date(order.timestamp).toLocaleString() }}</p>
            <p><strong>Total:</strong> {{ order.price }} €</p>
            <p v-if="order.couponId">
              <strong>Coupon:</strong> {{ order.couponId }}
            </p>
          </div>

          <div class="expand_hint">
            {{ expandedOrderId === order.id ? '▲ Hide items' : '▼ Show items' }}
          </div>
        </div>

        <table v-if="expandedOrderId === order.id">
          <thead>
          <tr>
            <th>Product</th>
            <th>Category</th>
            <th>Unit</th>
            <th>Qty</th>
            <th>Subtotal</th>
          </tr>
          </thead>
          <tbody>
          <tr v-for="item in order.items" :key="item.id">
            <td>{{ item.productName }}</td>
            <td>{{ item.productCategory }}</td>
            <td>{{ item.unitPrice }} €</td>
            <td>{{ item.quantity }}</td>
            <td>{{ (item.unitPrice * item.quantity).toFixed(2) }} €</td>
          </tr>
          <tr class="order-total-row">
            <td colspan="4"><strong>Total</strong></td>
            <td><strong>{{ order.price.toFixed(2) }} €</strong></td>
          </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<style scoped>
.profile_container {
  max-width: 900px;
  margin: auto;
}

.order_summary {
  cursor: pointer;
}

.order_card {
  margin-bottom: 30px;
  padding: 16px;
  border: 1px solid #ddd;
  border-radius: 6px;
}

.login-required {
  text-align: center;
  padding: 60px 20px;
}

table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 10px;
}

th, td {
  padding: 8px 12px;
  border: 1px solid #ddd;
  text-align: left;
}
</style>
