package com.bookStore.admin.admin.dao;

import com.bookStore.commons.beans.User;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/19
 */
public interface IAdminDao {

    User findUserByNameAndPassword(User user);
}
