package com.mfeo.cafe.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CategoryController {

    @GetMapping("/category/{slug}")
    public String viewCategory(@PathVariable String slug) {
        return "redirect:/menu?category=" + slug;
    }
}
