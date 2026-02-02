package com.lugulake.mvp.controller;

import com.lugulake.mvp.dto.InventoryUpdateRequest;
import com.lugulake.mvp.dto.PriceUpdateRequest;
import com.lugulake.mvp.dto.RoomUpsertRequest;
import com.lugulake.mvp.entity.Room;
import com.lugulake.mvp.entity.RoomStatus;
import com.lugulake.mvp.exception.ApiException;
import com.lugulake.mvp.repository.RoomRepository;
import com.lugulake.mvp.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminRoomController {
  private final RoomRepository roomRepository;
  private final RoomService roomService;

  public AdminRoomController(RoomRepository roomRepository, RoomService roomService) {
    this.roomRepository = roomRepository;
    this.roomService = roomService;
  }

  @PostMapping("/rooms")
  public Room createRoom(@Valid @RequestBody RoomUpsertRequest request) {
    Room room = new Room();
    room.setName(request.getName());
    room.setViewType(request.getViewType());
    room.setCapacity(request.getCapacity());
    room.setBasePrice(request.getBasePrice());
    room.setBaseInventory(request.getBaseInventory());
    room.setStatus(RoomStatus.ONLINE);
    return roomService.saveRoom(room);
  }

  @PatchMapping("/rooms/{id}")
  public Room updateRoom(@PathVariable Long id, @Valid @RequestBody RoomUpsertRequest request) {
    Room room = roomRepository.findById(id)
        .orElseThrow(() -> new ApiException("ERR_NOT_FOUND", "房型不存在"));
    room.setName(request.getName());
    room.setViewType(request.getViewType());
    room.setCapacity(request.getCapacity());
    room.setBasePrice(request.getBasePrice());
    room.setBaseInventory(request.getBaseInventory());
    return roomService.saveRoom(room);
  }

  @PostMapping("/room-inventory")
  public void setInventory(@Valid @RequestBody InventoryUpdateRequest request) {
    Room room = roomRepository.findById(request.getRoomId())
        .orElseThrow(() -> new ApiException("ERR_NOT_FOUND", "房型不存在"));
    roomService.upsertInventory(room, request.getDate(), request.getInventory());
  }

  @PostMapping("/room-prices")
  public void setPrice(@Valid @RequestBody PriceUpdateRequest request) {
    Room room = roomRepository.findById(request.getRoomId())
        .orElseThrow(() -> new ApiException("ERR_NOT_FOUND", "房型不存在"));
    roomService.upsertPrice(room, request.getDate(), request.getPrice());
  }
}
