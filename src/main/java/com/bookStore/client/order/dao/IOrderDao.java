package com.bookStore.client.order.dao;

import com.bookStore.commons.beans.Cart;
import com.bookStore.commons.beans.Order;
import com.bookStore.commons.beans.Orderitem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/16
 */
public interface IOrderDao {
    int creatOrder(Order order);

    int modifyPaystate(String id);

    void addOrderitem(Orderitem orderitem);

    List<Order> findOrderByUser(Integer id);

    List<Orderitem> findOrderitemById(@Param("id") String id);

    int delOrderById(@Param("id") String id);

    int delOrderitemById(@Param("id") String id);

    void modifyProductCount2(Orderitem item);

}
