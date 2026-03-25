package pagefactory;	
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class Page {
		WebDriver driver;
		public Page(WebDriver driver) {
			PageFactory.initElements(driver,this);	
		}
		//locate the element
		@FindBy(id="user-name")
		WebElement userName;
		@FindBy(id="password")
		WebElement password;
		@FindBy(id="login-button")
		WebElement loginbtn;
		//actions
		public void enterUserName(String un) {
			userName.sendKeys(un);
		}
		public void enterPwd(String pwd) {
			password.sendKeys(pwd);
		}
		public void clickLoginBtn() {
			loginbtn.click();
		}
		

	}

