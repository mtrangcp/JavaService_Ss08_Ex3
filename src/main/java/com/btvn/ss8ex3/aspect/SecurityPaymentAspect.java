package com.btvn.ss8ex3.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
@Slf4j
public class SecurityPaymentAspect {

    private HttpServletRequest getCurrentRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            return attributes.getRequest();
        }
        throw new IllegalStateException("Không tìm thấy HTTP Request hiện tại!");
    }


    @Before("@annotation(com.btvn.ss8ex3.annotation.RequireOtp)")
    public void verifyOtp() {
        HttpServletRequest request = getCurrentRequest();
        String otpHeader = request.getHeader("X-OTP");

        log.info("[AOP OTP Guard] Đang kiểm tra mã OTP từ Header...");

        if (otpHeader == null || !otpHeader.equals("123456")) {
            log.error("[AOP OTP Guard] Xác thực OTP thất bại! Mã OTP gửi lên: {}", otpHeader);
            throw new SecurityException("Giao dịch bị từ chối: Mã OTP không chính xác hoặc hết hạn.");
        }
        log.info("[AOP OTP Guard] Xác thực OTP thành công.");
    }

    @Before("@annotation(com.btvn.ss8ex3.annotation.RequireManagerApproval)")
    public void verifyManagerRole() {
        HttpServletRequest request = getCurrentRequest();
        String roleHeader = request.getHeader("X-Role");

        log.info("[AOP Security Guard] Đang kiểm tra quyền hạn của người yêu cầu hoàn tiền...");

        if (roleHeader == null || !"MANAGER".equalsIgnoreCase(roleHeader)) {
            log.error("[AOP Security Guard] Từ chối hoàn tiền! Quyền hạn gửi lên: {}", roleHeader);
            throw new SecurityException("Lỗi bảo mật: Thao tác hoàn tiền yêu cầu quyền MANAGER.");
        }
        log.info("[AOP Security Guard] Quyền MANAGER được xác thực thành công.");
    }
}