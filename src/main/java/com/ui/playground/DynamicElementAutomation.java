package com.ui.playground;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicElementAutomation {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver wd = new ChromeDriver();
		wd.manage().window().maximize();
		/*
		 * only get() is synchronized i.e java wait for dom to be loaded
		 * after that it doesn't explicitly stop.
		 */
		wd.get("http://uiplayground.techwithjatin.com");
		//span don't click on span element its visible text so we can do gettext but dnt do click.
		//instead use parent element so click area is big and test will not fail.
	
	
		By dynamicElementMenuLinkLocator = By.xpath("//span[contains(text(),'Dynamic')]/..");
		WebElement dynamicElementMenuLink = wd.findElement(dynamicElementMenuLinkLocator);
		dynamicElementMenuLink.click();
		
		By addMenuItemButtonLocator = By.xpath("//button[@data-testid='btn-add-item']");
		WebElement addMenuItemButton = wd.findElement(addMenuItemButtonLocator);
		addMenuItemButton.click();
		Thread.sleep(3000);
		addMenuItemButton.click();
		Thread.sleep(3000);
		addMenuItemButton.click();
		Thread.sleep(3000);
		
		//Note the usage of findelements, as there are three items with same locator so better to 
		//use findelements
		
		/*
		 * Basically in below piece of code once it gets the section of swiggy card bcz of gettext it w
		 * will print all visible text on console
		 */
		
		
		/*
		 * findElement give nosuchelementexception if element is not there or locator is incorrect
		 * findelements return empty list
		 * 
		 * practical scenario e.e accpet cookies/accept terms and conditions page : To resolve flaky issue if element sometimes come and sometimes not
		 * then use findelements and once size return > 0 then proceed else handle it other way.
		 * dnt go for findelement in that situation else it will thro nosuchelementexception
		 */
		
		
		By swiggycardLocator = By.xpath("//div[@class='swiggy-card']");
		List<WebElement> swiggyCard = wd.findElements(swiggycardLocator);
		/*for(int index=0;index<swiggyCard.size();index++)
			System.out.println(swiggyCard.get(index));
			*/
		for(WebElement list:swiggyCard) {
			//System.out.println(list.getText()); 
			/*
			 * As we are using chaining of web elements plz make sure to use dot before xpath
			 	dot specifies current element else find element will look into entire page
			 */
			By foodItemNameLocator = By.xpath(".//div[@class='swiggy-name']");
			WebElement foodItemName = list.findElement(foodItemNameLocator);
			
			By foodItemPriceLocator = By.xpath(".//span[@class='swiggy-price']");
			WebElement foodItemPrice = list.findElement(foodItemPriceLocator);
			System.out.println(foodItemName.getText()+" "+foodItemPrice.getText());
			
		}
		
		By liveCounterLocator = By.className("counter-badge");
		WebElement livecounter = wd.findElement(liveCounterLocator);
		System.out.println(livecounter.getText());
		
		By toggleVisibilityButtonLocator = By.xpath("//button[@data-testid='btn-toggle-visibility']");
		WebElement toggleVisibilityButton = wd.findElement(toggleVisibilityButtonLocator);
		toggleVisibilityButton.click();
		
		By visibilityStateLocator=By.xpath("//span[@data-testid='visibility-state']");
		WebElement visibilityStateElement = wd.findElement(visibilityStateLocator);
		System.out.println("Menu visibility state"+visibilityStateElement.getText());
		
		
		wd.quit();
	
	}

}
