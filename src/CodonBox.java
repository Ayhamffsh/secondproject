import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class CodonBox {
String WebSite = "https://codenboxautomationlab.com/practice/";

WebDriver driver = new ChromeDriver();

Random rand = new Random();

SoftAssert myAssert = new SoftAssert();

@BeforeTest
public void mySetup() {

	driver.get(WebSite);

	driver.manage().window().maximize();
	
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
}

@Test(invocationCount = 10,enabled = false)
public void RadioButtonTest() throws InterruptedException {

	WebElement TheDivOFTheRadioButton = driver.findElement(By.id("radio-btn-example"));

	List<WebElement> MyRadioButtonList = TheDivOFTheRadioButton.findElements(By.tagName("input"));

	int TotalInputs = MyRadioButtonList.size();

	int myRandomITem = rand.nextInt(TotalInputs);

	System.out.println(myRandomITem);

	MyRadioButtonList.get(myRandomITem).click();

	Thread.sleep(1000);

}

@Test(enabled = false)

public void DynamicDropDownList() throws InterruptedException {

	String[] Countries = { "Jo", "CA", "SA", "EG", "US", "AE", "QA", "KU", "BH", "OM", "LB", "TR", "GB", "FR",
			"DE" };

	int TotalCountries = Countries.length;

	int RandomCountry = rand.nextInt(13, Countries.length);
	String theSelectedCountry = Countries[RandomCountry];

	System.out.println(theSelectedCountry);

	WebElement InputOfAutoComplete = driver.findElement(By.id("autocomplete"));

	InputOfAutoComplete.sendKeys(theSelectedCountry);
	Thread.sleep(1000);

	InputOfAutoComplete.sendKeys(Keys.chord(Keys.ARROW_DOWN, Keys.ENTER));

}

@Test(enabled = false)
public void SelectTagStaticDropDownList() {

	WebElement mySelectTag = driver.findElement(By.id("dropdown-class-example"));

	Select mySelector = new Select(mySelectTag);

	// method 1 by value
	// mySelector.selectByValue("option3");

	// method 2 by index
//	for(int i = 0 ; i < 10 ; i ++) {
//		int myrandomindex = rand.nextInt(1,4);
//
//		System.out.println(myrandomindex);
//
//		mySelector.selectByIndex(myrandomindex);
//
//	}

	// method three by visible text

	mySelector.selectByVisibleText("Appium");

}

@Test(enabled = false)
public void CheckBox() {

	WebElement CheckBoxesDiv = driver.findElement(By.id("checkbox-example"));

	List<WebElement> AllCheckBoxes = CheckBoxesDiv.findElements(By.tagName("input"));

	for (int i = 0; i < AllCheckBoxes.size(); i++) {

		if (i == 2 || i == 0) {
			continue;

		}
		AllCheckBoxes.get(i).click();
	}
}

@Test(enabled = false)

public void OpenWindow() {
	WebElement OpenWindowButton = driver.findElement(By.id("openwindow"));
	OpenWindowButton.click();

	Set<String> handles = driver.getWindowHandles();

	List<String> allTabs = new ArrayList<String>(handles);

	driver.switchTo().window(allTabs.get(1));

	System.out.println(driver.getTitle());

	driver.findElement(By.partialLinkText("CONTA")).click();

}

@Test(enabled = false)

public void OpenTab() throws InterruptedException {
	WebElement OpenTabButton = driver.findElement(By.id("opentab"));
	OpenTabButton.click();

//Set <String> handles = 	driver.getWindowHandles();
//
//List<String> allTabs = new ArrayList<String>(handles);
//
//driver.switchTo().window(allTabs.get(1)) ; 

	Thread.sleep(2000);
	System.out.println(driver.getTitle());

}

@Test(enabled = false)
public void AlertAndConfirm() throws InterruptedException {

	WebElement theNameInput = driver.findElement(By.id("name"));
	String thename = "ahmad";

	theNameInput.sendKeys(thename);

	// WebElement AlertButton = driver.findElement(By.id("alertbtn"));
	WebElement ConfirmButton = driver.findElement(By.id("confirmbtn"));

	ConfirmButton.click();

	Thread.sleep(2000);

	String TheMessage = driver.switchTo().alert().getText();

	boolean ActualValue = TheMessage.contains("asjfhdsjf");

	boolean ExpectedValue = true;

	myAssert.assertEquals(ActualValue, ExpectedValue, "this is to test that the name in the message");

	System.out.println(TheMessage);

	driver.switchTo().alert().dismiss();

	myAssert.assertAll();

}

@Test(enabled = false)
public void TheTable() {
	WebElement TheTable = driver.findElement(By.id("product"));

	List<WebElement> AllTableHead = driver.findElements(By.tagName("td"));

	for (int i = 2; i < AllTableHead.size(); i = i + 3) {
		System.out.println(AllTableHead.get(i).getText());
	}
}

@Test(enabled = false)

public void HideAndShow() throws InterruptedException {

	JavascriptExecutor js = (JavascriptExecutor) driver;

	js.executeScript("window.scrollTo(0,1500)");

	WebElement HideButton = driver.findElement(By.id("hide-textbox"));

	WebElement TheTextBox = driver.findElement(By.id("displayed-text"));
	WebElement ShowButton = driver.findElement(By.id("show-textbox"));

	HideButton.click();

	boolean ExpectedValue = false;

	boolean ActualValue = TheTextBox.isDisplayed();

	Assert.assertEquals(ActualValue, ExpectedValue, "this is to check that the box is not displayed");

	Thread.sleep(3000);
	ShowButton.click();

	boolean ExpectedValue2 = true;

	boolean ActualValue2 = TheTextBox.isDisplayed();

	Assert.assertEquals(ActualValue2, ExpectedValue2, "this is to check that the box is displayed");

}

@Test(enabled = false)

public void EnableAndDisable() throws InterruptedException {

	JavascriptExecutor js = (JavascriptExecutor) driver;

	js.executeScript("window.scrollTo(0,1500)");

	WebElement DisableButton = driver.findElement(By.id("disabled-button"));

	WebElement TheTextBox = driver.findElement(By.id("enabled-example-input"));
	WebElement EnableButton = driver.findElement(By.id("enabled-button"));

	DisableButton.click();

	boolean ExpectedValue = false;

	boolean ActualValue = TheTextBox.isEnabled();

	Assert.assertEquals(ActualValue, ExpectedValue, "this is to check that the box is not enabled");

	Thread.sleep(3000);
	EnableButton.click();

	boolean ExpectedValue2 = true;

	boolean ActualValue2 = TheTextBox.isEnabled();

	Assert.assertEquals(ActualValue2, ExpectedValue2, "this is to check that the box is enabled");

}

@Test(enabled = false)

public void MouseHover() throws InterruptedException {

	JavascriptExecutor js = (JavascriptExecutor) driver;

	js.executeScript("window.scrollTo(0,1700)");

	WebElement mousehoverButton = driver.findElement(By.id("mousehover"));

	Actions action = new Actions(driver);

	action.moveToElement(mousehoverButton).build().perform();

	Thread.sleep(3000);
	WebElement Reload = driver.findElement(By.linkText("Reload"));
	Reload.click();

}

@Test(enabled = false)
public void openCalender() throws InterruptedException {

	WebElement OpenCalenderButton = driver.findElement(By.linkText("Booking Calendar"));
	OpenCalenderButton.click();

	Thread.sleep(1000);

	Set<String> handles = driver.getWindowHandles();

	List<String> allTabs = new ArrayList<String>(handles);

	driver.switchTo().window(allTabs.get(1));

	String[] firstNames = { "yara", "heba", "maya" };
	String[] lastNames = { "ayham", "mustafa", "muhannad" };

	int randomIndexForTheFirstName = rand.nextInt(firstNames.length);
	int randomIndexForTheLastName = rand.nextInt(lastNames.length);

	String RandomFirstName = firstNames[randomIndexForTheFirstName];

	String RandomLastName = lastNames[randomIndexForTheLastName];
	
	WebElement FirstNameInput = driver.findElement(By.id("name1"));
	WebElement LastNameInput = driver.findElement(By.id("secondname1")); 
	
	FirstNameInput.sendKeys(RandomFirstName);
	LastNameInput.sendKeys(RandomLastName);
	
	int RandomNumberForTheEmail1 = rand.nextInt(43492); 
	int RandomNumberForTheEmail2 = rand.nextInt(8173); 
	int RandomNumberForTheEmail3 = rand.nextInt(9183); 

	System.out.println(RandomNumberForTheEmail1);
	System.out.println(RandomNumberForTheEmail2);
	System.out.println(RandomNumberForTheEmail3);


	
	String Email = RandomFirstName+RandomLastName+RandomNumberForTheEmail1+RandomNumberForTheEmail2+RandomNumberForTheEmail3+"@gmail.com"; 
	
	WebElement EmailInput = driver.findElement(By.id("email1")); 
	EmailInput.sendKeys(Email);


}

@Test(enabled = false)
public void IFrame() throws InterruptedException {
	
	
	JavascriptExecutor js = (JavascriptExecutor) driver;

	js.executeScript("window.scrollTo(0,2300)");
	
	driver.switchTo().frame("iframe-name"); 
	
	Thread.sleep(3000);
	js.executeScript("window.scrollTo(0,1000)");




	//theburgerMenu
	WebElement theburgerMenu = driver.findElement(By.cssSelector(".ct-mobile-meta-item.btn-nav-mobile.open-menu")); 
	
	
	Actions action = new Actions(driver);

	action.moveToElement(theburgerMenu).build().perform();
	
	Thread.sleep(2000);
	
//	driver.findElement(By.cssSelector(".ct-mobile-meta-item.btn-nav-mobile.open-menu.opened")).click();;

	
	driver.findElement(By.partialLinkText("Contact Us")).click();

}
}
