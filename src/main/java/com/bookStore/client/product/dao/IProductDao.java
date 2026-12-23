package com.bookStore.client.product.dao;

import com.bookStore.commons.beans.Notice;
import com.bookStore.commons.beans.Product;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/14
 */
public interface IProductDao {

   

    int findBookCount(@Param("category") String category);


    List<Product> findBookByCategory(Map map);

    Product findProductById(@Param("id") String  id);

    List<Product> findProductByName( Map map);

    int findProductCount(@Param("name") String name);

    Notice selectRecentNotice();

    List<Product> selectHotProduct();
}
