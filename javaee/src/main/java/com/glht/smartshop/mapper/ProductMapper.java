package com.glht.smartshop.mapper;

import com.glht.smartshop.entity.Product;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ProductMapper {

    // 多条件动态查询（使用 XML）
    List<Product> findByCondition(@Param("catId") Integer catId,
                                  @Param("name") String name,
                                  @Param("minPrice") Double minPrice,
                                  @Param("maxPrice") Double maxPrice);

    // 根据 ID 查询
    @Select("SELECT p.*, c.name as category_name FROM product p LEFT JOIN category c ON p.cat_id = c.id WHERE p.id = #{id}")
    Product findById(Integer id);

    // 新增
    @Insert("INSERT INTO product (name, photo_url, price, descp, release_date, cat_id) " +
            "VALUES (#{name}, #{photoUrl}, #{price}, #{descp}, #{releaseDate}, #{catId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Product product);

    // 更新
    @Update("UPDATE product SET name=#{name}, photo_url=#{photoUrl}, price=#{price}, " +
            "descp=#{descp}, release_date=#{releaseDate}, cat_id=#{catId} WHERE id=#{id}")
    void update(Product product);

    // 删除
    @Delete("DELETE FROM product WHERE id = #{id}")
    void deleteById(Integer id);
}