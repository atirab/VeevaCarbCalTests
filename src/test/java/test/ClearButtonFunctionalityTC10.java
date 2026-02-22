package test;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobject.CalculatorPage;

public class ClearButtonFunctionalityTC10 extends BaseClass {

    @Test
    public void clearButtonTest() {
        CalculatorPage cp=new CalculatorPage(driver);
        cp.selectClearButton();

        //Check fields get cleared
        Assert.assertTrue(cp.getAgeValue().isEmpty(), "Age value - Not Cleared");
        Assert.assertTrue(cp.getHeightValue().isEmpty(), "Height value - Not Cleared");
        Assert.assertTrue(cp.getWeightValue().isEmpty(), "Weight value - Not Cleared");

    }
}
