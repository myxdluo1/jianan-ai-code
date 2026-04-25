package com.jianan.service;

import com.jianan.model.dto.user.UserQueryRequest;
import com.jianan.model.entity.User;
import com.jianan.model.vo.LoginUserVO;
import com.jianan.model.vo.UserVO;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

/**
 * 用户 服务层。
 *
 * @author jianan
 * @since 2026-03-28
 */
public interface UserService extends IService<User> {
    /**
     * 用户注册
     *
     * @param userAccount   用户账户
     * @param userPassword  用户密码
     * @param checkPassword 校验密码
     * @return 新用户 id
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);

    /**
     * 加密用户密码的方法
     *
     * @param userPassword 用户输入的原始密码
     * @return 加密后的密码字符串
     */
    String getEncryptPassword(String userPassword);

    /**
     * 获取脱敏的已登录用户信息
     *
     * @return
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * 用户登录方法
     *
     * @param userAccount  用户账号
     * @param userPassword 用户密码
     * @param request      HTTP请求对象，用于获取请求相关信息
     * @return 返回登录用户的视图对象(LoginUserVO)，包含用户登录后的相关信息
     */
    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    /**
     * 获取当前登录用户
     *
     * @param request
     * @return
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 用户注销
     *
     * @param request
     * @return
     */
    boolean userLogout(HttpServletRequest request);


    /**
     * 根据User对象获取UserVO对象
     * UserVO（View Object）视图对象，用于前端展示，通常是对User对象的封装或转换
     *
     * @param user User对象，包含用户的基本信息
     * @return UserVO 视图对象，用于前端展示的用户信息
     */
    UserVO getUserVO(User user);

    /**
     * 根据用户列表获取用户视图对象列表
     *
     * @param userList 用户实体列表，包含完整的用户信息
     * @return 用户视图对象列表，用于前端展示，可能只包含部分用户信息
     */
    List<UserVO> getUserVOList(List<User> userList);


    QueryWrapper getQueryWrapper(UserQueryRequest userQueryRequest);
}
