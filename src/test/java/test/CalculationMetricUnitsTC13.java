package test;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobject.CalculatorPage;

public class CalculationMetricUnitsTC13 extends BaseClass {

    @Test
    public void CalculateDailyCalorie() {
        CalculatorPage cp=new CalculatorPage(driver);
        cp.setAge("30");
        cp.selectFemaleGender();
        cp.setHeight("157");
        cp.setWeight("72");
        cp.selectActivity("Sedentary: little or no exercise");
        cp.selectCalculateButton();
        Integer actual = cp.validateDCAForWeightMaintenance("Sedentary: little or no exercise");
        Integer expected = Integer.parseInt(cp.getWeightMaintenanceCaloriesValue().replaceAll("[^0-9]", ""));
        Assert.assertEquals(actual, expected);

    }
}
