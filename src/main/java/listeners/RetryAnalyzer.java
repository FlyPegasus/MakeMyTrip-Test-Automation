package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;  // counter for retries
    private static final int maxRetryCount = 2;  // number of retries

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;
            System.out.println("Retrying test " + result.getName() + " again, attempt " + (retryCount + 1));
            return true;  // retry
        }
        return false;  // stop retrying
    }
}
