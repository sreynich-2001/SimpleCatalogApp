package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.example.demo.model.Product;

@Service
public class ProductService {

    private List<Product> productList = new ArrayList<>();

    // 一覧取得
    public List<Product> getAllProducts() {
        return productList;
    }

    // 追加
    public void addProduct(Product product) {
        productList.add(product);
    }

    // 削除（indexで削除）
    public void deleteProduct(int index) {
        if (index >= 0 && index < productList.size()) {
            productList.remove(index);
        }
    }
}
