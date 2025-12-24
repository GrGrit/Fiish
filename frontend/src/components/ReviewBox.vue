<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
  rating: Number,
  text: String,
  reviewAvg: Number,
  reviewCount: Number,
  showSummary: { type: Boolean, default: true },
  canReview: { type: Boolean, default: false }
})

const formatReviewLabel = (count) => {
  return count === 1 ? "review" : "reviews";
};

const emit = defineEmits(['submit'])

const isEditing = ref(false)
const localRating = ref(props.rating ?? null)
const localText = ref(props.text ?? '')

watch(
    () => [props.rating, props.text],
    () => {
      localRating.value = props.rating ?? null
      localText.value = props.text ?? ''
    }
)

const submit = () => {
  emit('submit', {
    rating: localRating.value,
    text: localText.value
  })
  isEditing.value = false
}
</script>

<template>
  <div class="review-box">
    <p v-if="showSummary" class="review-info">
      ⭐ {{ reviewAvg?.toFixed(1) || 0 }}
      ({{ reviewCount || 0 }} {{ formatReviewLabel(reviewCount || 0) }})
    </p>


    <div v-if="!isEditing">
      <p v-if="text" class="review-text">
        {{ text }}
      </p>

      <button
          v-if="canReview"
          class="edit-btn"
          @click="isEditing = true"
      >
        {{ rating ? 'Edit review' : 'Leave review' }}
      </button>
    </div>

    <div v-else class="review-form">
      <select v-model="localRating">
        <option disabled value="">Rating</option>
        <option v-for="n in 5" :key="n" :value="n">
          {{ n }}
        </option>
      </select>

      <textarea
          v-model="localText"
          placeholder="Write review..."
      />

      <div class="actions">
        <button @click="isEditing = false">Cancel</button>
        <button :disabled="!localRating" @click="submit">
          Submit
        </button>
      </div>
    </div>
  </div>
</template>
