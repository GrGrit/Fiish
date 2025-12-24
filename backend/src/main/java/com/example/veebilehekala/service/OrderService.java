package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.order.CreateOrderDto;
import com.example.veebilehekala.controller.order.OrderResponseDto;
import com.example.veebilehekala.controller.orderitem.CreateOrderItemDto;
import com.example.veebilehekala.entity.*;
import com.example.veebilehekala.mapper.OrderMapper;
import com.example.veebilehekala.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository ordersRepository;
    private final SignInRepository signInRepository;
    private final CartItemRepository cartItemRepository;
    private final CouponRepository couponRepository;
    private final OrderMapper orderMapper;

    @Transactional
    public OrderResponseDto createOrder(String username, CreateOrderDto dto) {

        Customer customer = signInRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + username));

        Order order = new Order();
        order.setCustomer(customer);
        order.setCreatedAt(LocalDateTime.now());

        if (dto.getCouponId() != null) {
            Coupon coupon = couponRepository.findById(dto.getCouponId())
                    .orElseThrow(() -> new IllegalArgumentException("Coupon not found: " + dto.getCouponId()));
            order.setCoupon(coupon);
        }

        float total = 0f;

        List<CartItem> cartItems = cartItemRepository.findByUserId(customer.getId());

        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        for (CartItem cartItem : cartItems) {
            ShopItem shopItem = cartItem.getShopItem();

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setShopItem(shopItem);
            orderItem.setProductName(shopItem.getName());
            orderItem.setProductCategory(shopItem.getCategory().getName());
            orderItem.setUnitPrice(shopItem.getPrice());
            orderItem.setQuantity(cartItem.getQuantity());

            order.getItems().add(orderItem);

            total += shopItem.getPrice() * cartItem.getQuantity();
        }

        // apply coupon if present
        if (order.getCoupon() != null) {
            total = (float) (total * (1 - order.getCoupon().getDiscount()));
        }

        order.setTotalPrice(total);

        Order saved = ordersRepository.save(order);
        cartItemRepository.deleteAll(cartItems);
        return orderMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public OrderResponseDto getOrderById(Integer id) {
        Order order = ordersRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
        return orderMapper.toDto(order);
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDto> getOrdersByCustomer(String customerName) {
        List<Order> orders = ordersRepository.findByCustomer_UsernameIgnoreCase(customerName);
        return orders.stream()
                .map(orderMapper::toDto)
                .toList();
    }
}
