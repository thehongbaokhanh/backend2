package com.example.backend2.controller;

import com.example.backend2.model.Capital;
import com.example.backend2.service.ICapitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/capitals")
class CapitalViewController {

    @Autowired
    private ICapitalService capitalService;

    @GetMapping
    public String listCapitals(Model model) {
        model.addAttribute("capitals", capitalService.findAll());
        return "index";
    }

    @GetMapping("/{id}")
    public String detailCapital(@PathVariable Long id, Model model) {
        Optional<Capital> capital = capitalService.findById(id);
        if (capital.isPresent()) {
            model.addAttribute("capital", capital.get());
            return "detail";
        }
        return "404";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("capital", new Capital());
        return "create";
    }

    @PostMapping
    public String createCapital(@ModelAttribute Capital capital) {
        capitalService.save(capital);
        return "redirect:/capitals";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Capital> capital = capitalService.findById(id);
        if (capital.isPresent()) {
            model.addAttribute("capital", capital.get());
            return "edit";
        }
        return "404";
    }

    @PostMapping("/update/{id}")
    public String updateCapital(@PathVariable Long id, @ModelAttribute Capital updatedCapital) {
        capitalService.findById(id).ifPresent(capital -> {
            capital.setName(updatedCapital.getName());
            capital.setCountry(updatedCapital.getCountry());
            capital.setArea(updatedCapital.getArea());
            capital.setPopulation(updatedCapital.getPopulation());
            capital.setGdp(updatedCapital.getGdp());
            capital.setDescription(updatedCapital.getDescription());
            capitalService.save(capital);
        });
        return "redirect:/capitals";
    }

    @GetMapping("/delete/{id}")
    public String deleteCapital(@PathVariable Long id) {
        capitalService.delete(id);
        return "redirect:/capitals";
    }

}
