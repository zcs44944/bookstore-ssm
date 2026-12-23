package com.bookStore.admin.product.service;

import com.bookStore.commons.beans.Order;
import com.bookStore.commons.beans.Orderitem;
import com.bookStore.commons.beans.Product;
import com.bookStore.utils.PageModel;

import java.util.List;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/21
 */
public interface IBookService {

    List<Product> findProduct(PageModel pageModel, Product product, Double minprice, Double maxprice);

    int findProductCount(Product product, Double minprice, Double maxprice);

    Product findProductById(String id);

    int addProduct(Product product);

    int modifyProduct(Product product);

    int removeProductById(String id);

    List<Orderitem> findOrderitemById(String id);

    List<Orderitem> download(String year, String  month);
}
