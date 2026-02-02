package com.lugulake.mvp.dto;

import java.util.List;

public class RoomCalendarResponse {
  private Long roomId;
  private List<RoomCalendarItem> calendar;

  public RoomCalendarResponse(Long roomId, List<RoomCalendarItem> calendar) {
    this.roomId = roomId;
    this.calendar = calendar;
  }

  public Long getRoomId() {
    return roomId;
  }

  public List<RoomCalendarItem> getCalendar() {
    return calendar;
  }

  public static class RoomCalendarItem {
    private String date;
    private Integer price;
    private Integer available;

    public RoomCalendarItem(String date, Integer price, Integer available) {
      this.date = date;
      this.price = price;
      this.available = available;
    }

    public String getDate() {
      return date;
    }

    public Integer getPrice() {
      return price;
    }

    public Integer getAvailable() {
      return available;
    }
  }
}
