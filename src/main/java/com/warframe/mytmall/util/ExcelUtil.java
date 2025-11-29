package com.warframe.mytmall.util;

import com.warframe.mytmall.pojo.Product;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Excel工具类，用于处理Excel文件的读取操作
 * Created by warframe on 2025/11/30
 */
public class ExcelUtil {

    /**
     * 读取Excel文件，解析成Product列表
     * @param file Excel文件
     * @return Product列表
     * @throws IOException 读取文件异常
     */
    public static List<Product> readExcel(MultipartFile file) throws IOException {
        List<Product> productList = new ArrayList<>();
        Workbook workbook = getWorkbook(file);
        
        if (workbook == null) {
            throw new IOException("无法解析的Excel文件");
        }

        // 获取第一个工作表
        Sheet sheet = workbook.getSheetAt(0);
        if (sheet == null) {
            return productList;
        }

        // 获取行数
        int rowCount = sheet.getPhysicalNumberOfRows();
        
        // 遍历行(从第2行开始，因为第1行是标题)
        for (int rowNum = 1; rowNum < rowCount; rowNum++) {
            Row row = sheet.getRow(rowNum);
            if (row == null) {
                continue;
            }

            // 解析每一行数据
            Product product = parseRowToProduct(row);
            if (product != null) {
                productList.add(product);
            }
        }

        workbook.close();
        return productList;
    }

    /**
     * 根据文件类型获取Workbook对象
     * @param file Excel文件
     * @return Workbook对象
     * @throws IOException 读取文件异常
     */
    private static Workbook getWorkbook(MultipartFile file) throws IOException {
        Workbook workbook = null;
        InputStream inputStream = file.getInputStream();
        String fileName = file.getOriginalFilename();
        
        if (fileName.endsWith(".xls")) {
            // Excel 2003及以前版本
            workbook = new HSSFWorkbook(inputStream);
        } else if (fileName.endsWith(".xlsx")) {
            // Excel 2007及以后版本
            workbook = new XSSFWorkbook(inputStream);
        }
        
        return workbook;
    }

    /**
     * 将一行数据解析成Product对象
     * @param row Excel行数据
     * @return Product对象
     */
    private static Product parseRowToProduct(Row row) {
        Product product = new Product();
        
        // 获取单元格数据(假设Excel列顺序为:分类ID,商品名称,副标题,原始价格,优惠价格,库存)
        Cell cell = row.getCell(0); // 分类ID
        if (cell != null) {
            cell.setCellType(CellType.NUMERIC);
            int categoryId = (int) cell.getNumericCellValue();
            // 这里只设置分类ID，实际分类对象需要后续处理
            // product.setCategory(category);
            product.setCategory(new com.warframe.mytmall.pojo.Category());
            product.getCategory().setId(categoryId);
        }

        cell = row.getCell(1); // 商品名称
        if (cell != null) {
            cell.setCellType(CellType.STRING);
            product.setName(cell.getStringCellValue());
        }

        cell = row.getCell(2); // 副标题
        if (cell != null) {
            cell.setCellType(CellType.STRING);
            product.setSubTitle(cell.getStringCellValue());
        }

        cell = row.getCell(3); // 原始价格
        if (cell != null) {
            cell.setCellType(CellType.NUMERIC);
            product.setOriginalPrice((float) cell.getNumericCellValue());
        }

        cell = row.getCell(4); // 优惠价格
        if (cell != null) {
            cell.setCellType(CellType.NUMERIC);
            product.setPromotePrice((float) cell.getNumericCellValue());
        }

        cell = row.getCell(5); // 库存
        if (cell != null) {
            cell.setCellType(CellType.NUMERIC);
            product.setStock((int) cell.getNumericCellValue());
        }

        // 设置创建时间
        product.setCreateDate(new java.util.Date());

        return product;
    }
}