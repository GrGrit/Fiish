<script setup>
import {ref, onMounted} from 'vue';
import apiClient from '@/services/api'
const books = ref([])
const loading = ref(false)
const error = ref(null)

const fetchBooks = async () => {
  loading.value = true
  try {
    const response = await apiClient.get('/books')
    books.value = response.data
  } catch (err) {
    error.value = 'Failed to load books'
    console.error('Error:', err)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchBooks()
})

const deleteBook = async (id) => {
  if (confirm('Delete this book?')) {
    await apiClient.delete(`/books/${id}`)
    await fetchBooks() // Reload list
  }
}
const newBook = ref({
  firstName: '',
  lastName: '',
  organizationId: null
})

const addBook = async () => {
  const response = await apiClient.post('/books', newBook.value)
  books.value.push(response.data)  // Add to list
  // Reset form
  Object.assign(newBook.value, { firstName: '', lastName: '', organizationId: null })
  alert('Employee added successfully!');
}

</script>
<template>
  <div class="admin_shop_container">
    <h1>Employee Management</h1>
    <p>This is where we'll manage employees!</p>
    <form @submit.prevent="addBook">
      <input v-model="newBook.firstName" placeholder="firstName" required>
      <input v-model="newBook.lastName" placeholder="lastName" required>

      <input v-model.number="newBook.organizationId" type="number" placeholder="orgId">
      <button type="submit">Hire Employee</button>
    </form>

    <div v-if="loading">Loading books...</div>
    <table v-else-if="books.length > 0">
      <thead>
      <tr>
        <th>ID</th>
        <th>Title</th>
        <th>orgId</th>
        <th>Actions</th>
      </tr>
      </thead>
      <tbody>
      <tr v-for="book in books" :key="book.id">
        <td>{{ book.id }}</td>
        <td>{{ book.firstName }}</td>
        <td>{{ book.organizationId }}</td>
        <td>
          <button @click="deleteBook(book.id)">Fire Employee</button>
        </td>
      </tr>
      </tbody>
    </table>
    <p v-else>No books found.</p>

  </div>
</template>




<style scoped>
.admin_shop_container {
  padding: 20px;
}
</style>