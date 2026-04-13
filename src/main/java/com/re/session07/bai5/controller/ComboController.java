package com.re.session07.bai5.controller;

import com.re.session07.bai5.model.Combo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
public class ComboController {

    private static List<Combo> comboList = new ArrayList<>();
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    @PostMapping("/add-combo")
    public String addCombo(
            @RequestParam("name") String name,
            @RequestParam(value = "items", required = false) List<String> itemList,
            @RequestParam("banner") MultipartFile file,
            RedirectAttributes redirectAttributes
    ) {

        if (itemList == null || itemList.size() < 2) {
            redirectAttributes.addFlashAttribute("error", "Combo phải có ít nhất 2 món!");
            return "redirect:/add-combo";
        }
        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Chưa chọn banner!");
            return "redirect:/add-combo";
        }

        try {
            String uniqueName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            File dest = new File(UPLOAD_DIR + uniqueName);
            file.transferTo(dest);
            Combo combo = new Combo(name, itemList, dest.getAbsolutePath());

            comboList.add(combo);

            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(combo);
            System.out.println("Combo mới: " + json);

            redirectAttributes.addFlashAttribute("success", "Tạo combo thành công!");

            return "redirect:/add-combo";

        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Lỗi khi tạo combo!");
            return "redirect:/add-combo";
        }
    }

    @GetMapping("/add-combo")
    public String showForm() {
        return "add-combo";
    }
}