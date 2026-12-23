package com.bookStore.admin.order.dao;

import com.bookStore.commons.beans.Order;
import com.bookStore.commons.beans.Orderitem;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/25
 */
public interface IOrderManageDao {
    List<Order> findOrder(Map map);

    int findOrderCount(@Param("id") String id,@Param("receiverName") String receiverName);

    Order findOrderById(@Param("id") String id);

    List<Orderitem> findOrderitemById(@Param("id")String id);

    int removeOrderById(@Param("id") String id);

    int removeOrderitemById(@Param("id") String id);
}
