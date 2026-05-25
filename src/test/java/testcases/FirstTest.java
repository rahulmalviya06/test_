package testcases;

import org.testng.annotations.Test;

public class FirstTest {
	@Test(invocationCount = 5)
	public void method() {
		System.out.println("This is my first test case");
	}
}
