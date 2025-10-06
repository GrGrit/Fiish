<script setup>
import {ref, onMounted} from 'vue';
import apiClient from '@/services/api'

const customers = ref([])
const error = ref(null)
const loading = ref(false)

const fetchCustomers = async () => {
  loading.value = true
  try {
    const response = await apiClient.get('/signin')
    customers.value = response.data
  } catch (err) {
    error.value = 'Failed to load Shop Items'
    console.error('Error:', err)
  } finally {
    loading.value = false
  }
}

onMounted( () => {
  fetchCustomers()
})

const newCustomer = ref({
  name: '',
  password: ''
})

const addCustomer = async () => {
  console.log(newCustomer.value.password)
  const response = await apiClient.post('/signin', newCustomer.value)
  customers.value.push(response.data)

  Object.assign(newCustomer.value, {name: '', password: ''})
  alert("SIGNED IN!!!!")
}

</script>



<template>
  <div>
    <div>
      <h2>
        Signin Form
      </h2>

      <form @submit.prevent="addCustomer">
        <input v-model="newCustomer.name" type="text" placeholder="name" required>
        <input v-model="newCustomer.password" type="text" placeholder="password" required>
        <button type="submit">Signin</button>
      </form>
    </div>
    <div>
      <table v-if="customers.length >= 1">
        <tbody>
        <tr v-for="customer in customers" :key="customer.id">
          <td>{{customer.name}}</td>
        </tr>
        </tbody>
      </table>
      <p v-else>No customers :/</p>
    </div>
  </div>
</template>