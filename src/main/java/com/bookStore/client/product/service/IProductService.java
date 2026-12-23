package com.bookStore.client.product.service;

import com.bookStore.commons.beans.Notice;
import com.bookStore.commons.beans.Product;
import com.bookStore.utils.PageModel;

import java.util.List;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/14
 */
public interface IProductService {


    int findBookCount(String category);


    List<Product> findBookByCategory(PageModel pageModel, String category);

    Product findProductById(String id);

    List<Product> findProductByName(String name, PageModel pageModel);

    int findProductCount(String name);

    Notice findRecentNotice();

    List<Product> findHotProduct();
}
