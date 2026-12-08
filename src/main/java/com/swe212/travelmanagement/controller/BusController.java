package com.swe212.travelmanagement.controller;

import com.swe212.travelmanagement.dto.BusDto;
import com.swe212.travelmanagement.service.BusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/busses")
@RequiredArgsConstructor
public class BusController {

    private final BusService busService;

    @GetMapping({"", "/list"})
    public String list(Model model) {
        model.addAttribute("busses", busService.findAll());
        return "busses/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("bus", new BusDto());
        return "busses/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("bus", busService.findById(id));
        return "busses/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute BusDto dto) {
        busService.save(dto);
        return "redirect:/busses";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        busService.delete(id);
        return "redirect:/busses";
    }
}
