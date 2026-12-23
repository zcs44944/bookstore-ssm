package com.bookStore.admin.product.dao;

import com.bookStore.commons.beans.Order;
import com.bookStore.commons.beans.Orderitem;
import com.bookStore.commons.beans.Product;

import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/21
 */
public interface IBookDao {

    List<Product> findProduct(Map map);

    int findProductCount(Map map);

    Product findProductById(@Param("id") String id);

    int addProduct(Product product);

    int modifyProduct(Product product);

    int removeProductById(@Param("id") String id);

    List<Orderitem> findOrdritemById(@Param("id") String id);

    List<Orderitem> download(@Param("year")String year,@Param("month") String month);
}
