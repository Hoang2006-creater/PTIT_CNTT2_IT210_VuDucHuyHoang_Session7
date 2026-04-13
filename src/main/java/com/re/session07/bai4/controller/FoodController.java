package com.re.session07.bai4.controller;

import com.re.session07.bai3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class FoodController {

    private static List<Food> foodList = new ArrayList<>();
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    @PostMapping("/add-food")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam("price") double price,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes
    ) {
        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Chưa chọn file!");
            return "redirect:/add-food";
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null ||
                !(originalName.endsWith(".jpg") ||
                        originalName.endsWith(".png") ||
                        originalName.endsWith(".jpeg"))) {

            redirectAttributes.addFlashAttribute("error", "Sai định dạng ảnh!");
            return "redirect:/add-food";
        }
        if (price < 0) {
            redirectAttributes.addFlashAttribute("error", "Giá phải >= 0");
            return "redirect:/add-food";
        }

        try {
            String uniqueName = System.currentTimeMillis() + "_" + originalName;

            File dest = new File(UPLOAD_DIR + uniqueName);
            file.transferTo(dest);

            Food food = new Food(name, category, price, dest.getAbsolutePath());

            foodList.add(food);

            redirectAttributes.addFlashAttribute("food", food);
            redirectAttributes.addFlashAttribute("success", "Thêm món thành công!");

            return "redirect:/food-detail";

        } catch (IOException e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Upload thất bại!");
            return "redirect:/add-food";
        }
    }

    @GetMapping("/food-detail")
    public String foodDetail() {
        return "food-detail";
    }
}