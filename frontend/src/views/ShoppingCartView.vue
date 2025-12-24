<script setup>
import {ref, onMounted, computed} from 'vue'
import apiClient from '@/services/api'
import ShopItemCard from "@/components/ShopItemCard.vue";

const items = ref([])
const loading = ref(false)
const error = ref(null)
const isLoggedIn = ref(true)
const reviewAvg = ref({});
const reviewCount = ref({});
const buying = ref(false)

const couponCode = ref('')

// 1 review, 2 reviews
const formatReviewLabel = (count) => {
  return count === 1 ? "review" : "reviews";
};

// NEW: state for reviews
const reviewText = ref({})      // { [itemId]: 'text' }
const reviewRating = ref({})    // { [itemId]: 1-5 }
const showReviewForm = ref({})  // { [itemId]: true/false }
const reviewMessage = ref(null)

const fetchItems = async () => {
  const token = localStorage.getItem('user-token')
  if (!token) {
    isLoggedIn.value = false
    return
  }
  loading.value = true
  error.value = null
  try {
    const response = await apiClient.get('cart')
    items.value = response.data
    console.log('Loaded cart items:', items.value)
    await fetchReviewStats(items.value);
  } catch (err) {
    if (err.response?.status === 401) {
      isLoggedIn.value = false
    } else {
      error.value = 'Failed to load cart'
    }
  }finally {
    loading.value = false
  }
}

const clearCart = async () => {
  if (confirm('Are you sure you want to clear your entire cart?')) {
    try {
      await apiClient.delete('cart')
      await fetchItems()
    } catch (err) {
      console.error('Error clearing cart:', err)
      error.value = 'Failed to clear cart'
    }
  }
}

const removeItem = async (id) => {
  if (confirm('Remove this item from cart?')) {
    try {
      await apiClient.delete(`cart/${id}`)
      await fetchItems()
    } catch (err) {
      console.error('Error removing item:', err)
      error.value = 'Failed to remove item'
    }
  }
}

const subtotal = computed(() => {
  return items.value.reduce((sum, item) => sum + (item.price || 0), 0)
})

const toggleReviewForm = (itemId) => {
  showReviewForm.value[itemId] = !showReviewForm.value[itemId]
  reviewMessage.value = null
}

const submitReview = async (item) => {
  try {
    reviewMessage.value = null
    const token = localStorage.getItem('user-token')
    const tokenData = JSON.parse(atob(token.split('.')[1]))
    const username = tokenData.sub

    await apiClient.post(
        '/reviews',
        {
          customerName: username,
          shopItemId: item.shopItemId,
          rating: Number(reviewRating.value[item.id] || 0),
          comment: reviewText.value[item.id] || ''
        },
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }

    )

    reviewMessage.value = `Review saved for "${item.name}".`
    showReviewForm.value[item.id] = false

    alert(`Review successfully added for "${item.name}"!`)
    await fetchReviewStats([item]);

  } catch (err) {
    console.error('Error submitting review:', err)

    alert('You have already added a review for this product or failed to submit review. ')
  }
}

const fetchReviewStats = async (items) => {
  for (const item of items) {
    try {
      const shopItemId = item.shopItemId

      const avgRes = await apiClient.get(`reviews/Avg/${shopItemId}`)
      const countRes = await apiClient.get(`reviews/Amount/${shopItemId}`)

      reviewAvg.value[shopItemId] = avgRes.data
      reviewCount.value[shopItemId] = countRes.data

    } catch (err) {
      console.error("Failed to load review stats for", item.id, err);
      reviewAvg.value[item.id] = 0;
      reviewCount.value[item.id] = 0;
    }
  }
};

const buyNow = async () => {
  if (items.value.length === 0) {
    alert('Your cart is empty')
    return
  }

  if (!confirm('Place order now?')) return

  buying.value = true
  try {
    const response = await apiClient.post('/order', {
      couponId: couponCode.value ? null : null
      // shits broken idk fix later
    })

    alert(`Order #${response.data.id} placed successfully!`)

    items.value = []
    couponCode.value = ''

  } catch (err) {
    console.error('Order failed', err)
    alert('Failed to place order')
  } finally {
    buying.value = false
  }
}

