package com.swe212.travelmanagement.controller;

import com.swe212.travelmanagement.dto.TravelDto;
import com.swe212.travelmanagement.service.BusService;
import com.swe212.travelmanagement.service.PassengerService;
import com.swe212.travelmanagement.service.TravelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/travels")
@RequiredArgsConstructor
public class TravelController {

    private final TravelService travelService;
    private final PassengerService passengerService;
    private final BusService busService;

    @GetMapping({"", "/list"})
    public String list(Model model) {
        model.addAttribute("travels", travelService.findAll());
        return "travels/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("travel", new TravelDto());
        model.addAttribute("passengers", passengerService.findAll());
        model.addAttribute("busses", busService.findAll());
        return "travels/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("travel", travelService.findById(id));
        model.addAttribute("passengers", passengerService.findAll());
        model.addAttribute("busses", busService.findAll());
        return "travels/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute TravelDto dto) {
        travelService.save(dto);
        return "redirect:/travels";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        travelService.delete(id);
        return "redirect:/travels";
    }
}
