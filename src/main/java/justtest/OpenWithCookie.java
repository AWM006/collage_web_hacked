package justtest;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenWithCookie {
    public void redirect(String cookie) {
        WebDriver driver = new ChromeDriver();

        // Step 1: open base domain FIRST
        driver.get("http://bbabca.collegeautomationbrc.org.in");

        // Step 2: set cookie
        driver.manage().addCookie(
            new Cookie("ASP.NET_SessionId", cookie.replace("ASP.NET_SessionId=", ""))
        );

        // Step 3: open target page
        driver.get("http://bbabca.collegeautomationbrc.org.in/student/UserInformation.aspx");
    }
}