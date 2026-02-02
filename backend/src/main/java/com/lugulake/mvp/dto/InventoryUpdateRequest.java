package com.lugulake.mvp.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class InventoryUpdateRequest {
  @NotNull
  private Long roomId;

  @NotNull
  private LocalDate date;

  @NotNull
  private Integer inventory;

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

  public Integer getInventory() {
    return inventory;
  }

  public void setInventory(Integer inventory) {
    this.inventory = inventory;
  }
}
