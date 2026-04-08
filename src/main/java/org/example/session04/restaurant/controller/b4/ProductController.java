package org.example.session04.restaurant.controller.b4;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/b4")
public class ProductController {
    @GetMapping("/products")
    public String getAllProducts(@RequestParam("category") String category,
            @RequestParam("limit") Integer limit, ModelMap model) {
        model.addAttribute("category", category)
                .addAttribute("limit", limit)
                .addAttribute("message", "Tìm kiếm thành công");
        return "b4/productList";
    }
}