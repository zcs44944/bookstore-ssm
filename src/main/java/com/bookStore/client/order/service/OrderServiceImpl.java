package com.bookStore.client.order.service;

import com.bookStore.client.order.dao.IOrderDao;
import com.bookStore.commons.beans.Order;
import com.bookStore.commons.beans.Orderitem;
import com.bookStore.commons.beans.Product;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/16
 */
@Service
public class OrderServiceImpl implements IOrderService {

    @Resource
    private IOrderDao orderDao;

    @Override
    public int modifyPaystate(String id) {
        return orderDao.modifyPaystate(id);
    }

    @Override
    public List<Order> findOrderByUser(Integer id) {
        return orderDao.findOrderByUser(id);
    }

    @Override
    public List<Orderitem> findOrderitemById(String id) {
        return orderDao.findOrderitemById(id);
    }

    @Override
    public void delOrderById( String id,String flag) {

        if(flag == null){
            List<Orderitem> orderitems=orderDao.findOrderitemById(id);
            for (Orderitem orderitem:orderitems){
                orderitem.setBuynum(-orderitem.getBuynum());
                orderDao.modifyProductCount2(orderitem);
            }
        }
         orderDao.delOrderById(id);
         orderDao.delOrderitemById(id);
    }

    @Override
    public void creatOrder2(Order order, Map<Product, Integer> cart) throws Exception {
        for(Product p:cart.keySet()){
            Orderitem item = new Orderitem();
            item.setProduct(p);
            item.setOrder(order);
            item.setBuynum(cart.get(p));
            orderDao.modifyProductCount2(item);
            orderDao.addOrderitem(item);
        }
        /*if(1 == 1){
            throw new Exception("1111111");
        }*/
        orderDao.creatOrder(order);
    }



}
