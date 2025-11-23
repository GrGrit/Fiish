<script setup>
import { ref, onMounted, computed, watch } from 'vue';
import apiClient from '@/services/api';
import PriceFilter from '@/components/PriceFilter.vue';

// SHOP DATA
const shopItem = ref([]);
const error = ref(null);
const sortOption = ref("price_asc");
const rangeError = ref("");
const categories = ref([]);
const selectedCategories = ref([]);
const reviewAvg = ref({});
const reviewCount = ref({});

// 1 review, 2 reviews
const formatReviewLabel = (count) => {
  return count === 1 ? "review" : "reviews";
};

const priceRange = ref({ min: 0, max: 500 });

// LOGIN CHECK
const token = localStorage.getItem("user-token");
const isLoggedIn = ref(!!token);

// REVIEW STATE (same as ShoppingCartView)
const reviewText = ref({});
const reviewRating = ref({});
const showReviewForm = ref({});
const reviewMessage = ref(null);

// Load categories
const fetchCategories = async () => {
  try {
    const response = await apiClient.get('/categories');
    categories.value = response.data;
  } catch (err) {
    console.error("Failed to load categories", err);
  }
};

// Load shop items
const fetchShopItems = async () => {
  error.value = null;
  try {
    const response = await apiClient.get('/shop', {
      params: {
        minPrice: priceRange.value.min,
        maxPrice: priceRange.value.max,
        categories: selectedCategories.value,
        sort: sortOption.value
      }
    });
    shopItem.value = response.data;

    await fetchReviewStats(shopItem.value);
  } catch (err) {
    error.value = 'Failed to load products';
    console.error(err);
  }
};

const fetchReviewStats = async (items) => {
  for (const item of items) {
    try {
      const avgRes = await apiClient.get(`reviews/Avg/${item.id}`);
      const countRes = await apiClient.get(`reviews/Amount/${item.id}`);

      reviewAvg.value[item.id] = avgRes.data;
      reviewCount.value[item.id] = countRes.data;

    } catch (err) {
      console.error("Failed to load review stats for", item.id, err);
      reviewAvg.value[item.id] = 0;
      reviewCount.value[item.id] = 0;
    }
  }
};

onMounted(() => {
  fetchShopItems();
  fetchCategories();
});

// PRICE RANGE UPDATE
const onRangeUpdate = (range) => {
  if (range.max < range.min) {
    rangeError.value = "Invalid price range: max price cannot be smaller than min price.";
    return;
  }
  rangeError.value = "";
  priceRange.value = range;
  fetchShopItems();
};

// ADD TO CART
const addItemToCart = async (id) => {
  try {
    const token = localStorage.getItem('user-token');
    await apiClient.post(
        `/cart`,
        { shopItemId: id, quantity: 1 },
        { headers: { Authorization: `Bearer ${token}` } }
    );
    alert("Item added to cart!");
  } catch (err) {
    console.error('Error adding to cart:', err);
    alert("Failed to add item to cart");
  }
};

// TOGGLE REVIEW FORM
const toggleReviewForm = (itemId) => {
  showReviewForm.value[itemId] = !showReviewForm.value[itemId];
  reviewMessage.value = null;
};

// SUBMIT REVIEW
const submitReview = async (item) => {
  try {
    reviewMessage.value = null;

    const token = localStorage.getItem('user-token');
    const tokenData = JSON.parse(atob(token.split('.')[1]));
    const username = tokenData.sub;

    await apiClient.post(
        '/reviews',
        {
          customerName: username,
          shopItemId: item.id, // IMPORTANT
          rating: Number(reviewRating.value[item.id] || 0),
          comment: reviewText.value[item.id] || ''
        },
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }

    );

    reviewMessage.value = `Review saved for "${item.name}".`;
    showReviewForm.value[item.id] = false;

    alert(`Review successfully added for "${item.name}"!`);
    await fetchShopItems();

  } catch (err) {
    console.error('Error submitting review:', err);
    alert('You have already added a review for this product or failed to submit review.');
  }
};
// Listeners
// when categories change → refetch
watch(selectedCategories, () => {
  fetchShopItems();
});

// when sorting changes → refetch
watch(sortOption, () => {
  fetchShopItems();
});

// Filter and sort
const filteredAndSortedItems = computed(() => shopItem.value);
</script>

