package com.lugulake.mvp.repository;

import com.lugulake.mvp.entity.RoomInventoryOverride;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface RoomInventoryRepository extends JpaRepository<RoomInventoryOverride, Long> {
  List<RoomInventoryOverride> findByRoomIdAndDateBetween(Long roomId, LocalDate start, LocalDate end);
  RoomInventoryOverride findFirstByRoomIdAndDate(Long roomId, LocalDate date);
}
