package ru.ksu.hotel_web.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ksu.hotel_web.room.entity.RoomEntity;

public interface RoomRepository extends JpaRepository<RoomEntity, Long> {
}
