package test;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobject.CalculatorPage;

public class InvalidInputsMetricUnitsTC07 extends BaseClass {


    @Test
    public void invalidInputsTest() {
        CalculatorPage cp=new CalculatorPage(driver);
        cp.setAge("-1");
        cp.setHeight("-1");
        cp.setWeight("-1");

        //Check the error returns and it matches expected message
        Assert.assertEquals(cp.getAgeErrorMessageText(),"positive numbers only");
        Assert.assertEquals(cp.getHeightErrorMessageText(),"positive numbers only");
        Assert.assertEquals(cp.getWeightErrorMessageText(),"positive numbers only");


    }
}
