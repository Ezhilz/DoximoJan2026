package com.stepdefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import orge.base.BaseClass;

public class HooksClass extends BaseClass {
	
	@Before
	public void beforeExecution() {
		launchBrowser();
		maximizeWindow();
		loadUrl("https://www.demoblaze.com/");
	}
	@After
	public void afterExecution() {
		quitBrowser();
	}

}
