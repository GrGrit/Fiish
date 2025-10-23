<script setup>
import {ref, onMounted, reactive} from 'vue';
import apiClient from "@/services/api.js";
import { useRouter } from 'vue-router'

const router = useRouter()

const customer = reactive({
  username: '',
  password: ''
})

const profile = reactive({
  name: '',
  userId: ''
})

const fetchNameAndId = async () => {
  if (localStorage.getItem('user-token') != null) {
    const response = await apiClient.get("/me", localStorage.getItem('user-token'))
    profile.name = response.data.username
    profile.userId = response.data.id
  }
}

onMounted(() => {
  fetchNameAndId()
})


const login = async () => {
  try {
    console.log(customer.username)
    const response = await apiClient.post("/public/login", customer)
    const token = response.data.token
    localStorage.setItem('user-token', token)
    apiClient.defaults.headers.common['Authorization'] = "Bearer " + token
    alert("Logged in")
    router.push('/')
  } catch (err) {
    if (err.response) {
      alert(`Failed signin: ${err.response.data}`)
    } else {
      alert(`Failed signin: ${err.message}`)
    }
  }
}

</script>

<template>
<div>
  <h2>Login</h2>
  <form @submit.prevent="login">
    <input v-model="customer.username" type="text" placeholder="username" required>
    <input v-model="customer.password" type="text" placeholder="password" required>
    <button type="submit">Login</button>
  </form>
  <div>
    <p>Dont have an account?</p>
    <p>Sign in here <router-link to="/signin">Create account</router-link></p>
  </div>
  <div v-if="profile != null">
    <p>
      {{profile.name}}
      {{profile.userId}}
    </p>
  </div>
</div>

</template>

<style>

</style>