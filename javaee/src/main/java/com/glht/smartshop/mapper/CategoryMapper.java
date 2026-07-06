package com.glht.smartshop.mapper;

import com.glht.smartshop.entity.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CategoryMapper {

    // ========== 查询所有 ==========
    @Select("SELECT * FROM category ORDER BY id DESC")
    List<Category> findAll();

    // ========== 根据 ID 查询 ==========
    @Select("SELECT * FROM category WHERE id = #{id}")
    Category findById(Integer id);

    // ========== 新增 ==========
    @Insert("INSERT INTO category (name, descp) VALUES (#{name}, #{descp})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Category category);

    // ========== 更新 ==========
    @Update("UPDATE category SET name = #{name}, descp = #{descp} WHERE id = #{id}")
    void update(Category category);

    // ========== 删除 ==========
    @Delete("DELETE FROM category WHERE id = #{id}")
    void deleteById(Integer id);
}