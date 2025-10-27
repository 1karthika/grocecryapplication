package utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Pageutility {
	public void selectDragDropWithValue(WebElement element, String value) {
		Select object=new Select(element);
		object.selectByValue(value);
	}
	public void selectDragDropWithIndex(WebElement element,int values) {
		Select object=new Select(element);
		object.selectByIndex(values);
	}
	
	public void selectDragDropWithVisibleText(WebElement element,String text) {
		Select object=new Select(element);
		object.selectByVisibleText(text);
	}
	
	public void clickkey(WebElement element) {
		element.click();	
}
	
	public void cleared(WebElement elements) {
		elements.clear();
	}
	public void cansendText(WebElement keys,String text) {
		keys.sendKeys(text);
	}
	public String getText(WebElement key) {
		return key.getText();
	}
	public boolean elementisDisplayed(WebElement btn) {
		return btn.isDisplayed();
	}
}
