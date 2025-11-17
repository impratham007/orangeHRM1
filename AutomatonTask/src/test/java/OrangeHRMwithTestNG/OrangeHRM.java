package OrangeHRMwithTestNG;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class OrangeHRM 
{
	  public WebDriver driver;
	    public String baseUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

	    @BeforeTest
	    public void setup() 
	    {
	    	System.out.println("Before Test Execution");
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get(baseUrl);
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
	    }

	    // 1) Login to OrangeHRM 
	 
	    @Test(priority = 1)
	    public void loginTest() throws InterruptedException {
	        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//button[@type='submit']")).click();

	        String actualTitle = driver.getTitle();
	        System.out.println("print page title :" + driver.getTitle());
	        Assert.assertEquals("OrangeHRM", actualTitle);
	    }

	    // 2) ADD EMPLOYEE
	    
	    @Test(priority = 2)
	    public void addEmployee() throws InterruptedException 
	    {
	        //navigate to PIM
	        driver.findElement(By.xpath("//span[text()='PIM']")).click();
	        Thread.sleep(2000);

	        //click Add Employee
	        driver.findElement(By.xpath("//a[text()='Add Employee']")).click();
	        Thread.sleep(2000);

	        //enter firstname
	        driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("prathamesh");
	        Thread.sleep(2000);

	        //enter lastname
	        driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys("kadam");
	        Thread.sleep(2000);

	        //save
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        Thread.sleep(2000);
	    }

	    // 3) SEARCH EMPLOYEE
	    
	    @Test(priority = 3)
	    public void searchEmployee() throws InterruptedException 
	    {
	        driver.findElement(By.xpath("//span[text()='PIM']")).click();
	        Thread.sleep(1000);

	        //enter employee name
	        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("prathamesh");

	        //search button
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        Thread.sleep(2000);
	    }

	    // 4) UPDATE EMPLOYEE
	    
	    @Test(priority = 4)
	    public void updateEmployee() throws InterruptedException 
	    {
	        //open employee from search results
	        driver.findElement(By.xpath("//div[@class='oxd-table-card']")).click();
	        Thread.sleep(1000);

	        WebElement nick = driver.findElement(By.xpath("//input[@name='middleName']"));
	        nick.clear();
	        nick.sendKeys("vijay");
	        Thread.sleep(2000);

	        //save
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        Thread.sleep(2000);
	    }

	    // 5) LEAVE MODULE
	    
	    @Test(priority = 5)
	    public void leaveModule() throws InterruptedException 
	    {
	        driver.findElement(By.xpath("//span[text()='Leave']")).click();
	        Thread.sleep(2000);

	        //just verify page loaded
	        boolean text = driver.findElement(By.xpath("//h6[text()='Leave']")).isDisplayed();
	        Assert.assertTrue(text);
	    }

	  
	    // 6) TIME MODULE
	   
	    @Test(priority = 6)
	    public void timeModule() throws InterruptedException 
	    {
	    	 driver.findElement(By.xpath("//span[text()='Time']")).click();
	    	    Thread.sleep(2000);

	    	    WebElement heading = driver.findElement(By.xpath("//h6[text()='Time']"));
	    	    Assert.assertTrue(heading.isDisplayed(), "Time page not opened");
	    }

	 
	    // 7) ADMIN USER MANAGEMENT
	   
	    @Test(priority = 7)
	    public void adminUserManagement() throws InterruptedException 
	    {
	    	driver.findElement(By.xpath("//span[text()='Admin']")).click();
	        Thread.sleep(2000);

	        WebElement heading = driver.findElement(By.xpath("//h6[text()='User Management']"));
	        Assert.assertTrue(heading.isDisplayed(), "Admin → User Management page not opened");
	    }

	    // 8) LOGOUT

	    @Test(priority = 8)
	    public void logout() throws InterruptedException 
	    {
	        driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
	        Thread.sleep(1000);

	        List<WebElement> elementlist = driver.findElements(By.xpath("//a[@class='oxd-userdropdown-link']"));
	        
	       for(int i=0; i<elementlist.size(); i++)
	        {
	        	Thread.sleep(1000);
	        	System.out.println(i + ":" + elementlist.get(i).getText());
	        	
	        } 
	        elementlist.get(3).click(); 
	        
	    }

	    @AfterTest
	    public void tearDown() 
	    {
	        driver.quit();
	    }

}

