package org.pojo;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orge.base.BaseClass;

public class LoginPojoClass extends BaseClass {
	
	public LoginPojoClass() {
		PageFactory.initElements(driver,this);
	}
	
	//declare web element as private
	@FindBy(id="login2")
	private WebElement logIn;
	
	@FindBy(id="loginusername")
	private WebElement txtUser;
	
	@FindBy(id="loginpassword")
	private WebElement txtPass;
	
	@FindBy(xpath="//button[@onclick='logIn()']")
	private WebElement btn;

	public WebElement getLogIn() {
		return logIn;
	}

	public WebElement getTxtUser() {
		return txtUser;
	}

	public WebElement getTxtPass() {
		return txtPass;
	}

	public WebElement getBtn() {
		return btn;
	}
	

}
