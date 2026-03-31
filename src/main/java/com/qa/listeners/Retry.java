package com.qa.listeners;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.internal.TestResult;

public class Retry implements IRetryAnalyzer {
	
	private int count=0;
	private static int maxRetryCount=3;

	@Override
	public boolean retry(ITestResult result) {		
		
			if(!result.isSuccess() && count<maxRetryCount)
			{
				count++;
				result.setStatus(result.FAILURE);
				return true;
			}
			else
			{
				result.setStatus(result.SUCCESS);
			}
		return false;
	}
	
	
	
	

}
