package com.api.listeners;

import com.api.utils.ExtentManager;
import org.testng.*;

public class ExtentListener implements ITestListener {

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getExtentReports().flush();
    }
}
