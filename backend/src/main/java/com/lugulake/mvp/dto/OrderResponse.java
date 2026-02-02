package com.lugulake.mvp.dto;

import com.lugulake.mvp.entity.OrderStatus;
import com.lugulake.mvp.entity.RoomOrder;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class OrderResponse {
  private Long id;
  private Long roomId;
  private String roomName;
  private LocalDate checkinDate;
  private LocalDate checkoutDate;
  private Integer guests;
  private String contactName;
  private String contactPhone;
  private String arriveTime;
  private String note;
  private OrderStatus status;
  private Integer totalAmount;
  private LocalDateTime createdAt;
  private String source;

  public static OrderResponse from(RoomOrder order) {
    OrderResponse res = new OrderResponse();
    res.id = order.getId();
    res.roomId = order.getRoom().getId();
    res.roomName = order.getRoom().getName();
    res.checkinDate = order.getCheckinDate();
    res.checkoutDate = order.getCheckoutDate();
    res.guests = order.getGuests();
    res.contactName = order.getContactName();
    res.contactPhone = order.getContactPhone();
    res.arriveTime = order.getArriveTime();
    res.note = order.getNote();
    res.status = order.getStatus();
    res.totalAmount = order.getTotalAmount();
    res.createdAt = order.getCreatedAt();
    res.source = order.getSource();
    return res;
  }

  public Long getId() {
    return id;
  }

  public Long getRoomId() {
    return roomId;
  }

  public String getRoomName() {
    return roomName;
  }

  public LocalDate getCheckinDate() {
    return checkinDate;
  }

  public LocalDate getCheckoutDate() {
    return checkoutDate;
  }

  public Integer getGuests() {
    return guests;
  }

  public String getContactName() {
    return contactName;
  }

  public String getContactPhone() {
    return contactPhone;
  }

  public String getArriveTime() {
    return arriveTime;
  }

  public String getNote() {
    return note;
  }

  public OrderStatus getStatus() {
    return status;
  }

  public Integer getTotalAmount() {
    return totalAmount;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public String getSource() {
    return source;
  }
}
