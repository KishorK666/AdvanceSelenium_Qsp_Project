package Main_Script;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import Com.DemoWebShop_GenericUtility.BaseTest;
import Com.DemoWebShop_POM.AddNew_Address_Page;
import Com.DemoWebShop_POM.Addresses_Page;

public class TC_001_verifyAddnewAddress_Test extends BaseTest {

	@Test
	public void addAddress() throws InterruptedException, EncryptedDocumentException, IOException {
		Thread.sleep(2000);
		webDriverUtility.javaScriptScrollToElement(driver, homePage.getAddressBtn());
		homePage.getAddressBtn().click();

		Addresses_Page addressPage = new Addresses_Page(driver);
		webDriverUtility.javaScriptScrollToElement(driver, addressPage.getAddNewBtn());
		addressPage.getAddNewBtn().click();

		AddNew_Address_Page addNewAddressPage = new AddNew_Address_Page(driver);
		addNewAddressPage.getFirstnameTextfield().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 0));
		addNewAddressPage.getLastnameTextfield().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 1));
		addNewAddressPage.getEmailTextfield().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 2));

		webDriverUtility.selectByVisibleText(addNewAddressPage.getCountryDrpDwn(),
				fileUtility.readDataFromExcelFile("Sheet1", 1, 3));

		// addNewAddressPage.getCountryDropDown().sendKeys(fileUtility.readDataFromExcelFile("Sheet1",
		// 1, 3));

		addNewAddressPage.getCityTxtField().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 4));
		addNewAddressPage.getAddressTxtField().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 5));
		addNewAddressPage.getZipTxtField().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 6));
		addNewAddressPage.getPhnNmbrTxtField().sendKeys(fileUtility.readDataFromExcelFile("Sheet1", 1, 7));
		addNewAddressPage.getSaveBtn().click();
		Thread.sleep(3000);
		webDriverUtility.webPageScreenshot(driver);

	}

}
