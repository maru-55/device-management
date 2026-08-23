package com.portfolio.devicemanagement.web.reservation;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.portfolio.devicemanagement.domain.auth.CustomUserDetails;
import com.portfolio.devicemanagement.domain.reservation.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/devices/reservationList")
public class ReservationController {

    private final ReservationService reservationService;

    @GetMapping
    public String reservationList(
            @AuthenticationPrincipal CustomUserDetails loginUser, Model model){

        var reservationList = reservationService.findByUserId(loginUser.getUserId());

        var dtoList = reservationList.stream()
                .map(ReservationDTO::toDTO)
                .toList();

        model.addAttribute("reservationList", dtoList);
        return "devices/reservationList";
    }

    @PostMapping("/cancel/{id}")
    public String cancelReservation(
        @PathVariable long id,
        @AuthenticationPrincipal CustomUserDetails loginUser,
        RedirectAttributes redirectAttributes,
        Model model) {

            reservationService.cancelReservation(id, loginUser.getUserId());

            redirectAttributes.addFlashAttribute("successMessage", "予約のキャンセルが完了しました");

            return "redirect:/devices/reservationList";
    }
}
