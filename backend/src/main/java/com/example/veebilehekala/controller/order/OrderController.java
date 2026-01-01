package com.example.veebilehekala.controller.order;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.veebilehekala.service.OrderService;

import java.util.List;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/order")
@Tag(name = "Orders", description = "Order API")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @Operation(summary = "Create order", description = "Create a new order")
    @ApiResponse(responseCode = "201", description = "Order created")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponseDto createOrder(@RequestBody(required = false) CreateOrderDto dto, Authentication authentication) {
        String username = authentication.getName();
        return orderService.createOrder(username, dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID", description = "Retrieve specific order details")
    @ApiResponse(responseCode = "200", description = "Order found")
    public OrderResponseDto getOrderById(@PathVariable Integer id) {
        return orderService.getOrderById(id);
    }

    @GetMapping("/customer/{customerName}")
    @Operation(summary = "Purchase history", description = "Get all orders for a customer")
    @ApiResponse(responseCode = "200", description = "Orders returned")
    public List<OrderResponseDto> getOrdersByCustomer(@PathVariable String customerName) {
        return orderService.getOrdersByCustomer(customerName);
    }
}
