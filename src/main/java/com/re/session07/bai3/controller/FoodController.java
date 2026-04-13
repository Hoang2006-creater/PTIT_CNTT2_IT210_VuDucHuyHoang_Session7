package com.re.session07.bai3.controller;

import com.re.session07.bai3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class FoodController {
    private static final List<Food> foodList = new ArrayList<>();
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";
    @GetMapping("/add-food")
    public String showForm() {
        return "add-food";
    }
    @PostMapping("/add-food")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam("price") double price,
            @RequestParam("image") MultipartFile file
    ) {
        // Kiểm tra file rỗng
        if (file.isEmpty()) {
            System.out.println("Lỗi: Chưa chọn file ảnh!");
            return "error";
        }
        String fileName = file.getOriginalFilename();
        if (fileName == null ||
                !(fileName.endsWith(".jpg") ||
                        fileName.endsWith(".png") ||
                        fileName.endsWith(".jpeg"))) {

            System.out.println("Lỗi: File không đúng định dạng!");
            return "error";
        }

        //Kiểm tra giá tiền
        if (price < 0) {
            System.out.println("Lỗi: Giá phải >= 0!");
            return "error";
        }

        try {
            //Lưu file
            File dest = new File(UPLOAD_DIR + fileName);
            file.transferTo(dest);

            // Tạo đối tượng Food
            Food food = new Food(name, category, price, dest.getAbsolutePath());

            // Lưu vào List tĩnh
            foodList.add(food);

            // In ra console
            System.out.println("Đã thêm món:");
            System.out.println("Tên: " + food.getName());
            System.out.println("Danh mục: " + food.getCategory());
            System.out.println("Giá: " + food.getPrice());
            System.out.println("Ảnh: " + food.getImagePath());

            System.out.println("Tổng số món: " + foodList.size());

        } catch (IOException e) {
            e.printStackTrace();
            return "error";
        }

        return "success";
    }
}