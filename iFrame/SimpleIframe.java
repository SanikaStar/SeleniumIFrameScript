package iFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleIframe {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.automationtesting.in/Frames.html");
		WebElement iF = driver.findElement(By.id("singleframe"));
		
		driver.switchTo().frame(iF);
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Hiii");
		
		
		
	}

}
