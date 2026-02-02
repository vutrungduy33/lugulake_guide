package com.lugulake.mvp.repository;

import com.lugulake.mvp.entity.Room;
import com.lugulake.mvp.entity.RoomStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
  List<Room> findByStatus(RoomStatus status);
}
