package org.example;

import java.util.Scanner;

public class ProductManagement {
    private Product[] products = new Product[10];
    private int productCount = 0;


    public void addProduct(Product product) {
        if (productCount >= products.length) {
            throw new IllegalArgumentException("Không thể thêm quá 10 sản phẩm.");
        }


        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductID() == product.getProductID()) {
                throw new IllegalArgumentException("Mã sản phẩm phải là duy nhất.");
            }
        }

        products[productCount++] = product;
        System.out.println("Thêm sản phẩm thành công.");
    }


    public Product getProductByID(int productID) throws ProductNotFoundException {

        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductID() == productID) {
                return products[i];
            }
        }
        throw new ProductNotFoundException("Không tìm thấy sản phẩm với mã " + productID + ".");
    }


    public void updateProductQuantity(int productID, int newQuantity) throws ProductNotFoundException {
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Số lượng phải là số không âm.");
        }

        Product product = getProductByID(productID); // némi
        product.setQuantityInStock(newQuantity);
        System.out.println("Cập nhật số lượng thành công.");
    }
}
