package com.jianan.model.dto.user;

import com.jianan.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 用户查询请求类，继承自分页请求类并实现序列化接口
 * 使用了Lombok的@EqualsAndHashCode和@Data注解，自动生成equals、hashCode方法和getter/setter等方法
 */
@EqualsAndHashCode(callSuper = true)  // 生成equals和hashCode方法时，会考虑父类的字段
@Data  // 自动生成getter、setter、toString等方法
public class UserQueryRequest extends PageRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 账号
     */
    private String userAccount;

    /**
     * 简介
     */
    private String userProfile;

    /**
     * 用户角色：user/admin/ban
     */
    private String userRole;

    private static final long serialVersionUID = 1L;
}