const applyCoupon = async () => {
  try {
    await apiClient.get(`/coupons/${couponCode.value}`);
    alert('Coupon applied successfully')
    couponCode.value = ''
  } catch (err) {
    alert('Failed to apply coupon')
    console.error("adding coupon failed", err)
    couponCode.value = ''
  }
}

onMounted(() => {
  fetchItems()
})
</script>

<template>
  <div class="cart-container">
    <div class="cart-main">

      <div class="cart-header">
        <h1>Shopping Cart</h1>
        <span
            v-if="isLoggedIn"
            class="item-count"
        >
          {{ items.length }} item{{ items.length !== 1 ? 's' : '' }}
        </span>
      </div>

      <div v-if="error" class="error-message">
        {{ error }}
      </div>

      <div v-if="!isLoggedIn" class="login-required">
        <h2>Ostukorvi kasutamiseks logige sisse</h2>
        <router-link to="/login" class="login-btn">
          Logi sisse
        </router-link>
      </div>

      <div v-else-if="loading" class="loading">
        <h1>Loading your cart</h1>
      </div>

      <div v-else-if="items.length > 0">

        <div class="cart-items">
          <ShopItemCard
              v-for="item in items"
              :key="item.id"
              :item="item"
              :review-avg="reviewAvg[item.shopItemId]"
              :review-count="reviewCount[item.shopItemId]"
              :is-logged-in="isLoggedIn"
              @submit-review="submitReview"
          >
            <template #actions>
              <button @click="removeItem(item.id)" class="remove-btn">Remove from cart</button>
            </template>
          </ShopItemCard>
        </div>

        <form @submit.prevent="applyCoupon">
          <input
              type="text"
              v-model="couponCode"
              placeholder="Enter coupon code"
              class="coupon-input"
          />
          <button type="submit" class="apply-coupon-btn">
            Apply Coupon
          </button>
        </form>

        <div class="cart-footer">
          <button @click="clearCart" class="clear-cart-btn">
            Clear Cart
          </button>
          <div class="total-amount">
            Total: €{{ subtotal.toFixed(2) }}
          </div>
          <button
              @click="buyNow"
              :disabled="buying"
              class="buy-btn"
          >
            {{ buying ? 'Placing order...' : 'Order now' }}
          </button>
        </div>
      </div>

      <div v-else class="empty-cart">
        <div class="empty-icon">🎣</div>
        <h2>Your Fiish shopping cart is empty</h2>
        <p>Add items to get started!</p>
      </div>

    </div>
  </div>
</template>


<style scoped>


.buy-btn {
  background: #006994;
  color: white;
  border: none;
  padding: 10px 20px;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
  font-weight: 600;
}

.buy-btn:disabled {
  background: #9ca3af;
  cursor: not-allowed;
}

body {
  padding-top: 80px; /* enough space for navbar */
}

.cart-container {
  max-width: 1000px;
  margin: 0 auto;
}

.cart-main {
  background: #ffffff;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.cart-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #006994;
}

.cart-header h1 {
  font-size: 28px;
  font-weight: 400;
  color: #111827;
}

.item-count {
  color: #2a2a2a;
  font-size: 28px;
}

.cart-items {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.remove-btn {
  border: none;
  background: none;
  color: #0066c0;
  font-size: 13px;
  cursor: pointer;
  padding: 0;
  width: fit-content;
  text-align: left;
}

.remove-btn:hover {
  color: #c45500;
  text-decoration: underline;
}


.total-amount {
  font-size: 18px;
  font-weight: 900;
  color: #b12704;
  text-align: right;
}

.cart-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 20px;
  padding-top: 16px;
  border-top: 1px solid #e5e7eb;
}

.clear-cart-btn {
  background: none;
  border: 1px solid #dc2626;
  color: #dc2626;
  padding: 8px 16px;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
}

.empty-cart {
  text-align: center;
  padding: 60px 20px;
}

.empty-icon {
  font-size: 80px;
  margin-bottom: 20px;
  opacity: 0.5;
}

.empty-cart h2 {
  font-size: 24px;
  font-weight: 400;
  color: #111827;
  margin: 0 0 8px 0;
}

.empty-cart p {
  color: #6b7280;
  margin: 0;
}

.login-required {
  text-align: center;
  padding: 60px 20px;
}
</style>