package com.bookStore.admin.order.service;

import com.bookStore.admin.order.dao.IOrderManageDao;
import com.bookStore.commons.beans.Order;
import com.bookStore.commons.beans.Orderitem;
import com.bookStore.utils.PageModel;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/25
 */
@Service
public class OrderManageServiceImpl implements IOrderManageService {

    @Resource
    private IOrderManageDao orderManageDao;

    @Override
    public List<Order> findOrder(String id, String receiverName, PageModel pageModel) {

        Map map=new HashMap();
        map.put("start",pageModel.getFirstLimitParam());
        map.put("pageSize",pageModel.getPageSize());
        map.put("id",id);
        map.put("receiverName",receiverName);
        return orderManageDao.findOrder(map);
    }

    @Override
    public int findOrderCount(String id, String receiverName) {
        return orderManageDao.findOrderCount(id,receiverName);
    }


    @Override
    public List<Orderitem> findOrderitemById(String id) {
        return orderManageDao.findOrderitemById(id);
    }

    @Override
    public void removeOrderById(String id) {

        orderManageDao.removeOrderById(id);
        orderManageDao.removeOrderitemById(id);
    }

}
