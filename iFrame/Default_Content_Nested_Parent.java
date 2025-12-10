package iFrame;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Default_Content_Nested_Parent 
{
	public static void main(String[] args)
	{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get("https://demo.automationtesting.in/Frames.html");
	
	driver.findElement(By.linkText("Iframe with in an Iframe")).click();
	
	WebElement outerFrame=driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
	driver.switchTo().frame(outerFrame);
	
	WebElement innerFrame=driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
	driver.switchTo().frame(innerFrame);
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Sanika");
	
	driver.switchTo().defaultContent();
	driver.findElement(By.linkText("Home")).click();
	
	}

}