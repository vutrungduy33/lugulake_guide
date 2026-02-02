package com.lugulake.mvp.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "room_inventory",
    uniqueConstraints = @UniqueConstraint(columnNames = {"room_id", "date"}))
public class RoomInventoryOverride {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "room_id")
  private Room room;

  @Column(nullable = false)
  private LocalDate date;

  @Column(nullable = false)
  private Integer inventory;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Room getRoom() {
    return room;
  }

  public void setRoom(Room room) {
    this.room = room;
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
