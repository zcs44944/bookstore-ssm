package com.bookStore.admin.order.handler;

import com.bookStore.admin.order.service.IOrderManageService;
import com.bookStore.commons.beans.Order;
import com.bookStore.commons.beans.Orderitem;
import com.bookStore.utils.PageModel;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping("/admin/order")
public class OrderManageHandler {

    @Autowired
    private IOrderManageService orderManageService;

    @RequestMapping("/findOrder.do")
    private String findOrder(@RequestParam(defaultValue = "1") int pageIndex, String id, String receiverName, Model model){


        PageModel pageModel=new PageModel();
        pageModel.setPageIndex(pageIndex);

        int count=orderManageService.findOrderCount(id,receiverName);
        pageModel.setRecordCount(count);

        List<Order> orders=orderManageService.findOrder(id,receiverName,pageModel);
        model.addAttribute("orders",orders);
        model.addAttribute("pageModel",pageModel);
        model.addAttribute("id",id);
        model.addAttribute("receiverName",receiverName);
        return "/admin/orders/list.jsp";
    }

    @RequestMapping("/findOrderById.do")
    private String findOrderById(String id,Model model){

        List<Orderitem> orderitems=orderManageService.findOrderitemById(id);
        model.addAttribute("orderitems",orderitems);
        return "/admin/orders/view.jsp";
    }

    @RequestMapping("/removeOrder.do")
    private String  removeOrder(String id){

        orderManageService.removeOrderById(id);
        return "redirect:/admin/order/findOrder.do";
    }

}
