<script setup>
import { ref } from 'vue'

const props = defineProps({
  item: Object,
  reviewAvg: Number,
  reviewCount: Number,
  showReviews: { type: Boolean, default: true },
  isLoggedIn: { type: Boolean, default: false }
})

const emit = defineEmits(['submit-review'])

const showReviewForm = ref(false)
const rating = ref(null)
const text = ref('')

const toggleReview = () => {
  showReviewForm.value = !showReviewForm.value
}

const submit = () => {
  emit('submit-review', {
    item: props.item,
    rating: rating.value,
    text: text.value
  })
  showReviewForm.value = false
  rating.value = null
  text.value = ''
}
</script>

<template>
  <div class="product-card">
    <div class="item-image">
      <div class="placeholder-image">📦</div>
    </div>

    <div class="item-details">
      <h3 class="item-name">{{ item.name }}</h3>

      <p v-if="showReviews" class="review-info">
        ⭐ {{ reviewAvg?.toFixed(1) || 0 }}
        ({{ reviewCount || 0 }} reviews)
      </p>

      <p class="item-description">{{ item.description }}</p>

      <!-- REVIEW -->
      <div
          v-if="isLoggedIn && showReviews"
          class="review-section"
      >
        <button
            class="review-toggle"
            @click="toggleReview"
        >
          {{ showReviewForm ? 'Cancel review' : 'Leave a review' }}
        </button>

        <div
            v-if="showReviewForm"
            class="review-form"
        >
          <label class="review-label">
            Rating:
            <select v-model="rating">
              <option disabled value="">Rating</option>
              <option v-for="n in 5" :key="n" :value="n">
                {{ n }}
              </option>
            </select>
          </label>

          <textarea
              v-model="text"
              class="review-textarea"
              placeholder="Write review..."
          />

          <button
              :disabled="!rating"
              @click="submit"
          >
            Submit Review
          </button>
        </div>
      </div>
    </div>

    <div class="item-price">
      <span class="price">
        €{{ item.price.toFixed(2) }}
      </span>

      <!-- ACTION SLOT -->
      <slot name="actions" />
    </div>
  </div>
</template>


<style>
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
