package com.lugulake.mvp.repository;

import com.lugulake.mvp.entity.OrderStatus;
import com.lugulake.mvp.entity.RoomOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface OrderRepository extends JpaRepository<RoomOrder, Long> {
  List<RoomOrder> findByContactPhoneOrderByCreatedAtDesc(String contactPhone);

  @Query("""
      select o from RoomOrder o
      where o.room.id = :roomId
        and o.status not in :excluded
        and o.checkinDate < :endDate
        and o.checkoutDate > :startDate
      """)
  List<RoomOrder> findActiveOrdersInRange(
      @Param("roomId") Long roomId,
      @Param("startDate") LocalDate startDate,
      @Param("endDate") LocalDate endDate,
      @Param("excluded") List<OrderStatus> excluded
  );
}
