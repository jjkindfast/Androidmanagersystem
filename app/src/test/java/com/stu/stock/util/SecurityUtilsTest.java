package com.stu.stock.util;

import org.junit.Test;
import static org.junit.Assert.*;

public class SecurityUtilsTest {
    
    @Test
    public void testHashPassword() {
        String password = "test123";
        String hashedPassword = SecurityUtils.hashPassword(password);
        
        // 验证哈希后的密码不为空
        assertNotNull(hashedPassword);
        // 验证哈希后的密码长度正确（SHA-256应该是64个字符）
        assertEquals(64, hashedPassword.length());
        // 验证哈希后的密码与原密码不同
        assertNotEquals(password, hashedPassword);
    }
    
    @Test
    public void testVerifyPassword() {
        String password = "test123";
        String hashedPassword = SecurityUtils.hashPassword(password);
        
        // 验证正确的密码能通过验证
        assertTrue(SecurityUtils.verifyPassword(password, hashedPassword));
        
        // 验证错误的密码不能通过验证
        assertFalse(SecurityUtils.verifyPassword("wrongpassword", hashedPassword));
    }
    
    @Test
    public void testHashPasswordConsistency() {
        String password = "test123";
        String hashedPassword1 = SecurityUtils.hashPassword(password);
        String hashedPassword2 = SecurityUtils.hashPassword(password);
        
        // 验证同一密码多次哈希结果一致
        assertEquals(hashedPassword1, hashedPassword2);
    }
}