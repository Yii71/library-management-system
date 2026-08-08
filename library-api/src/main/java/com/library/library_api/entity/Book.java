package com.library.library_api.entity;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class Book {
    private Integer id;

    @NotNull(message = "书名不能为空")
    private String title;

    @NotNull(message = "作者不能为空")
    private String author;

    @Min(value = 0, message = "库存不能为负数")
    private Integer stock;

    // 无参构造方法
    public Book() {
    }

    // 有参构造方法
    public Book(Integer id, String title, String author, Integer stock) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.stock = stock;
    }

    // Getter 和 Setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}