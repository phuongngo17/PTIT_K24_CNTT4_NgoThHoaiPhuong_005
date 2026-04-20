package org.example.hnk24cntt4ngothihoaiphuong005.controller;

import jakarta.validation.Valid;
import org.example.hnk24cntt4ngothihoaiphuong005.dto.AttractionDTO;
import org.example.hnk24cntt4ngothihoaiphuong005.model.Attraction;
import org.example.hnk24cntt4ngothihoaiphuong005.service.AttractionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

@Controller
public class AttractionController {

    private final AttractionService service;

    public AttractionController(AttractionService service) {
        this.service = service;
    }

    @GetMapping({"/", "/home_page"})
    public String list(@RequestParam(required = false) String keyword, Model model) {

        var list = (keyword != null && !keyword.isEmpty())
                ? service.search(keyword)
                : service.getAll();

        model.addAttribute("list", list != null ? list : new ArrayList<>());

        return "list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("attraction", new AttractionDTO());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("attraction") AttractionDTO dto,
                       BindingResult result) throws IOException {

        if (result.hasErrors()) {
            return "form";
        }

        String fileName = null;

        if (dto.getFile() != null && !dto.getFile().isEmpty()) {

            File uploadDir = new File("uploads");
            if (!uploadDir.exists()) uploadDir.mkdirs();

            fileName = dto.getFile().getOriginalFilename();
            dto.getFile().transferTo(new File(uploadDir, fileName));
        }

        Attraction attraction = new Attraction();
        attraction.setId(dto.getId());
        attraction.setName(dto.getName());
        attraction.setLocation(dto.getLocation());
        attraction.setDescription(dto.getDescription());
        attraction.setRating(dto.getRating());
        attraction.setCoverImage(fileName);

        service.save(attraction);

        return "redirect:/home_page";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {

        Attraction a = service.getById(id);

        if (a == null) return "redirect:/home_page";

        AttractionDTO dto = new AttractionDTO();
        dto.setId(a.getId());
        dto.setName(a.getName());
        dto.setLocation(a.getLocation());
        dto.setDescription(a.getDescription());
        dto.setRating(a.getRating());

        model.addAttribute("attraction", dto);

        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/home_page";
    }
}