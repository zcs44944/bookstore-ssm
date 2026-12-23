package com.bookStore.admin.product.service;

import com.bookStore.admin.product.dao.IBookDao;
import com.bookStore.commons.beans.Order;
import com.bookStore.commons.beans.Orderitem;
import com.bookStore.commons.beans.Product;
import com.bookStore.utils.PageModel;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/21
 */
@Service
public class BookServiceImpl implements IBookService {

    @Resource
    private IBookDao bookDao;
    @Override
    public List<Product> findProduct(PageModel pageModel, Product product, Double minprice, Double maxprice) {
        Map map=new HashMap();
        map.put("start",pageModel.getFirstLimitParam());
        map.put("pageSize",pageModel.getPageSize());
        map.put("product",product);
        map.put("minprice",minprice);
        map.put("maxprice",maxprice);
        return bookDao.findProduct(map);
    }

    @Override
    public int findProductCount(Product product, Double minprice, Double maxprice) {

        Map map=new HashMap();
        map.put("product",product);
        map.put("minprice",minprice);
        map.put("maxprice",maxprice);
        return bookDao.findProductCount(map);
    }

    @Override
    public Product findProductById(String id) {
        return bookDao.findProductById(id);
    }

    @Override
    public int addProduct(Product product) {
        return bookDao.addProduct(product);
    }

    @Override
    public int modifyProduct(Product product) {
        return bookDao.modifyProduct(product);
    }

    @Override
    public int removeProductById(String id) {
        return bookDao.removeProductById(id);
    }

    @Override
    public List<Orderitem> findOrderitemById(String id) {
        return bookDao.findOrdritemById(id);
    }

    @Override
    public List<Orderitem> download(String year, String month) {
        return bookDao.download(year,month);
    }


}
