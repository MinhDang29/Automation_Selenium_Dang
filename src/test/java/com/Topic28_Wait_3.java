package com;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.utils.BasicTest;

public class Topic28_Wait_3 extends BasicTest {
        // Lấy đường dẫn gốc của project
    String projectPath = System.getProperty("user.dir");
    
    // Lưu ý: test files are stored under src/test/uploadFiles
    String uploadFileFolderPath = projectPath + "\\src\\test\\uploadFiles\\"; 
    
    String mountainFile = "Mountain.png";
    String riverFile = "River.png";
    String treeFile = "Tree.png";

    String mountainFilePath = uploadFileFolderPath + mountainFile;
    String riverFilePath = uploadFileFolderPath + riverFile;
    String treeFilePath = uploadFileFolderPath + treeFile;
    @Test
public void TC_02_Ajax() {
    //explicitWait = new WebDriverWait(driver, Duration.ofSeconds(30));

    driver.get("https://demos.telerik.com/aspnet-ajax/ajaxloadingpanel/functionality/explicit-show-hide/defaultcs.aspx");

    // Chờ trong vòng 30 giây để cho Date Picker được hiển thị
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div#ctl00_ContentPlaceholder1_Panel1")));

    // Wait cho text được xuất hiện trong vòng 30s
    Assert.assertTrue(wait.until(ExpectedConditions.textToBe(By.cssSelector("span#ctl00_ContentPlaceholder1_Label1"), 
            "No Selected Dates to display.")));

    // Wait cho element được phép click và sau đó sẽ click vào
    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//td/a[text()='18']"))).click();

    // Wait cho Loading Icon biến mất
    Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(
            By.cssSelector("div:not([style='display:none;'])>div.raDiv"))));

    // Wait cho Text được cập nhật lên trang
    Assert.assertTrue(wait.until(ExpectedConditions.textToBe(By.cssSelector("span#ctl00_ContentPlaceholder1_Label1"), 
            "Thursday, September 18, 2025")));
}
    @Test
    public void TC_03_Upload() {
    driver.get("https://gofile.io/home");

    //w = new WebDriverWait(driver, Duration.ofSeconds(30));

    // Chờ cho tất cả các Loading Icon ở trên trang hiện tại biến mất
    Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(
            driver.findElements(By.cssSelector("div.animate-spin")))));

    wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='file']")))
            .sendKeys(mountainFilePath + "\n" + riverFilePath + "\n" + treeFilePath );

    // Chờ cho tất cả các Upload Progress Bar biến mất
    Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(
            driver.findElements(By.cssSelector("div.file-progressbar")))));

    String uploadUrl = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a.linkSuccessCard"))).getDomProperty("href");
    driver.get(uploadUrl);

    Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(By.cssSelector("div.animate-spin")))));

    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(@class,'tem_open') and text()='" + mountainFile + "']")));
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(@class,'tem_open') and text()='" + riverFile + "']")));
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(@class,'tem_open') and text()='" + treeFile + "']")));
    //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(@class,'tem_open') and text()='" + mountainFile + "']")));
}   
    public boolean isElementDisplayed(By by) {
        try {
            // Lưu ý: Đảm bảo biến 'wait' đã được khởi tạo trong class BasicTest
            return wait.until(ExpectedConditions.visibilityOfElementLocated(by)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}