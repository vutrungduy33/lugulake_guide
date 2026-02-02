package com.lugulake.mvp.controller;

import com.lugulake.mvp.dto.RoomCalendarResponse;
import com.lugulake.mvp.dto.RoomResponse;
import com.lugulake.mvp.service.RoomService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
  private final RoomService roomService;

  public RoomController(RoomService roomService) {
    this.roomService = roomService;
  }

  @GetMapping
  public List<RoomResponse> listRooms() {
    return roomService.listRooms();
  }

  @GetMapping("/{id}")
  public RoomResponse getRoom(@PathVariable Long id) {
    return roomService.getRoom(id);
  }

  @GetMapping("/{id}/calendar")
  public RoomCalendarResponse getCalendar(
      @PathVariable Long id,
      @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
      @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end
  ) {
    LocalDate startDate = start == null ? LocalDate.now() : start;
    LocalDate endDate = end == null ? startDate.plusDays(30) : end;
    return roomService.getCalendar(id, startDate, endDate);
  }
}
