package com.warframe.mytmall.controller;

import com.warframe.mytmall.pojo.Discount;
import com.warframe.mytmall.pojo.Product;
import com.warframe.mytmall.service.DiscountService;
import com.warframe.mytmall.service.ProductService;
import com.warframe.mytmall.util.PageUtil;
import com.warframe.mytmall.util.StringUtil;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Resource;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("admin/discount")
public class DiscountController {

    private Logger logger = Logger.getLogger(DiscountController.class);

    @Resource
    private DiscountService discountService;

    @Resource
    private ProductService productService;

    @RequestMapping(value = "admin_discount_list.do")
    public ModelAndView listDiscount(@RequestParam(value = "pageNum", defaultValue = "1") int pageNum) {
        ModelAndView modelAndView = new ModelAndView("admin/listDiscount");

        Page page = PageUtil.getPage(pageNum);
        page.setTotalRecords(discountService.getTotalNumber());

        List<Discount> discounts = discountService.list(page.getStart(), page.getCount());

        modelAndView.addObject("page", page);
        modelAndView.addObject("discounts", discounts);

        return modelAndView;
    }

    @RequestMapping(value = "admin_discount_add.do", method = RequestMethod.POST)
    public ModelAndView addDiscount(@RequestParam(value = "pageNum", defaultValue = "1") int pageNum,
                                    @RequestParam("name") String name,
                                    @RequestParam("startTime") Date startTime,
                                    @RequestParam("endTime") Date endTime,
                                    @RequestParam("discountRate") float discountRate,
                                    @RequestParam("productIds") String productIds) {

        Discount discount = new Discount();
        discount.setName(StringUtil.toUTF(name));
        discount.setStartTime(startTime);
        discount.setEndTime(endTime);
        discount.setDiscountRate(discountRate);
        discount.setActive(true);

        discountService.add(discount);

        // TODO: Add products to discount

        ModelAndView modelAndView = new ModelAndView("redirect:admin_discount_list.do?pageNum=" + pageNum);

        return modelAndView;
    }

    @RequestMapping(value = "admin_discount_ajaxDelete.do", method = RequestMethod.GET)
    @ResponseBody
    public Map<String, Object> deleteDiscount(@RequestParam("did") int did) {
        discountService.delete(did);
        logger.info("删除的折扣id：" + did);

        Map<String, Object> map = new HashMap<>();
        map.put("did", did);
        return map;
    }

    @RequestMapping("admin_discount_preEdit.do")
    public ModelAndView preEditDiscount(@RequestParam("did") int did, @RequestParam(value = "pageNum", defaultValue = "1") int pageNum) {
        Discount discount = discountService.getById(did);
        List<Product> products = productService.listAll();

        logger.info("编辑前的折扣信息：" + discount);

        ModelAndView modelAndView = new ModelAndView("admin/discountPreEdit");
        modelAndView.addObject("discount", discount);
        modelAndView.addObject("products", products);
        modelAndView.addObject("pageNum", pageNum);

        return modelAndView;
    }

    @RequestMapping(value = "admin_discount_edit.do", method = RequestMethod.POST)
    public ModelAndView editDiscount(@RequestParam("did") int did,
                                     @RequestParam(value = "pageNum", defaultValue = "1") int pageNum,
                                     @RequestParam("name") String name,
                                     @RequestParam("startTime") Date startTime,
                                     @RequestParam("endTime") Date endTime,
                                     @RequestParam("discountRate") float discountRate,
                                     @RequestParam("isActive") boolean isActive,
                                     @RequestParam("productIds") String productIds) {

        Discount discount = discountService.getById(did);
        discount.setName(StringUtil.toUTF(name));
        discount.setStartTime(startTime);
        discount.setEndTime(endTime);
        discount.setDiscountRate(discountRate);
        discount.setActive(isActive);

        discountService.update(discount);

        // TODO: Update products in discount

        logger.info("成功修改折扣信息!");

        ModelAndView modelAndView = new ModelAndView("redirect:admin_discount_list.do?pageNum=" + pageNum);

        return modelAndView;
    }

    @RequestMapping("admin_discount_productList.do")
    public ModelAndView listDiscountProducts(@RequestParam("did") int did) {
        Discount discount = discountService.getById(did);
        List<Product> products = discountService.listProductsByDiscountId(did);

        ModelAndView modelAndView = new ModelAndView("admin/listDiscountProducts");
        modelAndView.addObject("discount", discount);
        modelAndView.addObject("products", products);

        return modelAndView;
    }
}
