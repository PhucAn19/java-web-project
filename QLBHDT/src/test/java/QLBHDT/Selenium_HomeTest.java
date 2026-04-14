//package QLBHDT;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.testng.Assert;
//import org.testng.annotations.BeforeMethod;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//
//public class Selenium_HomeTest {
//
//private WebDriver driver;
//	
//    @BeforeMethod
//    public void setUp() {
//        System.setProperty("webdriver.edge.driver", "C:\\Dowload C\\EdgeDriver\\edgedriver_win64\\msedgedriver.exe");
//        driver = new EdgeDriver();
//        driver.manage().window().maximize();
//    }
//    
//	@Test
//	public void testHomePage() {
//		// Truy cập vào trang chủ
//		driver.get("http://localhost:8080/home");
//
//		// Kiểm tra xem có tiêu đề "Sản Phẩm Bán Chạy" hay không
//		WebElement sellingTitle = driver.findElement(By.xpath("//h2[contains(text(),'Sản Phẩm Bán Chạy')]"));
//		Assert.assertTrue(sellingTitle.isDisplayed());
//
//		// Kiểm tra xem có ít nhất một sản phẩm trong phần "Sản Phẩm Bán Chạy"
//		WebElement sellingProduct = driver.findElement(By.xpath("//div[contains(@class, 'product-card')]"));
//		Assert.assertTrue(sellingProduct.isDisplayed());
//
//		// Kiểm tra xem có tiêu đề "Sản Phẩm Giảm Giá" hay không
//		WebElement saleTitle = driver.findElement(By.xpath("//h2[contains(text(),'Sản Phẩm Giảm Giá')]"));
//		Assert.assertTrue(saleTitle.isDisplayed());
//
//		// Kiểm tra xem có ít nhất một sản phẩm trong phần "Sản Phẩm Giảm Giá"
//		WebElement saleProduct = driver.findElement(By.xpath("//div[contains(@class, 'product-card')]"));
//		Assert.assertTrue(saleProduct.isDisplayed());
//
//		// Kiểm tra xem có tiêu đề "Hàng Mới" hay không
//		WebElement newProductTitle = driver.findElement(By.xpath("//h2[contains(text(),'Hàng Mới')]"));
//		Assert.assertTrue(newProductTitle.isDisplayed());
//
//		// Kiểm tra xem có ít nhất một sản phẩm trong phần "Hàng Mới"
//		WebElement newProduct = driver.findElement(By.xpath("//div[contains(@class, 'product-card')]"));
//		Assert.assertTrue(newProduct.isDisplayed());
//	}
//
//	@Test
//	public void testProductDetail() {
//		// Mở trang chi tiết sản phẩm với ID = 1
//		driver.get("http://localhost:8080/category/product/1");
//
//		// Kiểm tra tên sản phẩm
//		WebElement productName = driver.findElement(By.cssSelector("h1"));
//		Assert.assertTrue(productName.getText().contains("iPhone 14 Pro Max"));
//
//		// Kiểm tra giá sản phẩm
//		WebElement productPrice = driver.findElement(By.cssSelector(".price-sale"));
//		Assert.assertTrue(productPrice.getText().contains("20,999,999₫"));
//
//		// Kiểm tra mô tả sản phẩm
//		WebElement productDescription = driver.findElement(By.cssSelector("p"));
//		Assert.assertTrue(productDescription.getText().contains("Điện thoại cao cấp từ Apple"));
//
//
//	}
//}
