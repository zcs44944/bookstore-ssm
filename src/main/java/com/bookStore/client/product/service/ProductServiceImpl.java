package com.bookStore.client.product.service;

import com.bookStore.client.product.dao.IProductDao;
import com.bookStore.commons.beans.Notice;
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
 * Create Data: 2019/4/14
 */
@Service
public class ProductServiceImpl implements IProductService{

    @Resource
    private IProductDao productDao;

    @Override
    public int findBookCount(String category) {
        return productDao.findBookCount(category);
    }

    @Override
    public List<Product> findBookByCategory(PageModel pageModel, String category) {
        Map map=new HashMap();
        map.put("start",pageModel.getFirstLimitParam());
        map.put("pageSize",pageModel.getPageSize());
        map.put("category",category);
        return productDao.findBookByCategory(map);
    }

    @Override
    public Product findProductById(String id) {
        return productDao.findProductById(id);
    }

    @Override
    public List<Product> findProductByName(String name, PageModel pageModel) {
        Map map =new HashMap();
        map.put("start",pageModel.getFirstLimitParam());
        map.put("pageSize",pageModel.getPageSize());
        map.put("name",name);
        return productDao.findProductByName(map);
    }

    @Override
    public int findProductCount(String name) {

        return productDao.findProductCount(name);
    }

    @Override
    public Notice findRecentNotice() {
        return productDao.selectRecentNotice();
    }

    @Override
    public List<Product> findHotProduct() {
        return productDao.selectHotProduct();
    }


}
