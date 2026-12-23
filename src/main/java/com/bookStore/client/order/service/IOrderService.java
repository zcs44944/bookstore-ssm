package com.bookStore.client.order.service;

import com.bookStore.commons.beans.Order;
import com.bookStore.commons.beans.Orderitem;
import com.bookStore.commons.beans.Product;

import java.util.List;
import java.util.Map;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/16
 */
public interface IOrderService {


    int modifyPaystate(String id);

    List<Order> findOrderByUser(Integer id);

    List<Orderitem> findOrderitemById(String id);

    void delOrderById(String id,String flag);

    void creatOrder2(Order order, Map<Product, Integer> cart) throws Exception;


}
