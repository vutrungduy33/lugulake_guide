package com.lugulake.mvp.service;

import com.lugulake.mvp.dto.OrderCreateRequest;
import com.lugulake.mvp.entity.*;
import com.lugulake.mvp.exception.ApiException;
import com.lugulake.mvp.repository.OrderRepository;
import com.lugulake.mvp.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
  private final OrderRepository orderRepository;
  private final RoomRepository roomRepository;
  private final RoomService roomService;

  public OrderService(
      OrderRepository orderRepository,
      RoomRepository roomRepository,
      RoomService roomService
  ) {
    this.orderRepository = orderRepository;
    this.roomRepository = roomRepository;
    this.roomService = roomService;
  }

  public RoomOrder createOrder(OrderCreateRequest request) {
    Room room = roomRepository.findById(request.getRoomId())
        .orElseThrow(() -> new ApiException("ERR_NOT_FOUND", "房型不存在"));
    if (request.getCheckinDate().isAfter(request.getCheckoutDate()) ||
        request.getCheckinDate().equals(request.getCheckoutDate())) {
      throw new ApiException("ERR_RANGE", "入住与退房日期不合法");
    }
    LocalDate date = request.getCheckinDate();
    while (date.isBefore(request.getCheckoutDate())) {
      int available = roomService.getCalendar(room.getId(), date, date.plusDays(1))
          .getCalendar().get(0).getAvailable();
      if (available <= 0) {
        throw new ApiException("ERR_INVENTORY", "当前日期库存不足");
      }
      date = date.plusDays(1);
    }

    int total = calculateTotal(room, request.getCheckinDate(), request.getCheckoutDate());
    RoomOrder order = new RoomOrder();
    order.setRoom(room);
    order.setCheckinDate(request.getCheckinDate());
    order.setCheckoutDate(request.getCheckoutDate());
    order.setGuests(request.getGuests());
    order.setContactName(request.getContactName());
    order.setContactPhone(request.getContactPhone());
    order.setArriveTime(request.getArriveTime());
    order.setNote(request.getNote());
    order.setStatus(OrderStatus.PENDING_PAYMENT);
    order.setTotalAmount(total);
    order.setCreatedAt(LocalDateTime.now());
    order.setSource(request.getSource());
    return orderRepository.save(order);
  }

  public List<RoomOrder> listOrders(String contactPhone) {
    if (contactPhone == null || contactPhone.isBlank()) {
      return orderRepository.findAll().stream()
          .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
          .toList();
    }
    return orderRepository.findByContactPhoneOrderByCreatedAtDesc(contactPhone);
  }

  public RoomOrder getOrder(Long id) {
    return orderRepository.findById(id)
        .orElseThrow(() -> new ApiException("ERR_NOT_FOUND", "订单不存在"));
  }

  public RoomOrder pay(Long id) {
    RoomOrder order = getOrder(id);
    order.setStatus(OrderStatus.PAID);
    return orderRepository.save(order);
  }

  public RoomOrder cancel(Long id) {
    RoomOrder order = getOrder(id);
    order.setStatus(OrderStatus.CANCELLED);
    return orderRepository.save(order);
  }

  public RoomOrder refund(Long id) {
    RoomOrder order = getOrder(id);
    order.setStatus(OrderStatus.REFUND_PENDING);
    return orderRepository.save(order);
  }

  public RoomOrder checkin(Long id) {
    RoomOrder order = getOrder(id);
    if (order.getStatus() != OrderStatus.PAID) {
      throw new ApiException("ERR_STATUS", "只有已支付订单可入住");
    }
    order.setStatus(OrderStatus.CHECKED_IN);
    return orderRepository.save(order);
  }

  public RoomOrder complete(Long id) {
    RoomOrder order = getOrder(id);
    if (order.getStatus() != OrderStatus.CHECKED_IN) {
      throw new ApiException("ERR_STATUS", "只有已入住订单可完成");
    }
    order.setStatus(OrderStatus.COMPLETED);
    return orderRepository.save(order);
  }

  private int calculateTotal(Room room, LocalDate start, LocalDate end) {
    int total = 0;
    LocalDate date = start;
    while (date.isBefore(end)) {
      int price = roomService.getCalendar(room.getId(), date, date.plusDays(1))
          .getCalendar().get(0).getPrice();
      total += price;
      date = date.plusDays(1);
    }
    return total;
  }
}
