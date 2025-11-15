package com.stu.stock;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.stu.stock.ui.LoginActivity;
import com.stu.stock.ui.MainFunctionalActivity;
import com.stu.stock.util.SecurityUtils;
import com.stu.stock.viewmodel.UserViewModel;

public class MainActivity extends AppCompatActivity {
    private UserViewModel userViewModel;
    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        
        // 测试密码加密和验证
        testPasswordEncryption();
        
        // 初始化ViewModel
        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);
        
        // 检查用户是否已登录
        if (userViewModel.isLoggedIn()) {
            // 用户已登录，跳转到功能主界面
            Intent intent = new Intent(this, MainFunctionalActivity.class);
            startActivity(intent);
            finish(); // 结束当前Activity
        } else {
            // 用户未登录，跳转到登录界面
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish(); // 结束当前Activity
        }
    }
    
    private void testPasswordEncryption() {
        try {
            String password = "test123";
            String hashedPassword = SecurityUtils.hashPassword(password);
            boolean verificationResult = SecurityUtils.verifyPassword(password, hashedPassword);
            
            Log.d(TAG, "Password test - Original: " + password);
            Log.d(TAG, "Password test - Hashed: " + hashedPassword);
            Log.d(TAG, "Password test - Verification: " + verificationResult);
        } catch (Exception e) {
            Log.e(TAG, "Password test failed", e);
        }
    }
}