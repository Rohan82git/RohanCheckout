package Base;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ControlActionsCalandar {

	protected static WebDriver driver;
	protected static WebDriverWait wait;
	protected static JavascriptExecutor js;

	public static void start() {

		driver = new ChromeDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.vagaro.com/");

		js = (JavascriptExecutor) driver;
	}
	
	protected static void waitForPageToLoad(WebDriver driver) {
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
            webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete")
        );
}

	protected WebElement getElement(String locatertype, String locaterValue, boolean iswaitrequire) {
		WebElement element = null;
		locatertype = locatertype.toUpperCase();
		if (locatertype == "XPATH") {
			if (iswaitrequire == true) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locaterValue)));
			} else {
				element = driver.findElement(By.xpath(locaterValue));
			}
		}
		return element;
	}
	
	protected List<WebElement> getElements(String locatertype , String locatorValue , boolean isWaitRequire ){
		List<WebElement> ListOfelement = null;
		locatertype = locatertype.toUpperCase();
		switch(locatertype) {
		case "XPATH" :
			if(isWaitRequire) {
				ListOfelement = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(locatorValue)));
			}else {
				ListOfelement = driver.findElements(By.xpath(locatorValue));
			}
		case "ID" : 
			if(isWaitRequire) {
				ListOfelement = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id(locatorValue)));
			}
		}
		
		return ListOfelement;
	} 

	protected WebElement getElement(String locatertype, String locaterValue) {
		return getElement(locatertype, locaterValue, false);
	}

	public void scrolltoElement(WebElement e) {
		JavascriptExecutor ja = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", e);
	}

	protected void EnterText(String locatertype, String locaterValue, boolean iswaitrequire, String TextToBeEnter) {
		WebElement e = getElement(locatertype, locaterValue, false);
		if (!e.isDisplayed()) {
			scrolltoElement(e);
		}
		e.sendKeys(TextToBeEnter);
	}

	protected void EnterText(WebElement e, String TextToBeEnter, boolean iswaitrequire) {
		
		if (isElementDisplyed(e)) {
			e.sendKeys(TextToBeEnter);
		}else {
			scrolltoElement(e);
			e.sendKeys(TextToBeEnter);
		}
		
	}

	protected void ClickOnButton(String locatertype, String locaterValue, boolean iswaitrequire) {
		WebElement e = getElement(locatertype, locaterValue, false);
		e.click();
	}

	protected void Click(WebElement e) {
		isElementDisplyed(e);
		e.click();
	}
	
	protected void Click(String locatertype , String locaterValue , boolean iswaitrequire) {
		WebElement e = getElement(locatertype, locaterValue, iswaitrequire);
		if(isElementDisplyed(e)) {
			wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(locaterValue)));
			wait.until(ExpectedConditions.elementToBeClickable(e));
			e.click();
		}else {
			scrolltoElement(e);
			wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(locaterValue)));
			wait.until(ExpectedConditions.elementToBeClickable(e));
			e.click();
		}
		
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}

	protected boolean isElementDisplyed(WebElement e) {
		wait.until(ExpectedConditions.visibilityOf(e));
		return e.isDisplayed();
	}
	
	protected boolean isElementDisplyed(String locatertype , String locaterValue , boolean iswaitrequire) {	
		WebElement e = getElement(locatertype, locaterValue, iswaitrequire);
		//
		return e.isDisplayed();
	}
	
	protected boolean isElementDisplyed(WebElement e , boolean iswaitrequire) {
		wait.until(ExpectedConditions.elementToBeClickable(e));
		return e.isDisplayed();
	}
	
	protected String getText(String locatertype , String locaterValue , boolean iswaitrequire) {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(locaterValue)));
		//isElementDisplyed(locatertype , locaterValue , false);
		String Text = "";
		WebElement e = driver.findElement(By.xpath(locaterValue));
		Text = e.getText();
		return Text;
	}
	public void waituntilVisibilityOfElement(String locatertype , String locaterValue , boolean iswaitrequire) {
		WebElement e = driver.findElement(By.xpath(locaterValue));
		wait.until(ExpectedConditions.visibilityOfAllElements(e));
	}
	
	
	
	

	

}
