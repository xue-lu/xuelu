package com.glht.smartshop.mapper;

import com.glht.smartshop.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM t_user WHERE username = #{username}")
    User findByUsername(String username);

    @Select("SELECT r.role FROM t_user_role ur LEFT JOIN t_role r ON ur.role_id = r.id WHERE ur.user_id = #{userId}")
    List<String> findRolesByUserId(Integer userId);

    @Insert("INSERT INTO t_user (username, password, active) VALUES (#{username}, #{password}, #{active})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertUser(User user);

    @Insert("INSERT INTO t_user_role (user_id, role_id) VALUES (#{userId}, #{roleId})")
    void assignRole(@Param("userId") Integer userId, @Param("roleId") Integer roleId);

    // ========== 新增：更新密码 ==========
    @Update("UPDATE t_user SET password = #{password} WHERE username = #{username}")
    void updatePassword(@Param("username") String username, @Param("password") String password);
}