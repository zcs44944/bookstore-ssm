package com.bookStore.client.user.handler;

import com.bookStore.client.user.service.IUserService;
import com.bookStore.commons.beans.User;
import com.bookStore.utils.ActiveCodeUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/10
 */
@Controller
@RequestMapping("/client/user")
public class UserHandler {
    @Autowired
    private IUserService userService;

    @RequestMapping("/register.do")
    public String register(User user, String checkCode, HttpSession session, HttpServletRequest request)  {
        String checkcode_session= (String) session.getAttribute("checkcode_session");
        if(checkCode.equals(checkcode_session)){
              String activeCode= ActiveCodeUtils.createActiveCode();
              user.setActiveCode(activeCode);
              int rows=userService.addUser(user,request);
              if(rows>0){
                  return "/client/registersuccess.jsp";
              }else{
                  request.setAttribute("fail","注册失败，请重试！");
                  return "/client/register.jsp";
              }
        }else{
            request.setAttribute("check_fail","验证码错误，请重新输入！");
            return "/client/register.jsp";
        }
    }

    @RequestMapping("/myAccount.do")
    public String myAccount(HttpSession session, Model model,HttpServletRequest request){
        User user= (User) session.getAttribute("user");
        if(user==null){
            user=autologin(request);
            if(user!=null){
                session.setAttribute("user",user);
                return "/client/myAccount.jsp";
            }else{
                model.addAttribute("message","你还未登录，请先登录！");
                return "/client/login.jsp";
            }
        }else{
            return "/client/myAccount.jsp";
        }
    }



    @RequestMapping("/login.do")
    public String login(User user, Model model, String remember, String autologin, HttpSession session,HttpServletRequest request,  HttpServletResponse response){
        user=userService.findUserByNameAndPassword(user);
        if(user!=null){
            if(user.getState()==1){
                if("1".equals(autologin)){
                    addCookie(autologin,user,request,response);
                }else if("1".equals(remember)){
                    addCookie(autologin,user,request,response);
                }
                session.setAttribute("user",user);
                return "/client/myAccount.jsp";
            }else {
                model.addAttribute("message","请激活账户后再登陆！");
                return "/client/login.jsp";
            }

        }else{
            model.addAttribute("message","账户或密码不正确，请重新登陆！");
            return "/client/login.jsp";
        }
    }



    @RequestMapping("/active.do")
    public String active(String activeCode){
        int rows=userService.active(activeCode);
        if(rows>0){
            return "/client/activesuccess.jsp";
        }else{
            return "/client/activeFail.jsp";
        }

    }

    @RequestMapping("/modifyUserInfo.do")
    public String modifyUserInfo(User user,Model model,HttpSession session){

            int rows=userService.modifyUserInfo(user);
            if(rows>0){
                model.addAttribute("message","修改成功，请重新登陆！");
                return "/client/login.jsp";
            }else{
                model.addAttribute("error","修改用户信息失败！");
                return "/client/modifyuserinfo.jsp";
            }
    }

    @RequestMapping("/logout.do")
    public String logout(HttpSession session,HttpServletRequest request,HttpServletResponse response){
        session.removeAttribute("user");
        Cookie cookie1 =new Cookie("bookstore_username",null);
        cookie1.setMaxAge(0);
        cookie1.setPath(request.getContextPath()+"/");
        response.addCookie(cookie1);
        Cookie cookie2 =new Cookie("bookstore_password",null);
        cookie2.setMaxAge(0);
        cookie2.setPath(request.getContextPath()+"/");
        response.addCookie(cookie2);
        return "/client/login.jsp";
    }

    @RequestMapping("/findEmail.do")
    @ResponseBody
    public String findEmail(String email){
        User user=userService.findEmail(email);
        if(user!=null){
            return "exist";
        }else{
            return null;
        }
    }

    @RequestMapping("/findUsername.do")
    @ResponseBody
    public String findUsername(String username){
        User user=userService.findUsername(username);
        if(user!=null){
            return "exist";
        }else{
            return null;
        }
    }

    private void addCookie(String autologin, User user, HttpServletRequest request, HttpServletResponse response) {

        try {
            Cookie cookie1= null;
            cookie1 = new Cookie("bookstore_username", URLEncoder.encode(user.getUsername(),"utf-8"));
            cookie1.setMaxAge(60*60*24*6);
            cookie1.setPath(request.getContextPath()+"/");
            response.addCookie(cookie1);
            if("1".equals(autologin)){
                Cookie cookie2=new Cookie("bookstore_password",URLEncoder.encode(user.getPassword(),"utf-8"));
                cookie2.setMaxAge(60*60*24*6);
                cookie2.setPath(request.getContextPath()+"/");
                response.addCookie(cookie2);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }

    }

    private User autologin(HttpServletRequest request) {

        String username=null;
        String password=null;
        User user=new User();
        Cookie[] cookies=request.getCookies();
        for(Cookie cookie:cookies){
            try {
                if("bookstore_username".equals(cookie.getName())) {
                    username = URLDecoder.decode(cookie.getValue(), "utf-8");
                }
                if("bookstore_password".equals(cookie.getName())) {
                    password = URLDecoder.decode(cookie.getValue(), "utf-8");
                }
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
            }
        }
        user.setUsername(username);
        user.setPassword(password);
        return userService.findUserByNameAndPassword(user);
    }

}
