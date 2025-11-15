package com.stu.stock.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.stu.stock.model.Product;
import com.stu.stock.repository.ProductRepository;

import java.util.List;

public class ProductViewModel extends AndroidViewModel {
    private ProductRepository productRepository;
    private MutableLiveData<List<Product>> allProducts = new MutableLiveData<>();
    private MutableLiveData<Product> currentProduct = new MutableLiveData<>();

    public ProductViewModel(@NonNull Application application) {
        super(application);
        productRepository = new ProductRepository(application);
    }

    public void insertProduct(Product product) {
        productRepository.insertProduct(product, new ProductRepository.ProductCallback() {
            @Override
            public void onProductInserted(long id) {
                // 插入成功后重新加载所有商品
                loadAllProducts();
            }

            @Override
            public void onProductUpdated(int result) {}

            @Override
            public void onProductDeleted(int result) {
                // 删除成功后重新加载所有商品
                loadAllProducts();
            }

            @Override
            public void onProductReceived(Product product) {}
        });
    }

    public void insertProduct(Product product, ProductRepository.ProductCallback callback) {
        productRepository.insertProduct(product, callback);
    }

    public void checkProductCodeExists(String code, ProductRepository.ProductCallback callback) {
        productRepository.getProductByCode(code, callback);
    }

    public void updateProduct(Product product) {
        productRepository.updateProduct(product, new ProductRepository.ProductCallback() {
            @Override
            public void onProductInserted(long id) {}

            @Override
            public void onProductUpdated(int result) {
                // 更新成功后重新加载所有商品
                loadAllProducts();
            }

            @Override
            public void onProductDeleted(int result) {}

            @Override
            public void onProductReceived(Product product) {}
        });
    }

    public void deleteProduct(Product product) {
        productRepository.deleteProduct(product, new ProductRepository.ProductCallback() {
            @Override
            public void onProductInserted(long id) {}

            @Override
            public void onProductUpdated(int result) {}

            @Override
            public void onProductDeleted(int result) {
                // 删除成功后重新加载所有商品
                loadAllProducts();
            }

            @Override
            public void onProductReceived(Product product) {}
        });
    }

    public void getProductById(Long id) {
        productRepository.getProductById(id, new ProductRepository.ProductCallback() {
            @Override
            public void onProductInserted(long id) {}

            @Override
            public void onProductUpdated(int result) {}

            @Override
            public void onProductDeleted(int result) {}

            @Override
            public void onProductReceived(Product product) {
                currentProduct.postValue(product);
            }
        });
    }

    public LiveData<Product> getCurrentProduct() {
        return currentProduct;
    }

    public Product getProductByCode(String code) {
        return productRepository.getProductByCode(code);
    }

    public void loadAllProducts() {
        productRepository.getAllProducts(new ProductRepository.ProductListCallback() {
            @Override
            public void onProductListReceived(List<Product> products) {
                allProducts.postValue(products);
            }
        });
    }

    public LiveData<List<Product>> getAllProducts() {
        loadAllProducts();
        return allProducts;
    }

    public List<Product> getProductsByName(String name) {
        return productRepository.getProductsByName(name);
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.getProductsByCategory(category);
    }
}