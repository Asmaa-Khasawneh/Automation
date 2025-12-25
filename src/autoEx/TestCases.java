package autoEx;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.util.List;

public class TestCases  extends Data {
	
	WebDriver driver=new ChromeDriver();
	
	
	@BeforeTest
	public void SetUp() {
	driver.get(TheWebSite);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		
	}
	
	
	@Test
	public void SignUp() throws InterruptedException {
		
		driver.findElement(By.partialLinkText("Login")).click();
		driver.findElement(By.xpath("//button[@title='Continue']")).click();
		
		WebElement FNField=driver.findElement(By.id("AccountFrm_firstname"));
		FNField.sendKeys(FirstName);
		
		WebElement LNField=driver.findElement(By.id("AccountFrm_lastname"));
		LNField.sendKeys(LastName);
		
		WebElement EmailField=driver.findElement(By.id("AccountFrm_email"));
		EmailField.sendKeys(Email);
		
		WebElement AddrissField1=driver.findElement(By.id("AccountFrm_address_1"));
		AddrissField1.sendKeys(Address1);
		
		WebElement CountryField=driver.findElement(By.id("AccountFrm_country_id"));
		Select CountrySelect=new Select(CountryField);
		CountrySelect.selectByIndex(CountryRand);
		
		Thread.sleep(2000);
		
		WebElement StateField=driver.findElement(By.id("AccountFrm_zone_id"));
		Select StateSelect=new Select(StateField);
		StateSelect.selectByIndex(StateRand);
		
		
		String TheCity = StateSelect.getFirstSelectedOption().getText();
		WebElement CityField=driver.findElement(By.id("AccountFrm_city"));
		CityField.sendKeys(TheCity);
		//Using Lists 
		/*List<WebElement>AllOptions= StateField.findElements(By.tagName("option"));
		String TheCity=AllOptions.get(StateRand).getText();*/

		WebElement LogInField=driver.findElement(By.id("AccountFrm_loginname"));
		LogInField.sendKeys(LoginName);
		
		WebElement PasswordField1=driver.findElement(By.id("AccountFrm_password"));
		PasswordField1.sendKeys(Password);
		
		WebElement PasswordField2=driver.findElement(By.id("AccountFrm_confirm"));
		PasswordField2.sendKeys(Password);
		
		WebElement ZipField=driver.findElement(By.id("AccountFrm_postcode"));
		ZipField.sendKeys(ZIP);
		
		driver.findElement(By.id("AccountFrm_agree")).click();
		driver.findElement(By.xpath("//button[@title='Continue']")).click();
		
		/*String ActualResults=driver.findElement(By.className("maintext")).getText();
		Assert.assertEquals(ActualResults, SignUpExpected);*/
		
		Boolean Actual=driver.getPageSource().contains(Expected);
		Assert.assertEquals(Actual, true);
		
		

		
		
		
		
		

		
		
		
	}

}
