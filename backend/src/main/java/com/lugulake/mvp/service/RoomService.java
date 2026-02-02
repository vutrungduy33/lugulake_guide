package com.lugulake.mvp.service;

import com.lugulake.mvp.dto.RoomCalendarResponse;
import com.lugulake.mvp.dto.RoomResponse;
import com.lugulake.mvp.entity.*;
import com.lugulake.mvp.exception.ApiException;
import com.lugulake.mvp.repository.OrderRepository;
import com.lugulake.mvp.repository.RoomInventoryRepository;
import com.lugulake.mvp.repository.RoomPriceRepository;
import com.lugulake.mvp.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class RoomService {
  private final RoomRepository roomRepository;
  private final RoomPriceRepository roomPriceRepository;
  private final RoomInventoryRepository roomInventoryRepository;
  private final OrderRepository orderRepository;

  public RoomService(
      RoomRepository roomRepository,
      RoomPriceRepository roomPriceRepository,
      RoomInventoryRepository roomInventoryRepository,
      OrderRepository orderRepository
  ) {
    this.roomRepository = roomRepository;
    this.roomPriceRepository = roomPriceRepository;
    this.roomInventoryRepository = roomInventoryRepository;
    this.orderRepository = orderRepository;
  }

  public List<RoomResponse> listRooms() {
    List<Room> rooms = roomRepository.findByStatus(RoomStatus.ONLINE);
    return rooms.stream().map(RoomResponse::from).toList();
  }

  public RoomResponse getRoom(Long id) {
    Room room = roomRepository.findById(id)
        .orElseThrow(() -> new ApiException("ERR_NOT_FOUND", "房型不存在"));
    return RoomResponse.from(room);
  }

  public RoomCalendarResponse getCalendar(Long roomId, LocalDate start, LocalDate end) {
    Room room = roomRepository.findById(roomId)
        .orElseThrow(() -> new ApiException("ERR_NOT_FOUND", "房型不存在"));
    if (start.isAfter(end) || start.equals(end)) {
      throw new ApiException("ERR_RANGE", "日期范围不合法");
    }
    List<RoomPriceOverride> priceOverrides = roomPriceRepository
        .findByRoomIdAndDateBetween(roomId, start, end.minusDays(1));
    List<RoomInventoryOverride> inventoryOverrides = roomInventoryRepository
        .findByRoomIdAndDateBetween(roomId, start, end.minusDays(1));

    Map<LocalDate, Integer> priceMap = new HashMap<>();
    for (RoomPriceOverride po : priceOverrides) {
      priceMap.put(po.getDate(), po.getPrice());
    }
    Map<LocalDate, Integer> inventoryMap = new HashMap<>();
    for (RoomInventoryOverride io : inventoryOverrides) {
      inventoryMap.put(io.getDate(), io.getInventory());
    }

    List<OrderStatus> excluded = List.of(OrderStatus.CANCELLED, OrderStatus.REFUNDED);
    List<RoomOrder> activeOrders = orderRepository.findActiveOrdersInRange(
        roomId, start, end, excluded);

    Map<LocalDate, Integer> booked = new HashMap<>();
    for (RoomOrder order : activeOrders) {
      LocalDate date = order.getCheckinDate();
      while (date.isBefore(order.getCheckoutDate())) {
        booked.put(date, booked.getOrDefault(date, 0) + 1);
        date = date.plusDays(1);
      }
    }

    List<RoomCalendarResponse.RoomCalendarItem> items = new ArrayList<>();
    LocalDate date = start;
    while (date.isBefore(end)) {
      int price = priceMap.getOrDefault(date, room.getBasePrice());
      int inventory = inventoryMap.getOrDefault(date, room.getBaseInventory());
      int available = Math.max(inventory - booked.getOrDefault(date, 0), 0);
      items.add(new RoomCalendarResponse.RoomCalendarItem(date.toString(), price, available));
      date = date.plusDays(1);
    }

    return new RoomCalendarResponse(roomId, items);
  }

  public Room saveRoom(Room room) {
    return roomRepository.save(room);
  }

  public RoomPriceOverride upsertPrice(Room room, LocalDate date, Integer price) {
    RoomPriceOverride existing = roomPriceRepository.findFirstByRoomIdAndDate(room.getId(), date);
    RoomPriceOverride target = existing == null ? new RoomPriceOverride() : existing;
    target.setRoom(room);
    target.setDate(date);
    target.setPrice(price);
    return roomPriceRepository.save(target);
  }

  public RoomInventoryOverride upsertInventory(Room room, LocalDate date, Integer inventory) {
    RoomInventoryOverride existing = roomInventoryRepository.findFirstByRoomIdAndDate(room.getId(), date);
    RoomInventoryOverride target = existing == null ? new RoomInventoryOverride() : existing;
    target.setRoom(room);
    target.setDate(date);
    target.setInventory(inventory);
    return roomInventoryRepository.save(target);
  }
}
