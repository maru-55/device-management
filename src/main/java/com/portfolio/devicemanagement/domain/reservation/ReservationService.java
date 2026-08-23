package com.portfolio.devicemanagement.domain.reservation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public List<ReservationListRow> findByUserId(long userId) {
        return reservationRepository.findByUserId(userId);
    }

    // 予約データ追加
    @Transactional
    public void createReservation(long deviceId, ReservationEntity reservationEntity) {
        reservationRepository.insert(reservationEntity);

    }

    // 予約キャンセル
    @Transactional
    public void cancelReservation(long reservationId, long userId) {
        reservationRepository.cancelReservation(reservationId, userId, "CANCELLED");
    }
}
