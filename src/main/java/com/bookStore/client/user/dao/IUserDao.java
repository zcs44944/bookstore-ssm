package com.bookStore.client.user.dao;

import com.bookStore.commons.beans.User;
import org.apache.ibatis.annotations.Param;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/10
 */
public interface IUserDao {
    int addUser(User user);

    User findUserByNameAndPassword(User user);

    int active(String activeCode);

    int modifyUserInfo(User user);

    User findUserById(Integer id);

    User findEmail(@Param("email") String email);

    User findUsername(@Param("username")String username);
}
