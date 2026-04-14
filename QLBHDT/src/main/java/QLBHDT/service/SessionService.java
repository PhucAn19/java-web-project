package QLBHDT.service;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class SessionService {
    private static final long SESSION_TIMEOUT = 60; // Đơn vị: phút (1 tiếng)

    public void setSessionStartTime(HttpSession session) {
        session.setAttribute("sessionStartTime", LocalDateTime.now());
    }

    public boolean isSessionExpired(HttpSession session) {
        LocalDateTime sessionStartTime = (LocalDateTime) session.getAttribute("sessionStartTime");
        if (sessionStartTime == null) {
            return true; // Không có thời gian bắt đầu, coi như hết hạn
        }
        long minutesElapsed = ChronoUnit.MINUTES.between(sessionStartTime, LocalDateTime.now());
        return minutesElapsed >= SESSION_TIMEOUT;
    }

    public void invalidateSession(HttpSession session) {
        session.invalidate(); // Xóa session khi hết hạn
    }
}
