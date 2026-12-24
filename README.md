# Selenium Automation Project (TestNG + Maven)

Demo app: https://www.saucedemo.com

## Packages (base: com.qa)
- config     ConfigReader     reads config.properties (-Dkey=value overrides)
- driver     DriverFactory    ThreadLocal browser
- utils      ScreenshotUtil   screenshot -> screenshots/*.png
             ExcelUtil        Excel sheet -> Object[][] for @DataProvider
             WaitUtil         explicit waits
- pages      BasePage, LoginPage, InventoryPage   (Page Object Model)
- base       BaseTest         browser open/close
- listeners  TestListener     Extent report + screenshot on failure
- tests      LoginTest, CartTest

## Run
mvn clean test
mvn clean test -Psmoke
mvn clean test -Dbrowser=firefox -Dheadless=true

Outputs: reports/ExtentReport.html, screenshots/

## Data
Excel: src/test/resources/testdata/LoginData.xlsx (sheet "Login", row 1 = header)
Config: src/test/resources/config.properties
