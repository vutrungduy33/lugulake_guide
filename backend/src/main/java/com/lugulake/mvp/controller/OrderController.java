package com.lugulake.mvp.controller;

import com.lugulake.mvp.dto.OrderActionResponse;
import com.lugulake.mvp.dto.OrderCreateRequest;
import com.lugulake.mvp.dto.OrderResponse;
import com.lugulake.mvp.dto.PayResponse;
import com.lugulake.mvp.entity.RoomOrder;
import com.lugulake.mvp.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
  private final OrderService orderService;

  public OrderController(OrderService orderService) {
    this.orderService = orderService;
  }

  @PostMapping
  public OrderResponse create(@Valid @RequestBody OrderCreateRequest request) {
    RoomOrder order = orderService.createOrder(request);
    return OrderResponse.from(order);
  }

  @GetMapping
  public List<OrderResponse> list(@RequestParam(required = false) String phone) {
    return orderService.listOrders(phone).stream().map(OrderResponse::from).toList();
  }

  @PostMapping("/{id}/pay")
  public PayResponse pay(@PathVariable Long id) {
    RoomOrder order = orderService.pay(id);
    return new PayResponse(order.getId(), order.getStatus().getValue(), order.getTotalAmount());
  }

  @PostMapping("/{id}/cancel")
  public OrderActionResponse cancel(@PathVariable Long id) {
    RoomOrder order = orderService.cancel(id);
    return new OrderActionResponse(order.getStatus().getValue());
  }

  @PostMapping("/{id}/refund")
  public OrderActionResponse refund(@PathVariable Long id) {
    RoomOrder order = orderService.refund(id);
    return new OrderActionResponse(order.getStatus().getValue());
  }
}