<template>
  <div class="shop-container">
    <h1 class="title">Here's my Shop!</h1>

    <PriceFilter @update-range="onRangeUpdate" />
    <p v-if="rangeError" class="error">{{ rangeError }}</p>

    <!-- CATEGORY FILTER -->
    <div class="category-filter">
      <h3>Categories</h3>
      <div v-for="cat in categories" :key="cat.id" class="cat-option">
        <label>
          <input type="checkbox" :value="cat.id" v-model="selectedCategories">
          {{ cat.name }}
        </label>
      </div>
    </div>

    <!-- SORTING -->
    <div class="sort-bar">
      <label for="sort-select">Sort by:</label>
      <select id="sort-select" v-model="sortOption">
        <option value="price_asc">Price (Low → High)</option>
        <option value="price_desc">Price (High → Low)</option>
        <option value="name_asc">Name (A → Z)</option>
        <option value="name_desc">Name (Z → A)</option>
      </select>
    </div>

    <!-- LOADING -->


    <!-- PRODUCT GRID -->
    <div v-if="filteredAndSortedItems.length > 0" class="product-grid">
      <div v-for="item in filteredAndSortedItems" :key="item.id" class="product-card">

        <div class="item-image">
          <div class="placeholder-image">📦</div>
        </div>

        <div class="item-details">
          <h3 class="item-name">{{ item.name }}</h3>
          <p class="review-info">
            ⭐ {{ reviewAvg[item.id]?.toFixed(1) || 0 }}
            ({{ reviewCount[item.id] || 0 }} {{ formatReviewLabel(reviewCount[item.id] || 0) }})          </p>
          <p class="item-description">{{ item.description }}</p>
          <p class="item-stock">In Stock</p>



          <!-- REVIEW SECTION -->
          <div v-if="isLoggedIn" class="review-section">
            <button class="review-toggle" @click="toggleReviewForm(item.id)">
              {{ showReviewForm[item.id] ? 'Cancel review' : 'Leave a review' }}
            </button>

            <div v-if="showReviewForm[item.id]" class="review-form">
              <label class="review-label">
                Rating:
                <select v-model="reviewRating[item.id]">
                  <option disabled value="">Choose rating</option>
                  <option v-for="n in 5" :key="n" :value="n">{{ n }}</option>
                </select>
              </label>

              <textarea
                  v-model="reviewText[item.id]"
                  class="review-textarea"
                  placeholder="Write your review..."
              />

              <button
                  @click="submitReview(item)"
                  :disabled="!reviewRating[item.id]"
                  class="review-submit"
              >
                Submit Review
              </button>
            </div>
          </div>

        </div>

        <div class="item-price">
          <span class="price">€{{ item.price.toFixed(2) }}</span>
          <button @click="addItemToCart(item.id)" class="cart-btn">
            Add to Cart
          </button>
        </div>

      </div>
    </div>

    <p v-else>No products found.</p>
  </div>
</template>

<style scoped>
/* Same style as ShoppingCartView */

.shop-container {
  max-width: 1000px;
  margin: 0 auto;
}

.title {
  font-size: 28px;
  margin-bottom: 20px;
}

.product-grid {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.product-card {
  display: grid;
  grid-template-columns: 120px 1fr auto;
  gap: 20px;
  padding: 20px;
  border: 1px solid #006994;
  border-radius: 8px;
  transition: box-shadow 0.2s;
}

.product-card:hover {
  box-shadow: 8px 8px #d1d1d1;
}

.item-image {
  width: 120px;
  height: 120px;
  background: #006994;
  border-radius: 6px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.placeholder-image {
  font-size: 48px;
}

.item-details {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.item-name {
  font-size: 18px;
  font-weight: 500;
}

.item-description {
  font-size: 14px;
}

.item-stock {
  color: #007600;
  font-size: 12px;
  font-weight: 600;
}

.cart-btn {
  border: none;
  background: #045e07;
  color: white;
  padding: 6px 12px;
  border-radius: 4px;
  cursor: pointer;
  width: 100px;
}

.cart-btn:hover {
  background: #45a049;
}

.item-price {
  display: flex;
  align-items: end;
  flex-direction: column;
  padding-top: 4px;
}

.price {
  font-size: 18px;
  font-weight: 700;
  color: #111827;
}

/* REVIEW SECTION (copied from cart page) */
.review-section {
  margin-top: 8px;
}

.review-toggle {
  border: none;
  background: none;
  color: #0066c0;
  font-size: 13px;
  cursor: pointer;
}

.review-toggle:hover {
  color: #c45500;
  text-decoration: underline;
}

.review-form {
  margin-top: 8px;
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.review-textarea {
  width: 100%;
  min-height: 60px;
  padding: 6px;
  font-size: 13px;
}
</style>
