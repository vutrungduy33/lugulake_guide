package com.lugulake.mvp.controller;

import com.lugulake.mvp.dto.OrderResponse;
import com.lugulake.mvp.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/orders")
public class AdminOrderController {
  private final OrderService orderService;

  public AdminOrderController(OrderService orderService) {
    this.orderService = orderService;
  }

  @GetMapping
  public List<OrderResponse> list(@RequestParam(required = false) String phone) {
    return orderService.listOrders(phone).stream().map(OrderResponse::from).toList();
  }

  @PostMapping("/{id}/checkin")
  public OrderResponse checkin(@PathVariable Long id) {
    return OrderResponse.from(orderService.checkin(id));
  }

  @PostMapping("/{id}/complete")
  public OrderResponse complete(@PathVariable Long id) {
    return OrderResponse.from(orderService.complete(id));
  }
}
