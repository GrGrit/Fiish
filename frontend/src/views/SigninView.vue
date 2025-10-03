<script setup>
import {ref, onMounted} from 'vue';
import apiClient from '@/services/api'

const newCustomer = ref({
  name: '',
  password: ''
})

</script>



<template>
  <div>
    <h2>
      Signin Form
    </h2>

    <form action="">
      <input v-model="newCustomer.name" type="text" placeholder="name" required>
      <input v-model="newCustomer.password" type="text" placeholder="password" required>
      <button type="submit">Signin</button>
    </form>
  </div>
</template>