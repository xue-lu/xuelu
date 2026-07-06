package com.glht.smartshop.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.glht.smartshop.entity.Product;
import com.glht.smartshop.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductMapper productMapper;

    public PageInfo<Product> findPage(int pageNum, int pageSize,
                                      Integer catId, String name,
                                      Double minPrice, Double maxPrice) {
        PageHelper.startPage(pageNum, pageSize);
        List<Product> list = productMapper.findByCondition(catId, name, minPrice, maxPrice);
        return new PageInfo<>(list);
    }

    public Product getProductById(Integer id) {
        return productMapper.findById(id);
    }

    public void addProduct(Product product) {
        productMapper.insert(product);
    }

    public void updateProduct(Product product) {
        productMapper.update(product);
    }

    public void deleteProduct(Integer id) {
        productMapper.deleteById(id);
    }
}