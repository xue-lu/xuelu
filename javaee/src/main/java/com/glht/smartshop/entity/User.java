package com.glht.smartshop.entity;

import lombok.Data;

@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private Integer active; // 1可用 0不可用
}