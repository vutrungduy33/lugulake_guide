package com.lugulake.mvp.repository;

import com.lugulake.mvp.entity.RoomPriceOverride;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface RoomPriceRepository extends JpaRepository<RoomPriceOverride, Long> {
  List<RoomPriceOverride> findByRoomIdAndDateBetween(Long roomId, LocalDate start, LocalDate end);
  RoomPriceOverride findFirstByRoomIdAndDate(Long roomId, LocalDate date);
}
