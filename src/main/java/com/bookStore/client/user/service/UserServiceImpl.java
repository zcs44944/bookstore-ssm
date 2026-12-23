package com.bookStore.client.user.service;

import com.bookStore.client.user.dao.IUserDao;
import com.bookStore.commons.beans.User;
import com.bookStore.utils.MailUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.mail.MessagingException;
import javax.servlet.http.HttpServletRequest;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/10
 */
@Service
public class UserServiceImpl implements IUserService {
    @Resource
    private IUserDao userDao;
    @Override
    public int addUser(User user, HttpServletRequest request) {
        int rows=0;
       /* String emailMsg="请点击<a href='http://localhost:8080/"+request.getContextPath()+"/client/user/active.do?activeCode="+user.getActiveCode()+" '>激活</a>你的账号";*/
        String emailMsg="请点击<a href='http://localhost:8080/bookStore_war/client/user/active.do?activeCode="+user.getActiveCode()+" '>激活</a>你的账号";
        try {
            MailUtils.sendMail(user.getEmail(),emailMsg);
            rows=userDao.addUser(user);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
        return rows;
    }

    @Override
    public User findUserByNameAndPassword(User user) {
        return userDao.findUserByNameAndPassword(user);
    }

    @Override
    public int active(String activeCode) {

        return userDao.active(activeCode);
    }

    @Override
    public int modifyUserInfo(User user) {
        return userDao.modifyUserInfo(user);
    }

    @Override
    public User findUserById(Integer id) {
        return userDao.findUserById(id);
    }

    @Override
    public User findEmail(String email) {
        return userDao.findEmail(email);
    }

    @Override
    public User findUsername(String username) {
        return userDao.findUsername(username);
    }
}
