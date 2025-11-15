package com.stu.stock.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;

import com.stu.stock.R;
import com.stu.stock.viewmodel.UserViewModel;
import com.stu.stock.model.User;
import com.stu.stock.repository.UserRepository;

public class PersonalInfoActivity extends AppCompatActivity {
    private UserViewModel userViewModel;
    private EditText etName, etEmail, etPhone;
    private Button btnSave;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_info);
        
        // 初始化Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        
        // 启用返回按钮
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("个人信息");
        }
        
        // 初始化ViewModel
        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);
        
        // 初始化UI组件
        initUI();
        
        // 加载当前用户信息
        loadUserInfo();
        
        // 设置点击事件
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                savePersonalInfo();
            }
        });
    }
    
    private void initUI() {
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etPhone = findViewById(R.id.et_phone);
        btnSave = findViewById(R.id.btn_save);
    }
    
    private void loadUserInfo() {
        Long currentUserId = userViewModel.getCurrentUserId();
        if (currentUserId != null) {
            userViewModel.getUserById(currentUserId, new UserRepository.UserCallback() {
                @Override
                public void onUserReceived(User user) {
                    runOnUiThread(() -> {
                        if (user != null) {
                            currentUser = user;
                            // 填充用户信息到界面
                            etName.setText(user.getRealName() != null ? user.getRealName() : user.getUsername());
                            etEmail.setText(user.getEmail() != null ? user.getEmail() : "");
                            etPhone.setText(user.getPhone() != null ? user.getPhone() : "");
                        }
                    });
                }
            });
        }
    }
    
    private void savePersonalInfo() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        
        // 验证输入
        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "请填写所有字段", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // 更新用户信息
        if (currentUser != null) {
            currentUser.setRealName(name);
            currentUser.setEmail(email);
            currentUser.setPhone(phone);
            
            userViewModel.updateUser(currentUser);
            Toast.makeText(this, "个人信息保存成功", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "用户信息加载失败", Toast.LENGTH_SHORT).show();
        }
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}