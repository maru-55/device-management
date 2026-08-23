package com.portfolio.devicemanagement.web.reservation;

import com.portfolio.devicemanagement.domain.reservation.ReservationEntity;
import com.portfolio.devicemanagement.domain.reservation.ReservationListRow;

import java.time.LocalDate;
public record ReservationDTO (
        Long id,
        Long deviceId,
        Long userId,
        LocalDate startDate,
        LocalDate endDate,
        String statusLabel,
        String name


){
    public static ReservationDTO toDTO(ReservationEntity entity) {

        String statusLabel = entity.status().getLabel();

        return new ReservationDTO(
                entity.id(),
                entity.deviceId(),
                entity.userId(),
                entity.startDate(),
                entity.endDate(),
                statusLabel,
                null
        );
    }

    public static ReservationDTO toDTO(ReservationListRow entity) {

        String statusLabel = entity.status().getLabel();

        if (statusLabel.equals("予約中")) {
            statusLabel = getStatusLabel(entity.startDate(), entity.endDate());
        }
        return new ReservationDTO(
                entity.id(),
                entity.deviceId(),
                entity.userId(),
                entity.startDate(),
                entity.endDate(),
                statusLabel,
                entity.name()
        );
    }

    public static String getStatusLabel(LocalDate startDate, LocalDate endDate) {
        LocalDate today =  LocalDate.now();

        String statusLabel;

        // 今日の日付が開始日～終了日の期間に含まれている場合、「貸出中」と表示する
        boolean isStartDate = today.isAfter(startDate) || today.isEqual(startDate);
        boolean isEndDate = today.isBefore(endDate) || today.isEqual(endDate);

        // 終了日が今日より前の場合（貸出履歴）
        if (endDate.isBefore(today)) {
            statusLabel = "利用終了";

        // 開始日～終了日の期間に今日が含まれている場合
        } else if (isStartDate && isEndDate) {
            statusLabel = "貸出中";

        // 開始日・終了日が今日より先の日付の場合（予約）
        } else {
            statusLabel = "予約中";
        }

        return statusLabel;
    }
}
