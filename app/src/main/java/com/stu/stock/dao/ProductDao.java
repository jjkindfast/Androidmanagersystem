package com.stu.stock.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.stu.stock.model.Product;

import java.util.List;

@Dao
public interface ProductDao {
    @Query("SELECT * FROM products")
    List<Product> getAllProducts();

    @Query("SELECT * FROM products WHERE id = :id LIMIT 1")
    Product getProductById(Long id);

    @Query("SELECT * FROM products WHERE code = :code LIMIT 1")
    Product getProductByCode(String code);

    @Query("SELECT * FROM products WHERE name LIKE '%' || :name || '%'")
    List<Product> getProductsByName(String name);

    @Query("SELECT * FROM products WHERE category = :category")
    List<Product> getProductsByCategory(String category);

    @Insert
    long insertProduct(Product product);

    @Update
    int updateProduct(Product product);

    @Delete
    int deleteProduct(Product product);
}