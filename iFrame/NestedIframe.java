package iFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIframe {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.findElement(By.partialLinkText("Iframe with in an Iframe")).click();
		
//		driver.switchTo().frame(1);
//		driver.switchTo().frame(0);
		
		
		WebElement MainFrame = driver.findElement(By.xpath("//iframe[@src=\"MultipleFrames.html\"]"));
		driver.switchTo().frame(MainFrame);
		WebElement nestedFrame = driver.findElement(By.xpath("//iframe[@src=\"SingleFrame.html\"]"));
		driver.switchTo().frame(nestedFrame);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Sanika");
	}

}
