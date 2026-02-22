package pageobject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CalculatorPage  {
    public WebDriverWait wait;
    private WebDriver driver;
    //----------------PageObjects-------------------

    // Capture age field
    @FindBy(xpath = "//input[@id='cage']")
    private WebElement age;

    // Capture female gender field
    @FindBy(xpath = "//input[@id='csex2']/following-sibling::span")
    private WebElement femaleGender;

    // Capture male gender field
    @FindBy(xpath = "//input[@id='csex1']")
    private WebElement maleGender;


    // Capture height field
    @FindBy(xpath = "//input[@id='cheightmeter']")
    private WebElement height;

    // Capture weight field
    @FindBy(xpath = "//input[@id='ckg']")
    private WebElement weight;

    //Capture Acivity Dropdown
    @FindBy(xpath = "//select[@id='cactivity']" )
    private WebElement activityDropdown;

    //Capture Calculate
    @FindBy(xpath = "//input[@value='Calculate']")
    private WebElement calculateButton;

    //Capture Clear
    @FindBy(xpath = "//input[@value='Clear']")
    private WebElement clearButton;

    //Capture results table
    @FindBy(xpath = "//table[@class='cinfoT']")
    private WebElement resultTable;


    //Capture Age Error message
    @FindBy(xpath = "//div[@id='cageifcErr']")
    private WebElement ageErrorMessage;


    //Capture Height Error Message
    @FindBy(xpath = "//div[@id='cheightmeterifcErr']")
    private WebElement heightErrorMessage;


    //Capture Weight Error Message
    @FindBy(xpath = "//div[@id='ckgifcErr']")
    private WebElement weightErrorMessage;

    //Capture Weight Maintenance Calories Value
    @FindBy(xpath = "//table[@class='cinfoT']//tr[2]//td[2]")
    private WebElement weightMaintenanceCalories;


    public CalculatorPage(WebDriver driver) {
        this.driver= driver;
        PageFactory.initElements(this.driver, this);

    }


    // Set Age Field
    public void setAge(String ageInput) throws TimeoutException
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOf(age));
        //overwrites the default value by selecting
        age.sendKeys(Keys.CONTROL + "a");
        age.sendKeys(Keys.DELETE);
        age.sendKeys(ageInput);
    }


    // Get Age Field
    public String getAgeValue() {
        return age.getAttribute("value");
    }

    //Select Female Gender Field
    public void selectFemaleGender() throws TimeoutException
    {
            wait = new WebDriverWait(driver, Duration.ofSeconds(40));
            wait.until(ExpectedConditions.elementToBeClickable(femaleGender));
            femaleGender.click();

    }


    // Set Height Field
    public void setHeight(String heightInput) throws TimeoutException
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOf(height));
        //overwrites the default value by selecting
        height.sendKeys(Keys.CONTROL + "a");
        height.sendKeys(Keys.DELETE);
        height.sendKeys(heightInput);
    }

    // Get Height Field
    public String getHeightValue() {
        return height.getAttribute("value");
    }


    // Set Weight Field
    public void setWeight(String weightInput) throws TimeoutException
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOf(weight));
        //overwrites the default value by selecting
        weight.sendKeys(Keys.CONTROL + "a");
        weight.sendKeys(Keys.DELETE);
        weight.sendKeys(weightInput);
    }

    // Get Weight Field
    public String getWeightValue() {
        return weight.getAttribute("value");
    }


   //click clear button

    public void selectClearButton() throws TimeoutException
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(clearButton));
        clearButton.click();

    }


    //click calculate button

    public void selectCalculateButton() throws TimeoutException
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(calculateButton));
        calculateButton.click();

    }


    //get Age,Height,Weight Error messages

    public String getAgeErrorMessageText() {
        return ageErrorMessage.getText();
    }

    public String getHeightErrorMessageText() {
        return heightErrorMessage.getText();
    }

    public String getWeightErrorMessageText() {
        return weightErrorMessage.getText();
    }


   //Select a Activity Dropdown Value
    public double selectActivity(String activityText) {
        Select select = new Select(activityDropdown);
        select.selectByVisibleText(activityText);
        return Double.parseDouble(select.getFirstSelectedOption().getAttribute("value"));
    }

    //get the Weight Maintenance Calories
    public String getWeightMaintenanceCaloriesValue() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOf(weightMaintenanceCalories));
        return weightMaintenanceCalories.getText();
    }

   /*
    Type - BMR - Mifflin St Jeor
    Gender - Female
    Check Daily Calorie Allowance
    */

    public int validateDCAForWeightMaintenance(String activityText) {
        int ageInt = Integer.parseInt(getAgeValue());
        double weightDouble = Double.parseDouble(getWeightValue());
        double heightDouble = Double.parseDouble(getHeightValue());

        int WM = (int) (((10 * weightDouble) + (6.25 * heightDouble) - (5 * ageInt) - 161)*selectActivity(activityText));
        return WM;



    }

}
