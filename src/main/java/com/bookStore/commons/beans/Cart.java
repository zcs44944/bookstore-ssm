package com.bookStore.commons.beans;

import java.util.ArrayList;
import java.util.List;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/15
 */
public class Cart {

    private Product key;
    private int value;
    private int count;

    public Product getKey() {
        return key;
    }

    public void setKey(Product key) {
        this.key = key;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "key=" + key +
                ", value=" + value +
                ", count=" + count +
                '}';
    }
}
