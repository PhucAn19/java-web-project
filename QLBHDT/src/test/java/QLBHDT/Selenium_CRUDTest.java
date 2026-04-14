//package QLBHDT;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.testng.Assert;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//
//public class Selenium_CRUDTest {
//	private WebDriver driver;
////	
////    @BeforeMethod
////    public void setUp() {
////        System.setProperty("webdriver.edge.driver", "C:\\Dowload C\\EdgeDriver\\edgedriver_win64\\msedgedriver.exe");
////        driver = new EdgeDriver();
////        driver.manage().window().maximize();
////    }
//	@Test
//    public void testFilterCategory() {
//        // Truy cập trang danh mục với bộ lọc categoryId=1 (Ví dụ là danh mục "Điện thoại")
//        driver.get("http://localhost:8080/category?categoryId=1");
//        
//        // Kiểm tra xem danh mục có hiển thị sản phẩm thuộc danh mục "Điện thoại"
//        Assert.assertTrue(driver.findElement(By.cssSelector(".card")).isDisplayed());
//        
//        // Kiểm tra xem sản phẩm có thuộc danh mục đúng không
//        Assert.assertTrue(driver.findElement(By.cssSelector(".form-check-label")).getText().contains("Điện thoại"), "Danh mục không đúng.");
//        
//    }
//
//	@Test
//    public void testFilterPrice() {
//        // Truy cập trang danh mục với bộ lọc priceRange=0-5000000
//        driver.get("http://localhost:8080/category?priceRange=0-5000000");
//
//     // Kiểm tra xem danh mục có hiển thị sản phẩm thuộc danh mục 
//        Assert.assertTrue(driver.findElement(By.cssSelector(".card")).isDisplayed());
//        
//     // Kiểm tra xem giá sản phẩm có trong khoảng 0-5000000 không
//        String priceText = driver.findElement(By.cssSelector(".price-sale")).getText().replaceAll("[^\\d]", ""); // Lọc chỉ lấy phần số
//        long price = Long.parseLong(priceText);
//        
//        Assert.assertTrue(price >= 0 && price <= 5000000);
//    }
//	
//	@Test
//	public void testSearchWithKeyword() {
//		// Mở trang tìm kiếm sản phẩm
//		driver.get("http://localhost:8080/search?keyword=iphone");
//
//		// Kiểm tra xem kết quả tìm kiếm có sản phẩm
//		WebElement firstProduct = driver.findElement(By.cssSelector(".card"));
//		Assert.assertTrue(firstProduct.isDisplayed());
//
//		// Kiểm tra tiêu đề của sản phẩm
//		WebElement productTitle = firstProduct.findElement(By.cssSelector(".card-title"));
//		Assert.assertNotNull(productTitle.getText());
//	}
//	
//	 @Test
//	    public void testCreateProduct() {
//	        // Đăng nhập vào hệ thống
//	        driver.get("http://localhost:8080/account/sign-in");
//
//	        // Điền thông tin đăng nhập
//	        driver.findElement(By.name("email")).sendKeys("admin@example.com");
//	        driver.findElement(By.name("password")).sendKeys("123");
//
//	        // Nhấn nút đăng nhập
//	        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//	        // Mở trang tạo sản phẩm
//	        driver.get("http://localhost:8080/admin/management/product/create");
//
//	        // Nhập thông tin cho sản phẩm
//	        driver.findElement(By.name("tenSanPham")).sendKeys("Oppo A54");
//	        driver.findElement(By.name("giaSanPham")).sendKeys("7490000");
//	        driver.findElement(By.name("danhMuc")).sendKeys("Điện thoại");
//	        driver.findElement(By.name("moTa")).sendKeys("Điện thoại thông minh Oppo A54");
//	        driver.findElement(By.name("soLuongTonKho")).sendKeys("100");
//
//	        // Chọn checkbox khuyến mãi
//	        WebElement saleStatusCheckbox = driver.findElement(By.id("showSalePrice"));
//	        if (!saleStatusCheckbox.isSelected()) {
//	            saleStatusCheckbox.click();  // Đảm bảo checkbox được chọn
//	        }
//
//	        // Nhập giá khuyến mãi
//	        driver.findElement(By.id("salePrice")).sendKeys("6990000");
//
//	        // Tải ảnh sản phẩm (giả sử không cần thực sự tải file trong test này)
//	        driver.findElement(By.name("photo")).sendKeys("C:\\Users\\Admin\\Downloads\\oppo.jpg");
//
//	        // Nhập thông số kỹ thuật
//	        driver.findElement(By.name("manHinh")).sendKeys("OLED 6.5 inch");
//	        driver.findElement(By.name("chip")).sendKeys("Qualcomm Snapdragon 680");
//	        driver.findElement(By.name("cameraTruoc")).sendKeys("13MP");
//	        driver.findElement(By.name("cameraSau")).sendKeys("50MP");
//	        driver.findElement(By.name("dungLuongPin")).sendKeys("5000mAh");
//	        driver.findElement(By.name("baoMat")).sendKeys("Fingerprint, Face unlock");
//	        driver.findElement(By.name("boNho")).sendKeys("6GB/128GB");
//
//	        // Dùng ActionChains để di chuyển chuột và click
//	        WebElement addProductButton = driver.findElement(By.cssSelector(".create"));
//	        Actions actions = new Actions(driver);
//	        actions.moveToElement(addProductButton).click().perform();
//
//	        // Kiểm tra thông báo thành công
//	        WebElement successMessage = driver.findElement(By.className("alert-success"));
//	        Assert.assertTrue(successMessage.isDisplayed());
//	        Assert.assertTrue(successMessage.getText().contains("Tạo thành công"));
//	    }
//	 
//	 @Test
//	    public void testUpdateProduct() {
//	        // Đăng nhập vào hệ thống
//	        driver.get("http://localhost:8080/account/sign-in");
//
//	        // Điền thông tin đăng nhập
//	        driver.findElement(By.name("email")).sendKeys("admin@example.com");
//	        driver.findElement(By.name("password")).sendKeys("123");
//
//	        // Nhấn nút đăng nhập
//	        driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//	        // Mở trang chỉnh sửa sản phẩm (Giả sử sản phẩm có ID là 1)
//	        driver.get("http://localhost:8080/admin/management/product/edit/9");
//
//	        // Cập nhật thông tin sản phẩm
//	        WebElement productName = driver.findElement(By.name("tenSanPham"));
//	        productName.clear();
//	        productName.sendKeys("Oppo A54 - Updated");
//
//	        WebElement productPrice = driver.findElement(By.name("giaSanPham"));
//	        productPrice.clear();
//	        productPrice.sendKeys("7990000");
//
//	        WebElement productCategory = driver.findElement(By.name("danhMuc"));
//	        productCategory.sendKeys("Điện thoại thông minh");
//
//	        WebElement productDescription = driver.findElement(By.name("moTa"));
//	        productDescription.clear();
//	        productDescription.sendKeys("Điện thoại thông minh Oppo A54 với cấu hình mạnh mẽ");
//
//	        WebElement productQuantity = driver.findElement(By.name("soLuongTonKho"));
//	        productQuantity.clear();
//	        productQuantity.sendKeys("120");
//
//	        // Tải lại ảnh sản phẩm nếu cần (giả sử không cần tải ảnh mới trong trường hợp này)
//	        WebElement uploadButton = driver.findElement(By.name("photo"));
//	        uploadButton.sendKeys("C:\\Users\\Admin\\Downloads\\oppo.jpg");
//
//	        // Chọn checkbox khuyến mãi nếu cần
//	        WebElement saleStatusCheckbox = driver.findElement(By.id("showSalePrice"));
//	        if (!saleStatusCheckbox.isSelected()) {
//	            saleStatusCheckbox.click();  // Đảm bảo checkbox được chọn
//	        }
//
////	        // Nhập giá khuyến mãi
////	        driver.findElement(By.id("salePrice")).sendKeys("6990000");
////
////	        // Nhập thông số kỹ thuật
////	        driver.findElement(By.name("manHinh")).sendKeys("OLED 6.5 inch - Updated");
////	        driver.findElement(By.name("chip")).sendKeys("Qualcomm Snapdragon 690");
////	        driver.findElement(By.name("cameraTruoc")).sendKeys("16MP");
////	        driver.findElement(By.name("cameraSau")).sendKeys("48MP");
////	        driver.findElement(By.name("dungLuongPin")).sendKeys("5000mAh");
////	        driver.findElement(By.name("baoMat")).sendKeys("Fingerprint, Face unlock");
////	        driver.findElement(By.name("boNho")).sendKeys("6GB/128GB");
//
//	        // Chờ đợi và nhấn nút "Cập nhật sản phẩm"
//	        WebElement addProductButton = driver.findElement(By.cssSelector(".update"));
//	        Actions actions = new Actions(driver);
//	        actions.moveToElement(addProductButton).click().perform();
//
//	        // Kiểm tra thông báo thành công
//	        WebElement successMessage = driver.findElement(By.className("alert-success"));
//	        Assert.assertTrue(successMessage.isDisplayed());
//	        Assert.assertTrue(successMessage.getText().contains("Cập nhật thành công"));
//	    }
//	 
//	 @Test
//	 public void testDeleteProduct() {
//	     // Đăng nhập vào hệ thống
//	     driver.get("http://localhost:8080/account/sign-in");
//
//	     // Điền thông tin đăng nhập
//	     driver.findElement(By.name("email")).sendKeys("admin@example.com");
//	     driver.findElement(By.name("password")).sendKeys("123");
//
//	     // Nhấn nút đăng nhập
//	     driver.findElement(By.cssSelector("button[type='submit']")).click();
//
//	     // Mở trang chỉnh sửa sản phẩm (Giả sử sản phẩm có ID là 1)
//	     driver.get("http://localhost:8080/admin/management/product/edit/9");
//
//	     // Chờ đợi và nhấn nút "Xóa sản phẩm"
//	     WebElement addProductButton = driver.findElement(By.cssSelector(".delete"));
//	        Actions actions = new Actions(driver);
//	        actions.moveToElement(addProductButton).click().perform();
//
//	     // Xác nhận xóa sản phẩm (nếu có modal xác nhận)
//	     WebElement confirmDeleteButton = driver.findElement(By.cssSelector(".confirm-delete"));
//	     confirmDeleteButton.click();
//
//	     // Kiểm tra thông báo thành công
//	     WebElement successMessage = driver.findElement(By.className("alert-success"));
//	     Assert.assertTrue(successMessage.isDisplayed());
//	     Assert.assertTrue(successMessage.getText().contains("Xóa thành công"));
//
//	     // Kiểm tra xem sản phẩm đã bị xóa hay chưa (Kiểm tra lại sản phẩm trên trang quản lý)
//	     driver.get("http://localhost:8080/admin/management/product/");
//	     WebElement deletedProduct = driver.findElement(By.xpath("//div[contains(text(),'Oppo A54 - Updated')]"));
//	     Assert.assertFalse(deletedProduct.isDisplayed(), "Sản phẩm vẫn tồn tại sau khi xóa.");
//	 }
//
//}
