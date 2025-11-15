package com.stu.stock;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.stu.stock.util.SecurityUtils;

public class DebugActivity extends AppCompatActivity {
    private static final String TAG = "DebugActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_debug);
        
        TextView debugText = findViewById(R.id.debug_text);
        
        // 测试密码加密和验证
        String password = "test123";
        String hashedPassword = SecurityUtils.hashPassword(password);
        
        Log.d(TAG, "Original password: " + password);
        Log.d(TAG, "Hashed password: " + hashedPassword);
        Log.d(TAG, "Password length: " + hashedPassword.length());
        
        boolean verificationResult = SecurityUtils.verifyPassword(password, hashedPassword);
        Log.d(TAG, "Verification result: " + verificationResult);
        
        // 显示结果
        String debugInfo = "Original password: " + password + "\n" +
                          "Hashed password: " + hashedPassword + "\n" +
                          "Password length: " + hashedPassword.length() + "\n" +
                          "Verification result: " + verificationResult;
        
        debugText.setText(debugInfo);
    }
}