package com.lugulake.mvp.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class PriceUpdateRequest {
  @NotNull
  private Long roomId;

  @NotNull
  private LocalDate date;

  @NotNull
  private Integer price;

  public Long getRoomId() {
    return roomId;
  }

  public void setRoomId(Long roomId) {
    this.roomId = roomId;
  }

  public LocalDate getDate() {
    return date;
  }

  public void setDate(LocalDate date) {
    this.date = date;
  }

  public Integer getPrice() {
    return price;
  }

  public void setPrice(Integer price) {
    this.price = price;
  }
}
