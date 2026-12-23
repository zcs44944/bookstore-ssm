package com.bookStore.admin.order.service;

import com.bookStore.commons.beans.Order;
import com.bookStore.commons.beans.Orderitem;
import com.bookStore.utils.PageModel;

import java.util.List;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/25
 */
public interface IOrderManageService {
    List<Order> findOrder(String id, String receiverName, PageModel pageModel);

    int findOrderCount(String id, String receiverName);

    List<Orderitem> findOrderitemById(String id);

    void removeOrderById(String id);

}
