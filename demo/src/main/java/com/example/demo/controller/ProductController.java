package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.service.ProductService;
import com.example.demo.model.Product;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    // 一覧表示
    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "list";
    }

    // 新規画面
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("product", new Product());
        return "form";
    }

    // 登録
    @PostMapping("/add")
    public String add(@ModelAttribute Product product) {
        productService.addProduct(product);
        return "redirect:/";
    }

    // 削除
    @GetMapping("/delete/{index}")
    public String delete(@PathVariable int index) {
        productService.deleteProduct(index);
        return "redirect:/";
    }
}
