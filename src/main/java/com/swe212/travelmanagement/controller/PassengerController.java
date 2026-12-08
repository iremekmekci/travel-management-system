package com.swe212.travelmanagement.controller;

import com.swe212.travelmanagement.dto.PassengerDto;
import com.swe212.travelmanagement.service.PassengerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@Controller
@RequestMapping("/passengers")
@RequiredArgsConstructor
public class PassengerController {

    private final PassengerService passengerService;

    @GetMapping({"", "/list"})
    public String list(Model model) {
        model.addAttribute("passengers", passengerService.findAll());
        return "passengers/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("passenger", new PassengerDto());
        return "passengers/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("passenger", passengerService.findById(id));
        return "passengers/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute PassengerDto dto) throws IOException {
        passengerService.save(dto);
        return "redirect:/passengers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        passengerService.delete(id);
        return "redirect:/passengers";
    }

    @PostMapping("/{id}/upload")
    public String uploadImage(@PathVariable Integer id, @ModelAttribute PassengerDto dto) throws IOException {
        dto.setId(id);
        PassengerDto existing = passengerService.findById(id);
        dto.setName(existing.getName());
        dto.setAddress(existing.getAddress());
        dto.setTelephone(existing.getTelephone());
        dto.setImagePath(existing.getImagePath());
        passengerService.save(dto);
        return "redirect:/passengers";
    }
}
