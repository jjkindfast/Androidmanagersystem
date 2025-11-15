package com.stu.stock.repository;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;

import com.stu.stock.dao.UserDao;
import com.stu.stock.db.AppDatabase;
import com.stu.stock.model.User;
import com.stu.stock.util.SecurityUtils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserRepository {
    private UserDao userDao;
    private ExecutorService executorService;
    private SharedPreferences sharedPreferences;

    // SharedPreferences文件名
    private static final String PREFS_NAME = "StockPrefs";
    // 用户登录状态键名
    private static final String KEY_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_ID = "userId";

    public UserRepository(Context context) {
        AppDatabase database = AppDatabase.getDatabase(context);
        userDao = database.userDao();
        executorService = Executors.newFixedThreadPool(4);
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void insertUser(User user) {
        // 注意：密码应该在调用此方法前就已经加密了
        // 不要在这里再次加密，否则会导致密码被双重加密
        executorService.execute(() -> userDao.insertUser(user));
    }

    public void updateUser(User user) {
        executorService.execute(() -> userDao.updateUser(user));
    }

    public void deleteUser(User user) {
        executorService.execute(() -> userDao.deleteUser(user));
    }

    public void getUserById(Long id, UserCallback callback) {
        executorService.execute(() -> {
            User user = userDao.getUserById(id);
            callback.onUserReceived(user);
        });
    }

    public void getUserByUsername(String username, UserCallback callback) {
        executorService.execute(() -> {
            User user = userDao.getUserByUsername(username);
            callback.onUserReceived(user);
        });
    }

    public void checkUserExists(String username, UserExistsCallback callback) {
        executorService.execute(() -> {
            boolean exists = userDao.checkUserExists(username) > 0;
            callback.onResult(exists);
        });
    }

    public void login(String username, String password, LoginCallback callback) {
        executorService.execute(() -> {
            User user = userDao.getUserByUsername(username);
            if (user != null && SecurityUtils.verifyPassword(password, user.getPassword())) {
                // 保存登录状态
                saveLoginState(true, user.getId());
                callback.onLoginSuccess(user);
            } else {
                callback.onLoginFailure();
            }
        });
    }

    // 修改密码方法
    public void changePassword(Long userId, String newPassword, UpdateCallback callback) {
        executorService.execute(() -> {
            try {
                User user = userDao.getUserById(userId);
                if (user != null) {
                    // 加密新密码
                    String encryptedPassword = SecurityUtils.hashPassword(newPassword);
                    user.setPassword(encryptedPassword);
                    userDao.updateUser(user);
                    callback.onSuccess();
                } else {
                    callback.onError("用户不存在");
                }
            } catch (Exception e) {
                callback.onError("修改密码失败: " + e.getMessage());
            }
        });
    }

    // 验证当前密码是否正确
    public void verifyCurrentPassword(Long userId, String currentPassword, VerifyPasswordCallback callback) {
        executorService.execute(() -> {
            try {
                User user = userDao.getUserById(userId);
                if (user != null && SecurityUtils.verifyPassword(currentPassword, user.getPassword())) {
                    callback.onSuccess();
                } else {
                    callback.onError("当前密码不正确");
                }
            } catch (Exception e) {
                callback.onError("验证密码失败: " + e.getMessage());
            }
        });
    }

    // 保存登录状态
    private void saveLoginState(boolean isLoggedIn, Long userId) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(KEY_LOGGED_IN, isLoggedIn);
        if (userId != null) {
            editor.putLong(KEY_USER_ID, userId);
        }
        editor.apply();
    }

    // 检查用户是否已登录
    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(KEY_LOGGED_IN, false);
    }

    // 获取当前登录用户的ID
    public Long getCurrentUserId() {
        if (isLoggedIn()) {
            return sharedPreferences.getLong(KEY_USER_ID, -1);
        }
        return null;
    }

    // 退出登录
    public void logout() {
        saveLoginState(false, null);
    }

    // 密码加密方法（使用SHA-256）
    public String encryptPassword(String password) {
        return SecurityUtils.hashPassword(password);
    }

    // 验证密码方法
    public boolean verifyPassword(String plainPassword, String encryptedPassword) {
        return SecurityUtils.verifyPassword(plainPassword, encryptedPassword);
    }

    // 回调接口
    public interface UserCallback {
        void onUserReceived(User user);
    }

    public interface UserExistsCallback {
        void onResult(boolean exists);
    }

    public interface LoginCallback {
        void onLoginSuccess(User user);
        void onLoginFailure();
    }

    public interface UpdateCallback {
        void onSuccess();
        void onError(String error);
    }

    public interface VerifyPasswordCallback {
        void onSuccess();
        void onError(String error);
    }
}