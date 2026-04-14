package QLBHDT.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final SessionInterceptor sessionInterceptor;

    public WebConfig(SessionInterceptor sessionInterceptor) {
        this.sessionInterceptor = sessionInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(sessionInterceptor)
                .addPathPatterns("/ASMadhome", "/qlnd", "/qlsp", "/dtnd", "/dtsp", "/giohang", "/qlhd") // Các trang cần bảo vệ
                .excludePathPatterns("/ASMadlogin", "/ADLOGTEST"); // Loại trừ trang đăng nhập
    }
}
