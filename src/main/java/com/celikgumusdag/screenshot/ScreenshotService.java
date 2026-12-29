package com.celikgumusdag.screenshot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.function.Supplier;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

final class ScreenshotService {
    private final Supplier<WebDriver> driverFactory;

    ScreenshotService(Supplier<WebDriver> driverFactory) {
        this.driverFactory = Objects.requireNonNull(driverFactory, "driverFactory");
    }

    static ScreenshotService chrome() {
        return new ScreenshotService(() -> {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new", "--window-size=1920,1080");
            return new ChromeDriver(options);
        });
    }

    void capture(ScreenshotRequest request) throws IOException {
        WebDriver driver = driverFactory.get();
        try {
            driver.get(request.url().toString());
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path output = request.output();
            Path parent = output.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.write(output, screenshot);
        } finally {
            driver.quit();
        }
    }
}
