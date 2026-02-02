package com.lugulake.mvp.dto;

import com.lugulake.mvp.entity.Room;
import com.lugulake.mvp.entity.ViewType;

public class RoomResponse {
  private Long id;
  private String name;
  private ViewType viewType;
  private Integer capacity;
  private Integer basePrice;
  private Integer baseInventory;

  public static RoomResponse from(Room room) {
    RoomResponse res = new RoomResponse();
    res.id = room.getId();
    res.name = room.getName();
    res.viewType = room.getViewType();
    res.capacity = room.getCapacity();
    res.basePrice = room.getBasePrice();
    res.baseInventory = room.getBaseInventory();
    return res;
  }

  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public ViewType getViewType() {
    return viewType;
  }

  public Integer getCapacity() {
    return capacity;
  }

  public Integer getBasePrice() {
    return basePrice;
  }

  public Integer getBaseInventory() {
    return baseInventory;
  }
}
