package com.portfolio.devicemanagement.web.admin;

import com.portfolio.devicemanagement.domain.device.DeviceNotFoundException;
import com.portfolio.devicemanagement.domain.device.DeviceService;
import com.portfolio.devicemanagement.web.device.DeviceForm;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/devices")
public class AdminDeviceController {

    private final DeviceService deviceService;

    @GetMapping("/registerForm")
    public String showRegisterForm(@ModelAttribute DeviceForm form, Model model) {
        model.addAttribute("mode", "REGISTER");
        return "admin/devices/form";
    }

    @PostMapping
    public String register(@Validated DeviceForm form, BindingResult bindingResult, Model model) {
        if(bindingResult.hasErrors()){
            return showRegisterForm(form, model);
        }
        deviceService.register(form.toEntity());
        return "redirect:/devices";
    }

    @GetMapping("/{id}/editForm")
    public String showEditForm(@PathVariable("id") long id, Model model) {
        var form = deviceService.findById(id)
                .map(DeviceForm::fromEntity)
                        .orElseThrow(DeviceNotFoundException::new);
        model.addAttribute("deviceForm", form);
        model.addAttribute("mode", "EDIT");
        model.addAttribute("id", id);
        return "admin/devices/form";
    }

    @PutMapping("/{id}")
    public String update(
            @PathVariable("id") long id,
            @Validated @ModelAttribute DeviceForm form,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if(bindingResult.hasErrors()){
            model.addAttribute("mode", "EDIT");
            return "admin/devices/form";
        }
        var entity = form.toEntity(id);
        try {
            deviceService.update(entity);
            redirectAttributes.addFlashAttribute("successMessage", "更新処理を完了しました");
            return "redirect:/devices/detail/" + id;

        } catch (IllegalStateException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("mode", "EDIT");
            model.addAttribute("id", id);

            return "admin/devices/form";
        }
    }

    @DeleteMapping("{id}")
    public String delete(
            @PathVariable("id") long id,
            RedirectAttributes redirectAttributes){
        try {
            deviceService.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "端末を削除しました");
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/devices";
    }
}

