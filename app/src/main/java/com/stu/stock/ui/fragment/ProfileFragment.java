package com.stu.stock.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import androidx.cardview.widget.CardView;
import com.stu.stock.R;
import com.stu.stock.ui.LoginActivity;
import com.stu.stock.ui.ChangePasswordActivity;
import com.stu.stock.ui.PersonalInfoActivity;
import com.stu.stock.ui.FinanceStatisticsActivity;
import com.stu.stock.viewmodel.UserViewModel;
import com.stu.stock.model.User;
import com.stu.stock.repository.UserRepository;

public class ProfileFragment extends Fragment {
    private UserViewModel userViewModel;
    private TextView tvUsername, tvUserRole;

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        
        // 初始化ViewModel
        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);
        
        // 获取UI组件
        tvUsername = view.findViewById(R.id.tv_username);
        tvUserRole = view.findViewById(R.id.tv_user_role);
        CardView cardChangePassword = view.findViewById(R.id.card_change_password);
        CardView cardPersonalInfo = view.findViewById(R.id.card_personal_info);
        CardView cardFinanceStatistics = view.findViewById(R.id.card_finance_statistics);
        CardView cardLogout = view.findViewById(R.id.card_logout);
        
        // 从数据库加载用户信息
        loadUserInfo();
        
        // 设置按钮点击事件
        cardChangePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 跳转到修改密码界面
                Intent intent = new Intent(getActivity(), ChangePasswordActivity.class);
                startActivity(intent);
            }
        });
        
        cardPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 跳转到修改个人信息界面
                Intent intent = new Intent(getActivity(), PersonalInfoActivity.class);
                startActivity(intent);
            }
        });
        
        cardFinanceStatistics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 跳转到财务统计界面
                Intent intent = new Intent(getActivity(), FinanceStatisticsActivity.class);
                startActivity(intent);
            }
        });
        
        cardLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 退出登录
                handleLogout();
            }
        });
        
        return view;
    }
    
    private void loadUserInfo() {
        // 设置默认值
        tvUserRole.setText("普通用户");
        
        // 获取当前登录用户的ID
        Long currentUserId = userViewModel.getCurrentUserId();
        if (currentUserId != null) {
            // 从数据库获取用户信息
            userViewModel.getUserById(currentUserId, new UserRepository.UserCallback() {
                @Override
                public void onUserReceived(User user) {
                    if (getActivity() != null) {
                        getActivity().runOnUiThread(() -> {
                            if (user != null) {
                                // 显示真实姓名，如果没有则显示用户名
                                String displayName = user.getRealName();
                                if (displayName == null || displayName.isEmpty()) {
                                    displayName = user.getUsername();
                                }
                                tvUsername.setText(displayName);
                            } else {
                                tvUsername.setText("未知用户");
                            }
                        });
                    }
                }
            });
        } else {
            tvUsername.setText("未登录");
        }
    }
    
    private void handleLogout() {
        // 退出登录
        userViewModel.logout();
        
        // 跳转到登录界面
        if (getActivity() != null) {
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            startActivity(intent);
            getActivity().finish();
        }
    }
}