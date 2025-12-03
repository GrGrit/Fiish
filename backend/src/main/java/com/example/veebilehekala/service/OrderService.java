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
    private final ShopItemRepository shopItemRepository;
    private final CouponRepository couponRepository;
    private final OrderMapper orderMapper;

    // CREATE ORDER
    @Transactional
    public OrderResponseDto createOrder(CreateOrderDto dto) {

        Customer customer = signInRepository.findByUsernameIgnoreCase(dto.getCustomerName())
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + dto.getCustomerName()));

        Order order = new Order();
        order.setCustomer(customer);
        order.setCreatedAt(LocalDateTime.now());

        if (dto.getCouponId() != null) {
            Coupon coupon = couponRepository.findById(dto.getCouponId())
                    .orElseThrow(() -> new IllegalArgumentException("Coupon not found: " + dto.getCouponId()));
            order.setCoupon(coupon);
        }

        float total = 0f;

        for (CreateOrderItemDto itemDto : dto.getItems()) {
            ShopItem shopItem = shopItemRepository.findById(itemDto.getShopItemId())
                    .orElseThrow(() -> new IllegalArgumentException("Shop item not found: " + itemDto.getShopItemId()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order); // set owning side
            orderItem.setShopItem(shopItem);
            orderItem.setProductName(shopItem.getName());
            orderItem.setProductCategory(shopItem.getCategory().getName());
            orderItem.setUnitPrice(shopItem.getPrice());
            orderItem.setQuantity(itemDto.getQuantity());

            order.getItems().add(orderItem); // add to list

            total += shopItem.getPrice() * itemDto.getQuantity();
        }

        // apply coupon if present (simple percentage discount example)
        if (order.getCoupon() != null) {
            total = (float) (total * (1 - order.getCoupon().getDiscount()));
        }

        order.setTotalPrice(total);

        Order saved = ordersRepository.save(order);
        return orderMapper.toDto(saved);
    }

    // GET SINGLE ORDER
    @Transactional(readOnly = true)
    public OrderResponseDto getOrderById(Integer id) {
        Order order = ordersRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
        return orderMapper.toDto(order);
    }

    // GET ALL ORDERS FOR ONE CUSTOMER (purchase history)
    @Transactional(readOnly = true)
    public List<OrderResponseDto> getOrdersByCustomer(String customerName) {
        List<Order> orders = ordersRepository.findByCustomerName(customerName);
        return orders.stream()
                .map(orderMapper::toDto)
                .toList();
    }
}
