import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Registration {
	public static void userRegister() throws InterruptedException {
		  WebDriver driver = new ChromeDriver();

	        driver.get("https://fsui.framerspace.com/");

	        driver.manage().window().maximize();
	        
	        driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/header/div/div/div[4]/button[4]")).click();
	        driver.findElement(By.xpath("//*[@id=\"age\"]")).sendKeys("21");

	        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("1234@Pawan");
	        driver.findElement(By.xpath("//*[@id=\"confirm_password\"]")).sendKeys("1234@Pawan");
	       
	     
	        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("pawandixit@ufm.in");
	        driver.findElement(By.xpath(" //*[@id=\"confirm_email\"]")).sendKeys("pawandixit@ufm.in");
	        driver.findElement(By.xpath("//*[@id=\"country\"]")).click();
	        driver.findElement(By.xpath("//*[@id=\"country\"]/option[105]")).click();
	        driver.findElement(By.xpath("//*[@id=\"state\"]")).click();
	        driver.findElement(By.xpath("//*[@id=\"state\"]/option[1]")).click();

            driver.findElement(By.xpath("//*[@id=\"sex\"]")).click();
	        driver.findElement(By.xpath("//*[@id=\"sex\"]/option[2]")).click();
	        driver.findElement(By.xpath("//*[@id=\"school_name\"]")).sendKeys("GP Mahoba");
	        driver.findElement(By.xpath("//*[@id=\"consent\"]")).click();
	        driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div[1]/form/button")).click();
	        System.out.println("Page Title: " + driver.getTitle());
	}
}
