package com.bookStore.admin.admin.service;

import com.bookStore.admin.admin.dao.IAdminDao;
import com.bookStore.commons.beans.User;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/19
 */
@Service
public class AdminServiceImpl implements IAdminService {

    @Resource
    private IAdminDao adminDao;

    @Override
    public User findUserByNameAndPassword(User user) {
        return adminDao.findUserByNameAndPassword(user);
    }
}
