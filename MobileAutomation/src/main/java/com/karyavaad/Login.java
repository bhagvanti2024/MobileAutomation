package com.karyavaad;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utils.Appium_ServerManager;

public class Login {
	
	 Appium_ServerManager service = new Appium_ServerManager();
	 public static AndroidDriver driver; // <-- make it static so other classes can use it
	
	public void loginFlow() throws MalformedURLException, InterruptedException {
		UiAutomator2Options options = new UiAutomator2Options();
		
		options.setDeviceName("Xiaomi 2302EPCC4I");
		options.setApp("C:\\Users\\shree\\eclipse-workspace\\Karyavaad\\src\\main\\java\\resource\\app-release 3.apk");
		// ✅ This line auto-accepts camera, mic, etc. permissions
		options.setCapability("autoGrantPermissions", true);

		driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Accept & Continue\"]")).click();
		// driver.findElement(By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]")).sendKeys("9373460937");
		WebElement mobileInput = driver.findElement(By.xpath(
				"//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.EditText"));
		mobileInput.click();
		Thread.sleep(500);
		mobileInput.sendKeys("9373460937");

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"󰁔\"]")).click();
		Thread.sleep(1000);

		WebElement name = driver.findElement(By.xpath("//android.widget.EditText[@text=\"Bhagvanti Khandate\"]"));
		name.click();
		name.clear();
		name.sendKeys("Bhagvanti Khandate");
		Thread.sleep(5000);
		driver.findElement(By.className("android.view.ViewGroup")).click();
		options.setCapability("autoGrantPermissions", true);
		
	}
}