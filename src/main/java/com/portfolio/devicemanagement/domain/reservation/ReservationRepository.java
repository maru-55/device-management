package com.portfolio.devicemanagement.domain.reservation;

import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface ReservationRepository {

    @Select("""
            SELECT id, device_id, user_id, start_date, end_date, status
            FROM reservations
            WHERE
                    device_id = #{deviceId}
                AND status = 'RESERVED'
                AND start_date <= #{endDate}
                AND end_date >= #{startDate}
            """)
    List<ReservationEntity> findByDeviceAndPeriod(
            @Param("deviceId") long deviceId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Select("""
            SELECT r.id, r.device_id, r.user_id, r.start_date, r.end_date, r.status, d.name
            FROM reservations r
            INNER JOIN devices d
            ON r.device_id = d.id
            WHERE r.user_id = #{userId}
            """)
    List<ReservationListRow> findByUserId(@Param("userId") long userId);

    @Select("""
            SELECT COUNT(*)
            FROM reservations
            WHERE
                device_id = #{deviceId}
            AND status = 'RESERVED'
            AND end_date >= CURRENT_DATE()
            """)
    int existsReservationByDeviceId(@Param("deviceId") long deviceId);

    @Update("UPDATE reservations SET status = #{status} WHERE id = #{reservationId} AND user_id = #{userId}")
    void cancelReservation(
            @Param("reservationId") long reservationId,
            @Param("userId") long userId,
            @Param("status") String status
    );


    @Insert("""
            INSERT INTO reservations (device_id, user_id, start_date, end_date, status)
            VALUES (#{reservation.deviceId},
                    #{reservation.userId},
                    #{reservation.startDate},
                    #{reservation.endDate},
                    #{reservation.status})""")
    void insert(@Param("reservation") ReservationEntity newEntity);
}
