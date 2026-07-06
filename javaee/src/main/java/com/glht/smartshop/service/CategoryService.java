package com.glht.smartshop.service;

import com.glht.smartshop.entity.Category;
import com.glht.smartshop.mapper.CategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    // ========== 查询所有分类 ==========
    public List<Category> findAll() {
        try {
            List<Category> list = categoryMapper.findAll();
            return list != null ? list : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // ========== 根据 ID 查询 ==========
    public Category findById(Integer id) {
        return categoryMapper.findById(id);
    }

    // ========== 新增分类 ==========
    public void addCategory(Category category) {
        categoryMapper.insert(category);
    }

    // ========== 更新分类 ==========
    public void updateCategory(Category category) {
        categoryMapper.update(category);
    }

    // ========== 删除分类 ==========
    public void deleteCategory(Integer id) {
        categoryMapper.deleteById(id);
    }
}