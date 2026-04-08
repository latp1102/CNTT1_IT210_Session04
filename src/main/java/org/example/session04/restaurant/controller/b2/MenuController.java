package org.example.session04.restaurant.controller.b2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@RequestMapping("/b2")
public class MenuController {
    // lỗi ban đầu b2/menu 400
//    @GetMapping("/menu")
//    public String getMenu(@RequestParam("category") String category) {
//        return "menu loai: "+ category;
//    }
    @GetMapping("/menu")
    public String getMenu(@RequestParam(value = "category", required = false, defaultValue = "chay") String category) {
        return "menu loai: " + category;
    }
}
