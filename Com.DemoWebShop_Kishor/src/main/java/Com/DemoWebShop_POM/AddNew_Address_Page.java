package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddNew_Address_Page {
	public AddNew_Address_Page(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	@FindBy(id = "Address_FirstName")
	private WebElement FirstnameTextfield;
	
	@FindBy(id = "Address_LastName")
	private WebElement LastnameTextfield;
	
	@FindBy(id = "Address_Email")
	private WebElement EmailTextfield;
	
	@FindBy(id = "Address_CountryId")
	private WebElement CountryDrpDwn;
	
	@FindBy(id = "Address_City")
	private WebElement CityTxtField;
	
	@FindBy(id = "Address_Address1")
	private WebElement AddressTxtField;
	
	@FindBy(id = "Address_ZipPostalCode")
	private WebElement ZipTxtField;
	
	@FindBy(id = "Address_PhoneNumber")
	private WebElement PhnNmbrTxtField;
	
	@FindBy(xpath = "//input[@value='Save']")
	private WebElement SaveBtn;

	public WebElement getFirstnameTextfield() {
		return FirstnameTextfield;
	}

	public WebElement getLastnameTextfield() {
		return LastnameTextfield;
	}

	public WebElement getEmailTextfield() {
		return EmailTextfield;
	}

	public WebElement getCountryDrpDwn() {
		return CountryDrpDwn;
	}

	public WebElement getCityTxtField() {
		return CityTxtField;
	}

	public WebElement getAddressTxtField() {
		return AddressTxtField;
	}

	public WebElement getZipTxtField() {
		return ZipTxtField;
	}

	public WebElement getPhnNmbrTxtField() {
		return PhnNmbrTxtField;
	}

	public WebElement getSaveBtn() {
		return SaveBtn;
	}
	
}
