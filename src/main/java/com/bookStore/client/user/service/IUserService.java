package com.bookStore.client.user.service;

import com.bookStore.commons.beans.User;

import javax.servlet.http.HttpServletRequest;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/10
 */
public interface IUserService {
    int addUser(User user, HttpServletRequest request);

    User findUserByNameAndPassword(User user);

    int active(String activeCode);

    int modifyUserInfo(User user);

    User findUserById(Integer id);

    User findEmail(String email);

    User findUsername(String username);
}
