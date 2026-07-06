package com.glht.smartshop.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Product {
    private Integer id;
    private String name;
    private String photoUrl;
    private Double price;
    private String descp;
    private Date releaseDate;      // 上架时间，格式 yyyy-MM-dd
    private Integer catId;
    private String categoryName;   // 非数据库字段，用于联查
}