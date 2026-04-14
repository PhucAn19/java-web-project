package QLBHDT.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Component
public class SessionInterceptor implements HandlerInterceptor {
    private static final long SESSION_TIMEOUT = 120; // 60 phút

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        String requestURI = request.getRequestURI();

        // Kiểm tra nếu user đã đăng nhập mà vẫn vào trang đăng nhập
        if (session != null && session.getAttribute("user") != null && requestURI.equals("/ASMadlogin")) {
            response.sendRedirect("/ASMadhome"); // Chuyển hướng sang trang chính
            return false;
        }

        // Kiểm tra nếu chưa đăng nhập
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("/ASMadlogin?notLoggedIn=true");
            return false;
        }

        // Kiểm tra session có hết hạn không
        LocalDateTime sessionStartTime = (LocalDateTime) session.getAttribute("sessionStartTime");

        if (sessionStartTime != null) {
            long minutesElapsed = ChronoUnit.MINUTES.between(sessionStartTime, LocalDateTime.now());

            if (minutesElapsed >= SESSION_TIMEOUT) {
                session.invalidate();
                response.sendRedirect("/ASMadlogin?sessionExpired=true"); // Chuyển hướng về đăng nhập
                return false;
            }
        }

        return true; // Nếu hợp lệ, tiếp tục xử lý request
    }
}
