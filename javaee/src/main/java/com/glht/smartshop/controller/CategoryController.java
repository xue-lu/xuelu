package com.glht.smartshop.controller;

import com.glht.smartshop.entity.Category;
import com.glht.smartshop.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // ========== 分类列表 ==========
    @GetMapping("/list")
    public String list(Model model) {
        List<Category> categories = categoryService.findAll();
        model.addAttribute("categories", categories);
        return "category/list";
    }

    // ========== 跳转到添加分类页面 ==========
    @GetMapping("/add")
    public String addPage() {
        return "category/add";
    }

    // ========== 保存分类（新增） ==========
    @PostMapping("/save")
    public String save(@RequestParam String name,
                       @RequestParam(required = false) String descp) {
        Category category = new Category();
        category.setName(name);
        category.setDescp(descp);
        categoryService.addCategory(category);
        return "redirect:/category/list";
    }

    // ========== 跳转到编辑分类页面 ==========
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Category category = categoryService.findById(id);
        model.addAttribute("category", category);
        return "category/add";
    }

    // ========== 更新分类 ==========
    @PostMapping("/update")
    public String update(@RequestParam Integer id,
                         @RequestParam String name,
                         @RequestParam(required = false) String descp) {
        Category category = new Category();
        category.setId(id);
        category.setName(name);
        category.setDescp(descp);
        categoryService.updateCategory(category);
        return "redirect:/category/list";
    }

    // ========== 删除分类 ==========
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        categoryService.deleteCategory(id);
        return "redirect:/category/list";
    }
}