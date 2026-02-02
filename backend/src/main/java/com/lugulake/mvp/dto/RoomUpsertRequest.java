package com.lugulake.mvp.dto;

import com.lugulake.mvp.entity.ViewType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RoomUpsertRequest {
  @NotBlank
  private String name;

  @NotNull
  private ViewType viewType;

  @NotNull
  private Integer capacity;

  @NotNull
  private Integer basePrice;

  @NotNull
  private Integer baseInventory;

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ViewType getViewType() {
    return viewType;
  }

  public void setViewType(ViewType viewType) {
    this.viewType = viewType;
  }

  public Integer getCapacity() {
    return capacity;
  }

  public void setCapacity(Integer capacity) {
    this.capacity = capacity;
  }

  public Integer getBasePrice() {
    return basePrice;
  }

  public void setBasePrice(Integer basePrice) {
    this.basePrice = basePrice;
  }

  public Integer getBaseInventory() {
    return baseInventory;
  }

  public void setBaseInventory(Integer baseInventory) {
    this.baseInventory = baseInventory;
  }
}
