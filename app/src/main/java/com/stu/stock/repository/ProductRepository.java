package com.stu.stock.repository;

import android.content.Context;

import com.stu.stock.dao.ProductDao;
import com.stu.stock.db.AppDatabase;
import com.stu.stock.model.Product;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProductRepository {
    private ProductDao productDao;
    private ExecutorService executorService;

    public ProductRepository(Context context) {
        AppDatabase database = AppDatabase.getDatabase(context);
        productDao = database.productDao();
        executorService = Executors.newFixedThreadPool(4);
    }

    public void insertProduct(Product product, ProductCallback callback) {
        executorService.execute(() -> {
            long id = productDao.insertProduct(product);
            if (callback != null) {
                callback.onProductInserted(id);
            }
        });
    }

    public void insertProduct(Product product) {
        executorService.execute(() -> productDao.insertProduct(product));
    }

    public void updateProduct(Product product, ProductCallback callback) {
        executorService.execute(() -> {
            int result = productDao.updateProduct(product);
            if (callback != null) {
                callback.onProductUpdated(result);
            }
        });
    }

    public void updateProduct(Product product) {
        executorService.execute(() -> productDao.updateProduct(product));
    }

    public void deleteProduct(Product product, ProductCallback callback) {
        executorService.execute(() -> {
            int result = productDao.deleteProduct(product);
            if (callback != null) {
                callback.onProductDeleted(result);
            }
        });
    }

    public void deleteProduct(Product product) {
        executorService.execute(() -> productDao.deleteProduct(product));
    }

    public void getProductById(Long id, ProductCallback callback) {
        executorService.execute(() -> {
            Product product = productDao.getProductById(id);
            if (callback != null) {
                callback.onProductReceived(product);
            }
        });
    }

    public Product getProductById(Long id) {
        return productDao.getProductById(id);
    }

    public void getProductByCode(String code, ProductCallback callback) {
        executorService.execute(() -> {
            Product product = productDao.getProductByCode(code);
            if (callback != null) {
                callback.onProductReceived(product);
            }
        });
    }

    public Product getProductByCode(String code) {
        return productDao.getProductByCode(code);
    }

    public void getAllProducts(ProductListCallback callback) {
        executorService.execute(() -> {
            List<Product> products = productDao.getAllProducts();
            if (callback != null) {
                callback.onProductListReceived(products);
            }
        });
    }

    public List<Product> getAllProducts() {
        return productDao.getAllProducts();
    }

    public void getProductsByName(String name, ProductListCallback callback) {
        executorService.execute(() -> {
            List<Product> products = productDao.getProductsByName(name);
            if (callback != null) {
                callback.onProductListReceived(products);
            }
        });
    }

    public List<Product> getProductsByName(String name) {
        return productDao.getProductsByName(name);
    }

    public void getProductsByCategory(String category, ProductListCallback callback) {
        executorService.execute(() -> {
            List<Product> products = productDao.getProductsByCategory(category);
            if (callback != null) {
                callback.onProductListReceived(products);
            }
        });
    }

    public List<Product> getProductsByCategory(String category) {
        return productDao.getProductsByCategory(category);
    }

    // 回调接口
    public interface ProductCallback {
        void onProductInserted(long id);
        void onProductUpdated(int result);
        void onProductDeleted(int result);
        void onProductReceived(Product product);
    }

    public interface ProductListCallback {
        void onProductListReceived(List<Product> products);
    }
}