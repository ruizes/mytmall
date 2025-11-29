package com.warframe.mytmall.dao;

import com.warframe.mytmall.pojo.Discount;
import com.warframe.mytmall.pojo.Product;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiscountDAO extends BaseDAO {
    @Override
    <T> void add(T t);

    @Override
    void delete(int id);

    @Override
    <T> void update(T t);

    @Override
    <T> T getById(int id);

    @Override
    <T> List<T> listAll();

    @Override
    <T> List<T> list(int start, int count);

    @Override
    int getTotalNumber();

    List<Product> listProductsByDiscountId(int discountId);

    List<Discount> listActiveDiscounts();

    List<Discount> listDiscountsByProductId(int productId);
}