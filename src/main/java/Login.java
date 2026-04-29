import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
	public static void login() throws InterruptedException {
		 WebDriver driver = new ChromeDriver();

	        driver.get("https://fsui.framerspace.com/");

	        driver.manage().window().maximize();
	        
	        driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/header/div/div/div[4]/button[3]")).click();
	        
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("pawan@ephonon.com");
	        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("1234@Pawan");
	        driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div/form/button")).click();

	        System.out.println("Page Title: " + driver.getTitle());
	}
}
