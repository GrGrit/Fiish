import { createRouter, createWebHistory } from 'vue-router'
import BooksView from '../views/BooksView.vue';
import HomeView from "@/views/HomeView.vue";
import AboutView from "@/views/AboutView.vue";
import ShoppingCartView from "@/views/ShoppingCartView.vue";
import ShopView from "@/views/ShopView.vue";
import AdminView from "@/views/AdminView.vue";


const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: [
        {
            path: "/books",
            name: "Books",
            component: BooksView
        },
        {
            path: "/",
            name: "home",
            component: HomeView
        },
        {
            path: "/about",
            name: "about",
            component: AboutView
        },
        {
            path: "/cart",
            name: "cart",
            component: ShoppingCartView
        },
        {
            path: "/shop",
            name: "Shop",
            component: ShopView
        },
        {
            path: "/admin",
            name: "Admin",
            component: AdminView
        },
    ]
})

export default router
