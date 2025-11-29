package com.warframe.mytmall.service;

import com.warframe.mytmall.pojo.Discount;
import com.warframe.mytmall.pojo.Product;

import java.util.List;

public interface DiscountService {
    void add(Discount discount);

    void delete(int id);

    void update(Discount discount);

    Discount getById(int id);

    List<Discount> listAll();

    List<Discount> list(int start, int count);

    int getTotalNumber();

    List<Product> listProductsByDiscountId(int discountId);

    List<Discount> listActiveDiscounts();

    List<Discount> listDiscountsByProductId(int productId);
}
