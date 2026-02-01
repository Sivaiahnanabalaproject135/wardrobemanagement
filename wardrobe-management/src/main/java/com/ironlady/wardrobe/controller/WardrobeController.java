package com.ironlady.wardrobe.controller;

import com.ironlady.wardrobe.entity.WardrobeItem;
import com.ironlady.wardrobe.repository.WardrobeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WardrobeController {

    private final WardrobeRepository wardrobeRepository;

    public WardrobeController(WardrobeRepository wardrobeRepository) {
        this.wardrobeRepository = wardrobeRepository;
    }

    // READ (List)
    @GetMapping("/")
    public String viewWardrobe(Model model) {
        model.addAttribute("items", wardrobeRepository.findAll());
        return "index";
    }

    // CREATE – Show Form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("item", new WardrobeItem());
        return "add-item";
    }

    // CREATE – Save
    @PostMapping("/save")
    public String saveItem(@ModelAttribute("item") WardrobeItem item) {
        wardrobeRepository.save(item);
        return "redirect:/";
    }

    // UPDATE – Show Edit Form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", wardrobeRepository.findById(id).orElseThrow());
        return "edit-item";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        wardrobeRepository.deleteById(id);
        return "redirect:/";
    }
}
