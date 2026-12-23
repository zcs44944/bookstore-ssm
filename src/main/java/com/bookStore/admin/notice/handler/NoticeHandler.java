package com.bookStore.admin.notice.handler;

import com.bookStore.admin.notice.service.INoticeService;
import com.bookStore.commons.beans.Notice;
import com.bookStore.utils.PageModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/25
 */
@Controller
@RequestMapping("/admin/notice")
public class NoticeHandler {

    @Autowired
    private INoticeService noticeService;

    @RequestMapping("/findNotice.do")
    public String findNotice(@RequestParam(defaultValue = "1") int pageIndex, Model model){

        PageModel pageModel=new PageModel();
        pageModel.setPageIndex(pageIndex);

        int count=noticeService.findNoticeCount();
        pageModel.setRecordCount(count);


        List<Notice> notices=noticeService.findNotice(pageModel);
        model.addAttribute("notices",notices);
        model.addAttribute("pageModel",pageModel);
        return "/admin/notices/list.jsp";
    }

    @RequestMapping("/modifyNotice.do")
    public  String modifyNotice(Notice notice,String flag,Model model){
        if(flag != null){
            notice=noticeService.findNoticeById(notice.getN_id());
            model.addAttribute("n",notice);
            return "/admin/notices/edit.jsp";
        }else {
            int rows=noticeService.modifyNotice(notice);
            if(rows>0){
                return "redirect:/admin/notice/findNotice.do";
            }else {
                model.addAttribute("message","修改公告失败！");
                return "/admin/notices/error.jsp";
            }


        }
    }

    @RequestMapping("/addNotice.do")
    public String addNotice(Notice notice,Model model){

         int rows=noticeService.addNotice(notice);
         if(rows>0){
             return "redirect:/admin/notice/findNotice.do";
         }else {
             model.addAttribute("message","添加公告失败！");
             return "/admin/notices/error.jsp";
         }
    }

    @RequestMapping("/removeNotice.do")
    public String removeNotice(Integer id,Model model){

        int rows=noticeService.removeNotice(id);
        if(rows>0){
            return "redirect:/admin/notice/findNotice.do";
        }else{
            model.addAttribute("message","删除公告失败！");
            return "/admin/notices/error.jsp";
        }
    }
}
