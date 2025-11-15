package com.stu.stock.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.stu.stock.model.User;
import com.stu.stock.repository.UserRepository;

public class UserViewModel extends AndroidViewModel {
    private UserRepository userRepository;
    private MutableLiveData<User> currentUser = new MutableLiveData<>();
    private MutableLiveData<Boolean> loginResult = new MutableLiveData<>();

    public UserViewModel(@NonNull Application application) {
        super(application);
        userRepository = new UserRepository(application);
    }

    public void setCurrentUser(User user) {
        currentUser.setValue(user);
    }

    public LiveData<User> getCurrentUser() {
        return currentUser;
    }

    public LiveData<Boolean> getLoginResult() {
        return loginResult;
    }

    public void insertUser(User user) {
        userRepository.insertUser(user);
    }

    public void updateUser(User user) {
        userRepository.updateUser(user);
    }

    public void deleteUser(User user) {
        userRepository.deleteUser(user);
    }

    public void getUserById(Long id, UserRepository.UserCallback callback) {
        userRepository.getUserById(id, callback);
    }

    public void getUserByUsername(String username, UserRepository.UserCallback callback) {
        userRepository.getUserByUsername(username, callback);
    }

    public void checkUserExists(String username, UserRepository.UserExistsCallback callback) {
        userRepository.checkUserExists(username, callback);
    }

    public void login(String username, String password, UserRepository.LoginCallback callback) {
        userRepository.login(username, password, callback);
    }

    // 修改密码方法
    public void changePassword(Long userId, String newPassword, UserRepository.UpdateCallback callback) {
        userRepository.changePassword(userId, newPassword, callback);
    }

    // 验证当前密码是否正确
    public void verifyCurrentPassword(Long userId, String currentPassword, UserRepository.VerifyPasswordCallback callback) {
        userRepository.verifyCurrentPassword(userId, currentPassword, callback);
    }

    // 检查用户是否已登录
    public boolean isLoggedIn() {
        return userRepository.isLoggedIn();
    }

    // 获取当前登录用户的ID
    public Long getCurrentUserId() {
        return userRepository.getCurrentUserId();
    }

    // 退出登录
    public void logout() {
        userRepository.logout();
    }

    // 密码加密方法
    public String encryptPassword(String password) {
        return userRepository.encryptPassword(password);
    }

    // 验证密码方法
    public boolean verifyPassword(String plainPassword, String encryptedPassword) {
        return userRepository.verifyPassword(plainPassword, encryptedPassword);
    }
}