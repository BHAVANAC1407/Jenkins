package testpage;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;
	import pagefactory.Page;

	public class LoginTest {

	    @Test
	    public void testLogin() {

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://www.saucedemo.com/");

	        Page page = new Page(driver);

	        page.enterUserName("standard_user");
	        page.enterPwd("secret_sauce");
	        page.clickLoginBtn();

	        driver.quit();
	    }
	}


