<script setup>
import { ref, onMounted, computed } from 'vue';
import apiClient from '@/services/api';
import PriceFilter from '@/components/PriceFilter.vue';

const shopItem = ref([]);
const loading = ref(false);
const error = ref(null);
const sortOption = ref("price_asc");
const rangeError = ref("");
const categories = ref([]);
const selectedCategories = ref([]); // checkbox list

const fetchCategories = async () => {
  try {
    const response = await apiClient.get('/categories');
    categories.value = response.data;
  } catch (err) {
    console.error("Failed to load categories", err);
  }
};


// Current price range (default)
const priceRange = ref({ min: 0, max: 500 });

// Fetch items with optional price range
const fetchShopItems = async () => {
  loading.value = true;
  try {
    const response = await apiClient.get('/shop', {
      params: {
        minPrice: priceRange.value.min,
        maxPrice: priceRange.value.max
      }
    });
    shopItem.value = response.data;
  } catch (err) {
    error.value = 'Failed to load products';
    console.error('Error:', err);
  } finally {
    loading.value = false;
  }
};

onMounted(() => {
  fetchShopItems();
  fetchCategories();
});

const onRangeUpdate = (range) => {
  if (range.max < range.min) {
    rangeError.value = "Invalid price range: max price cannot be smaller than min price.";
    return;
  }

  // Valid range → clear error
  rangeError.value = "";
  priceRange.value = range;

  fetchShopItems();

};

// Add to cart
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
    console.error('Error adding to cart:', err);
    alert("Failed to add item to cart");
  }
};

// Sorting logic (after filtering)
const filteredAndSortedItems = computed(() => {
  let items = [...shopItem.value];

  // CATEGORY FILTER
  if (selectedCategories.value.length > 0) {
    items = items.filter(item =>
        selectedCategories.value.includes(item.category_id)
    );
  }

  // SORTING
  switch (sortOption.value) {
    case "name_asc":
      return items.sort((a, b) => a.name.localeCompare(b.name));
    case "name_desc":
      return items.sort((a, b) => b.name.localeCompare(a.name));
    case "price_desc":
      return items.sort((a, b) => b.price - a.price);
    case "price_asc":
    default:
      return items.sort((a, b) => a.price - b.price);
  }
});
</script>

<template>
  <div class="shop_view">
    <h1>Here's my Shop!</h1>

    <!-- FILTER SIDEBAR -->
    <PriceFilter @update-range="onRangeUpdate" />
    <p v-if="rangeError" class="The maximum price must be higher than the minimum">{{ rangeError }}</p>
    <div class="category-filter">
      <h3>Categories</h3>

      <div v-for="cat in categories" :key="cat.id" class="cat-option">
        <label>
          <input
              type="checkbox"
              :value="cat.id"
              v-model="selectedCategories"
          >
          {{ cat.name }}
        </label>
      </div>
    </div>
    <!-- Sorting Bar -->
    <div class="sort-bar">
      <label>Sort by:</label>
      <select v-model="sortOption">
        <option value="price_asc">Price (Low → High)</option>
        <option value="price_desc">Price (High → Low)</option>
        <option value="name_asc">Name (A → Z)</option>
        <option value="name_desc">Name (Z → A)</option>
      </select>
    </div>

    <!-- Loading -->
    <div v-if="loading">Loading Shop...</div>

    <!-- Table -->
    <table v-else-if="filteredAndSortedItems.length > 0" class="shop-table">
      <thead>
      <tr>

        <th>Name</th>
        <th>Description</th>
        <th>Cost</th>
        <th></th>
      </tr>
      </thead>

      <tbody>
      <tr v-for="item in filteredAndSortedItems" :key="item.id">

        <td>{{ item.name }}</td>
        <td>{{ item.description }}</td>
        <td>{{ item.price }} €</td>
        <td>
          <button @click="addItemToCart(item.id)">Add to cart</button>
        </td>
      </tr>
      </tbody>
    </table>

    <p v-else>No products found.</p>
  </div>
</template>

<style scoped>
.shop_view {
  padding: 20px;
  max-width: 900px;
  margin: auto;
}
.category-filter {
  margin: 20px 0;
  padding: 10px;
  border: 1px solid #ddd;
  background: #fafafa;
  border-radius: 6px;
}

.cat-option {
  margin-bottom: 6px;
}

.sort-bar {
  margin: 10px 0 20px;
  display: flex;
  align-items: center;
  gap: 10px;
}

.shop-table {
  width: 100%;
  border-collapse: collapse;
}

.shop-table th, .shop-table td {
  padding: 12px;
  border-bottom: 1px solid #ddd;
}

.shop-table tr:hover {
  background: #f8f8f8;
}

button {
  padding: 6px 12px;
  border: none;
  background: #4caf50;
  color: white;
  cursor: pointer;
  border-radius: 4px;
}

button:hover {
  background: #45a049;
}
</style>
