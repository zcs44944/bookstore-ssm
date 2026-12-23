package com.bookStore.client.order.handler;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.bookStore.client.order.service.IOrderService;
import com.bookStore.client.product.service.IProductService;
import com.bookStore.commons.beans.*;
import com.bookStore.utils.ActiveCodeUtils;
import com.bookStore.utils.AlipayConfig;
import com.bookStore.utils.IdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.*;

@Controller
@RequestMapping("/client/order")
public class OrderHandler {

    @Autowired
    private IOrderService orderService;
    private IProductService productService;

    @RequestMapping("/order.do")
    private String order(HttpSession session, Model model){

        User user= (User) session.getAttribute("user");
        Map<Product,Integer> cart= (Map<Product, Integer>) session.getAttribute("cart");
        if(user!=null && cart !=null){
            return "/client/order.jsp";
        }else if(user == null || user.equals("")){
            model.addAttribute("message","您还未登陆，请登陆后再结帐！");
            return "/client/login.jsp";
        }else {
            model.addAttribute("cart_error","购物车为空，请添加商品后再结账！");
            return "/client/cart.jsp";
        }
    }

    @RequestMapping("/createOrder.do")
    public String createOrder(Order order,HttpSession session,Model model) throws Exception {

        User user= (User) session.getAttribute("user");
        order.setUser(user);
        order.setId(IdUtils.getUUID());
        Map<Product,Integer> cart= (Map<Product, Integer>) session.getAttribute("cart");
        orderService.creatOrder2(order,cart);
        session.removeAttribute("cart");
        model.addAttribute("order",order);
        return "/client/confirm.jsp";
    }

    @RequestMapping("/pay.do")
    public void pay(String id, String money, HttpServletResponse response) throws AlipayApiException, IOException {

        //获得初始化的AlipayClient
        AlipayClient alipayClient = new DefaultAlipayClient(AlipayConfig.gatewayUrl, AlipayConfig.app_id, AlipayConfig.merchant_private_key, "json", AlipayConfig.charset, AlipayConfig.alipay_public_key, AlipayConfig.sign_type);

        //设置请求参数
        AlipayTradePagePayRequest alipayRequest = new AlipayTradePagePayRequest();
        alipayRequest.setReturnUrl(AlipayConfig.return_url);
        alipayRequest.setNotifyUrl(AlipayConfig.notify_url);

        //商户订单号，商户网站订单系统中唯一订单号，必填
        String out_trade_no = id;
        //付款金额，必填
        String total_amount = money;
        //订单名称，必填
        String subject =id;
        //商品描述，可空
        String body ="";

        alipayRequest.setBizContent("{\"out_trade_no\":\""+ out_trade_no +"\","
                + "\"total_amount\":\""+ total_amount +"\","
                + "\"subject\":\""+ subject +"\","
                + "\"body\":\""+ body +"\","
                + "\"product_code\":\"FAST_INSTANT_TRADE_PAY\"}");

        //请求
        String result = alipayClient.pageExecute(alipayRequest).getBody();
        response.setContentType("text/html");
        //输出
        response.getWriter().print(result);

    }

    @RequestMapping("paysuccess.do")
    public String paysuccess(HttpServletRequest request) throws Exception {

        //获取支付宝GET过来反馈信息
        Map<String,String> params = new HashMap<String,String>();
        Map<String,String[]> requestParams = request.getParameterMap();
        for (Iterator<String> iter = requestParams.keySet().iterator(); iter.hasNext();) {
            String name = (String) iter.next();
            String[] values = (String[]) requestParams.get(name);
            String valueStr = "";
            for (int i = 0; i < values.length; i++) {
                valueStr = (i == values.length - 1) ? valueStr + values[i]
                        : valueStr + values[i] + ",";
            }
            //乱码解决，这段代码在出现乱码时使用
            valueStr = new String(valueStr.getBytes("ISO-8859-1"), "utf-8");
            params.put(name, valueStr);
        }

        boolean signVerified = AlipaySignature.rsaCheckV1(params, AlipayConfig.alipay_public_key, AlipayConfig.charset, AlipayConfig.sign_type); //调用SDK验证签名

        //——请在这里编写您的程序（以下代码仅作参考）——
        if(signVerified) {
            //商户订单号
            String out_trade_no = new String(request.getParameter("out_trade_no").getBytes("ISO-8859-1"),"UTF-8");

            //支付宝交易号
            String trade_no = new String(request.getParameter("trade_no").getBytes("ISO-8859-1"),"UTF-8");

            //付款金额
            String total_amount = new String(request.getParameter("total_amount").getBytes("ISO-8859-1"),"UTF-8");
            orderService.modifyPaystate(out_trade_no);
            return "/client/paysuccess.jsp";
        }else {
            return "/client/fail.jsp";
        }

    }

    @RequestMapping("/findOrderByUser.do")
    public String findOrderByUser(HttpSession session,Model model){

        User user= (User) session.getAttribute("user");
        List<Order> orders=orderService.findOrderByUser(user.getId());
        model.addAttribute("orders",orders);
        return "/client/orderlist.jsp";

    }

    @RequestMapping("/findOrderById.do")
    public String findOrderById(String id,Model model){

         List<Orderitem> orderitems=orderService.findOrderitemById(id);
         model.addAttribute("orderitems",orderitems);
         return "/client/orderInfo.jsp";
    }



    @RequestMapping("/delOrderById.do")
    public String delOrderById(String id,String flag){

        orderService.delOrderById(id,flag);
        return "/client/delOrderSuccess.jsp";

    }


}
