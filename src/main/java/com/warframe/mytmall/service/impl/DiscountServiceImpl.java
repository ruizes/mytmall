package com.warframe.mytmall.service.impl;

import com.warframe.mytmall.dao.DiscountDAO;
import com.warframe.mytmall.pojo.Discount;
import com.warframe.mytmall.pojo.Product;
import com.warframe.mytmall.service.DiscountService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service("discountService")
public class DiscountServiceImpl implements DiscountService {

    @Resource
    private DiscountDAO discountDAO;

    @Override
    public void add(Discount discount) {
        discountDAO.add(discount);
    }

    @Override
    public void delete(int id) {
        discountDAO.delete(id);
    }

    @Override
    public void update(Discount discount) {
        discountDAO.update(discount);
    }

    @Override
    public Discount getById(int id) {
        return discountDAO.getById(id);
    }

    @Override
    public List<Discount> listAll() {
        return discountDAO.listAll();
    }

    @Override
    public List<Discount> list(int start, int count) {
        return discountDAO.list(start, count);
    }

    @Override
    public int getTotalNumber() {
        return discountDAO.getTotalNumber();
    }

    @Override
    public List<Product> listProductsByDiscountId(int discountId) {
        return discountDAO.listProductsByDiscountId(discountId);
    }

    @Override
    public List<Discount> listActiveDiscounts() {
        return discountDAO.listActiveDiscounts();
    }

    @Override
    public List<Discount> listDiscountsByProductId(int productId) {
        return discountDAO.listDiscountsByProductId(productId);
    }
}
