package QLBHDT;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Selenium_AccountTest {
    private WebDriver driver;
	
    @BeforeMethod
    public void setUp() {
        System.setProperty("webdriver.edge.driver", "C:\\Dowload C\\EdgeDriver\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.manage().window().maximize();
    }
    
    @Test
    public void testLoginSuccess() {
        // Truy cập trang đăng nhập
        driver.get("http://localhost:8080/dangnhap");

        // Điền thông tin đăng nhập
        driver.findElement(By.name("usernameOrEmail")).sendKeys("user");
        driver.findElement(By.name("matkhau")).sendKeys("123");

        // Nhấn nút đăng nhập
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Kiểm tra nếu đăng nhập thành công
        Assert.assertTrue(driver.getCurrentUrl().contains("/userhome"));
    }
//
//    @Test
//    public void testLoginFail() {
//        // Truy cập trang đăng nhập
//        driver.get("http://localhost:8080/dangnhap");
//
//        // Điền thông tin sai
//        driver.findElement(By.name("usernameOrEmail")).sendKeys("123@gmail.com");
//        driver.findElement(By.name("matkhau")).sendKeys("wrongmatkhau");
//
//        // Nhấn nút đăng nhập
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Kiểm tra nếu có thông báo lỗi
//        Assert.assertTrue(driver.getCurrentUrl().contains("/dangnhap"));
//    }
//    
//    @Test
//    public void testLogout() {
//        // Đăng nhập
//        driver.get("http://localhost:8080/dangnhap");
//        driver.findElement(By.name("usernameOrEmail")).sendKeys("123@gmail.com");
//        driver.findElement(By.name("matkhau")).sendKeys("oldmatkhau");
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Mở dropdown và nhấn vào "Đăng xuất"
//        driver.findElement(By.cssSelector(".dropdown-toggle")).click();
//        
//        driver.findElement(By.linkText("Đăng xuất")).click();
//
//        // Kiểm tra nếu trang đã chuyển về trang đăng nhập
//        Assert.assertTrue(driver.getCurrentUrl().contains("logout"));
//    }
//    @Test
//    public void testResetmatkhauSuccess() {
//        // Đăng nhập
//        driver.get("http://localhost:8080/dangnhap");
//        driver.findElement(By.name("usernameOrEmail")).sendKeys("123@gmail.com");
//        driver.findElement(By.name("matkhau")).sendKeys("oldmatkhau");
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Truy cập trang profile và đợi trang tải xong
//        driver.get("http://localhost:8080/userhome");
//
//        // Chuyển đến tab đổi mật khẩu
//        driver.findElement(By.linkText("Đổi mật khẩu")).click();
//
//        // Nhập mật khẩu cũ và mới
//        driver.findElement(By.name("oldPass")).sendKeys("oldmatkhau");
//        driver.findElement(By.name("newPass")).sendKeys("newmatkhau");
//        driver.findElement(By.name("confirmPass")).sendKeys("newmatkhau");
//
//        // Nhấn nút đổi mật khẩu
//        driver.findElement(By.cssSelector("form#changematkhauForm button[type='submit']")).click();
//
//        // Kiểm tra nếu người dùng vẫn ở trang profile sau khi đổi mật khẩu
//        Assert.assertTrue(driver.getCurrentUrl().contains("/userhome"));
//    }
//    @Test
//    public void testResetmatkhauFail() {
//        // Đăng nhập
//        driver.get("http://localhost:8080/dangnhap");
//        driver.findElement(By.name("usernameOrEmail")).sendKeys("123@gmail.com");
//        driver.findElement(By.name("matkhau")).sendKeys("newmatkhau");
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Truy cập trang profile và đợi trang tải xong
//        driver.get("http://localhost:8080/userhome");
//
//        // Chuyển đến tab đổi mật khẩu
//        driver.findElement(By.linkText("Đổi mật khẩu")).click();
//
//        // Nhập mật khẩu cũ và mới không khớp
//        driver.findElement(By.name("oldPass")).sendKeys("oldmatkhau");
//        driver.findElement(By.name("newPass")).sendKeys("newmatkhau");
//        driver.findElement(By.name("confirmPass")).sendKeys("wrongConfirmmatkhau");
//
//        // Nhấn nút đổi mật khẩu
//        driver.findElement(By.cssSelector("form#changematkhauForm button[type='submit']")).click();
//        // kiểm tra thông báo
//        WebElement errorMessage = driver.findElement(By.xpath("//p[contains(text(),'Mật khẩu cũ không chính xác')]"));
//        Assert.assertNotNull(errorMessage);
//    }
//    
//    @Test
//    public void testSignUpSuccess() {
//        // Truy cập trang đăng ký
//        driver.get("http://localhost:8080/account/sign-up");
//
//        // Điền thông tin vào form đăng ký
//        driver.findElement(By.name("fullname")).sendKeys("Test User");
//        driver.findElement(By.name("usernameOrEmail")).sendKeys("test@example.com");
//        driver.findElement(By.name("matkhau")).sendKeys("matkhau");
//        driver.findElement(By.name("confirm-matkhau")).sendKeys("matkhau");
//
//        // Click vào nút đăng ký
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Kiểm tra nếu chuyển đến trang đăng nhập
//        Assert.assertTrue(driver.getCurrentUrl().contains("/dangnhap"));
//    }
//    
//    @Test
//    public void testSignUpFail() {
//        // Truy cập trang đăng ký
//        driver.get("http://localhost:8080/account/sign-up");
//
//        // Điền thông tin vào form đăng ký với usernameOrEmail đã tồn tại
//        driver.findElement(By.name("fullname")).sendKeys("Test User");
//        driver.findElement(By.name("usernameOrEmail")).sendKeys("test@example.com"); 
//        driver.findElement(By.name("matkhau")).sendKeys("matkhau");
//        driver.findElement(By.name("confirm-matkhau")).sendKeys("matkhau");
//
//        // Click vào nút đăng ký
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Kiểm tra thông báo lỗi (ví dụ "Tài khoản đã tồn tại")
//        WebElement errorMessage = driver.findElement(By.xpath("//p[contains(text(),'Tài khoản đã tồn tại')]"));
//        Assert.assertNotNull(errorMessage);
//    }
//    
//    @Test
//    public void testForgotmatkhauSuccess() {
//        // Truy cập trang quên mật khẩu
//        driver.get("http://localhost:8080/account/forgot-matkhau");
//
//        // Nhập usernameOrEmail hợp lệ vào form
//        driver.findElement(By.name("usernameOrEmail")).sendKeys("test@example.com");
//
//        // Click vào nút gửi yêu cầu
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Kiểm tra nếu chuyển đến trang xác thực usernameOrEmail
//        //Assert.assertTrue(driver.getCurrentUrl().contains(""));
//    }
//    
//    @Test
//    public void testForgotmatkhauFail() {
//        // Truy cập trang quên mật khẩu
//        driver.get("http://localhost:8080/account/forgot-matkhau");
//
//        // Nhập usernameOrEmail không tồn tại vào form
//        driver.findElement(By.name("usernameOrEmail")).sendKeys("nonexistent@example.com");
//
//        // Click vào nút gửi yêu cầu
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Kiểm tra thông báo lỗi
//        WebElement errorMessage = driver.findElement(By.xpath("//p[contains(text(),'usernameOrEmail không tồn tại')]"));
//        Assert.assertNotNull(errorMessage);
//    }
//    
//    @Test
//    public void testProfileUpdateSuccess() {
//        // Đăng nhập vào hệ thống
//        driver.get("http://localhost:8080/dangnhap");
//        driver.findElement(By.name("usernameOrEmail")).sendKeys("test@example.com");
//        driver.findElement(By.name("matkhau")).sendKeys("matkhau");
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Truy cập trang cập nhật hồ sơ
//        driver.get("http://localhost:8080/userhome");
//        
//        // Kiểm tra nếu đăng nhập thành công
//        Assert.assertTrue(driver.getCurrentUrl().contains("/userhome"));
//
//        // Cập nhật thông tin cá nhân
//        driver.findElement(By.name("fullname")).clear();
//        driver.findElement(By.name("phone")).clear();
//        driver.findElement(By.name("address")).clear();
//
//        driver.findElement(By.name("fullname")).sendKeys("John Doe");
//        driver.findElement(By.name("phone")).sendKeys("123456789");
//        driver.findElement(By.name("address")).sendKeys("123 New Street");
//
//        // Click vào nút "Cập nhật"
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Kiểm tra nếu thông tin đã được cập nhật
//        String updatedName = driver.findElement(By.name("fullname")).getAttribute("value");
//        String updatedPhone = driver.findElement(By.name("phone")).getAttribute("value");
//        String updatedAddress = driver.findElement(By.name("address")).getAttribute("value");
//
//        Assert.assertEquals(updatedName, "John Doe");
//        Assert.assertEquals(updatedPhone, "123456789");
//        Assert.assertEquals(updatedAddress, "123 New Street");
//    }
//    
//    @Test
//    public void testProfileUpdateFail() {
//        // Đăng nhập vào hệ thống
//        driver.get("http://localhost:8080/dangnhap");
//        driver.findElement(By.name("usernameOrEmail")).sendKeys("test@example.com");
//        driver.findElement(By.name("matkhau")).sendKeys("matkhau");
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Truy cập trang cập nhật hồ sơ
//        driver.get("http://localhost:8080/userhome");
//
//        // Cập nhật thông tin cá nhân với số điện thoại không hợp lệ
//        driver.findElement(By.name("fullname")).clear();
//        driver.findElement(By.name("phone")).clear();
//        driver.findElement(By.name("address")).clear();
//
//        driver.findElement(By.name("fullname")).sendKeys("John Doe");
//        driver.findElement(By.name("phone")).sendKeys("1234567891011");
//        driver.findElement(By.name("address")).sendKeys("123 New Street");
//
//        // Click vào nút "Cập nhật"
//        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//        // Kiểm tra thông báo lỗi
//        WebElement errorMessage = driver.findElement(By.xpath("//p[contains(text(),'Số điện thoại không hợp lệ')]"));
//        Assert.assertNotNull(errorMessage);
//    }
}
