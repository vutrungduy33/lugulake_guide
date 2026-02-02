package com.lugulake.mvp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rooms")
public class Room {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Enumerated(EnumType.STRING)
  @Column(name = "view_type", nullable = false)
  private ViewType viewType;

  @Column(nullable = false)
  private Integer capacity;

  @Column(name = "base_price", nullable = false)
  private Integer basePrice;

  @Column(name = "base_inventory", nullable = false)
  private Integer baseInventory;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private RoomStatus status;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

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

  public RoomStatus getStatus() {
    return status;
  }

  public void setStatus(RoomStatus status) {
    this.status = status;
  }
}
