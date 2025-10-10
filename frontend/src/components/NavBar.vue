<script setup lang="ts">

</script>

<template>
  <nav>
    <router-link to="/" class="logo-link">
      <img class="home-logo" src="../assets/logo.png" alt="Logo">
    </router-link>

    <div class="nav-spacer"></div>

    <div class="auth-links">
      <router-link class="auth-link" to="/admin">Admin</router-link>
      <router-link class="auth-link" to="/shop">Shop</router-link>
      <router-link class="auth-link" to="/cart">Shopping Cart</router-link>
      <router-link class="auth-link" to="/signin">Sign in</router-link>

    </div>
  </nav>
</template>

<style scoped>
/* Basic Navbar style */
nav {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px;
  background-color: #006994;
  box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.1);
}

.logo-link {
  display: flex;
  align-items: center;
}

.home-logo {
  height: 50px;
  width: auto;
  max-width: 150px;
}

.nav-spacer {
  flex: 1;
}

.auth-links {
  display: flex;
  align-items: center;
  gap: 40px;
}

.auth-link {
  color: #ffffff;
  font-size: 18px;
  font-weight: 600;
  transition: color 0.7s ease;
}

.auth-link:hover {
  color: #25eae4;
}

.auth-link.router-link-active {
  color: #25eae4;
  border-bottom: 2px solid #25eae4;
}

</style>