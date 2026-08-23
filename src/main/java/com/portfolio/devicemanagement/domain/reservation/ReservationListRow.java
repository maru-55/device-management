package com.portfolio.devicemanagement.domain.reservation;

import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

public record ReservationListRow (
        Long id,
        Long deviceId,
        Long userId,
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate startDate,
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate endDate,
        ReservationStatus status,
        String name
) {
}
