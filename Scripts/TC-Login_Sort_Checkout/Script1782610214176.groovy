import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://www.saucedemo.com')

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), 'standard_user')

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), 'qcu24s4901FyWDTwXGr6XA==')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/div_Swag Labs'))

WebUI.click(findTestObject('Page_Swag Labs/button_react-burger-menu-btn'))

WebUI.click(findTestObject('Page_Swag Labs/a_logout_sidebar_link'))

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), 'locked_out_user')

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), 'Yyz8K7n9zSs=')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/h3_Epic sadface_ Username and password do not ma'))

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), '')

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), '9NLz+4tGZcQ=')

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), 'problem_user')

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), 'qcu24s4901FyWDTwXGr6XA==')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/button_react-burger-menu-btn'))

WebUI.click(findTestObject('Page_Swag Labs/a_logout_sidebar_link'))

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), 'performance_glitch_user')

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), 'qcu24s4901FyWDTwXGr6XA==')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/button_react-burger-menu-btn'))

WebUI.click(findTestObject('Page_Swag Labs/a_logout_sidebar_link'))

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), 'qcu24s4901FyWDTwXGr6XA==')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/h3_Epic sadface_ Username and password do not ma'))

WebUI.click(findTestObject('Page_Swag Labs/path_path'))

WebUI.click(findTestObject('Page_Swag Labs/svg_img'))

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), '9NLz+4tGZcQ=')

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), 'standard_user')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/h3_Epic sadface_ Username and password do not ma'))

WebUI.click(findTestObject('Page_Swag Labs/div_Swag Labs_1'))

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), '')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/h3_Epic sadface_ Username and password do not ma'))

WebUI.click(findTestObject('Page_Swag Labs/path_path_1'))

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), 'wrong_username')

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), 'qcu24s4901FyWDTwXGr6XA==')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/h3_Epic sadface_ Username and password do not ma'))

WebUI.click(findTestObject('Page_Swag Labs/svg_img_1'))

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), '')

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), '9NLz+4tGZcQ=')

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), 'standard_user')

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), 'mvDaHE11YKoHu8u6/Uf8lg==')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/h3_Epic sadface_ Username and password do not ma'))

WebUI.click(findTestObject('Page_Swag Labs/svg_img_1'))

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), 'qcu24s4901FyWDTwXGr6XA==')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/button_react-burger-menu-btn'))

WebUI.click(findTestObject('Page_Swag Labs/a_logout_sidebar_link'))

WebUI.setText(findTestObject('Page_Swag Labs/input_Username'), 'standard_user')

WebUI.setEncryptedText(findTestObject('Page_Swag Labs/input_Password'), 'qcu24s4901FyWDTwXGr6XA==')

WebUI.click(findTestObject('Page_Swag Labs/input_login-button'))

WebUI.selectOptionByValue(findTestObject('Page_Swag Labs/select_Name (A to Z)Name (Z to A)Price (low to h'), 'lohi', false)

WebUI.click(findTestObject('Page_Swag Labs/div_7.99'))

WebUI.click(findTestObject('Page_Swag Labs/div_49.99'))

WebUI.selectOptionByValue(findTestObject('Page_Swag Labs/select_Name (A to Z)Name (Z to A)Price (low to h'), 'hilo', false)

WebUI.click(findTestObject('Page_Swag Labs/div_Sauce Labs Fleece Jacket'))

WebUI.click(findTestObject('Page_Swag Labs/button_back-to-products'))

WebUI.selectOptionByValue(findTestObject('Page_Swag Labs/select_Name (A to Z)Name (Z to A)Price (low to h'), 'hilo', false)

WebUI.selectOptionByValue(findTestObject('Page_Swag Labs/select_Name (A to Z)Name (Z to A)Price (low to h'), 'az', false)

WebUI.click(findTestObject('Page_Swag Labs/button_add-to-cart-sauce-labs-backpack'))

WebUI.click(findTestObject('Page_Swag Labs/a_1'))

WebUI.click(findTestObject('Page_Swag Labs/span_1'))

WebUI.click(findTestObject('Page_Swag Labs/button_continue-shopping'))

WebUI.click(findTestObject('Page_Swag Labs/button_remove-sauce-labs-backpack'))

WebUI.click(findTestObject('Page_Swag Labs/button_add-to-cart-sauce-labs-backpack'))

WebUI.click(findTestObject('Page_Swag Labs/button_add-to-cart-sauce-labs-bike-light'))

WebUI.click(findTestObject('Page_Swag Labs/span_1'))

WebUI.click(findTestObject('Page_Swag Labs/button_continue-shopping'))

WebUI.click(findTestObject('Page_Swag Labs/button_remove-sauce-labs-backpack'))

WebUI.click(findTestObject('Page_Swag Labs/button_remove-sauce-labs-bike-light'))

WebUI.click(findTestObject('Page_Swag Labs/button_add-to-cart-sauce-labs-backpack'))

WebUI.click(findTestObject('Page_Swag Labs/a_1'))

WebUI.click(findTestObject('Page_Swag Labs/button_checkout'))

WebUI.setText(findTestObject('Page_Swag Labs/input_First Name'), 'Rachman')

WebUI.setText(findTestObject('Page_Swag Labs/input_Last Name'), 'Perayoga')

WebUI.setText(findTestObject('Page_Swag Labs/input_Zip_Postal Code'), '40551')

WebUI.click(findTestObject('Page_Swag Labs/input_continue'))

WebUI.click(findTestObject('Page_Swag Labs/button_finish'))

WebUI.click(findTestObject('Page_Swag Labs/button_back-to-products'))

WebUI.click(findTestObject('Page_Swag Labs/a_1'))

WebUI.click(findTestObject('Page_Swag Labs/button_continue-shopping'))

WebUI.click(findTestObject('Page_Swag Labs/button_add-to-cart-sauce-labs-backpack'))

WebUI.click(findTestObject('Page_Swag Labs/a_1'))

WebUI.click(findTestObject('Page_Swag Labs/button_checkout'))

WebUI.setText(findTestObject('Page_Swag Labs/input_Last Name'), 'Perayoga')

WebUI.setText(findTestObject('Page_Swag Labs/input_Zip_Postal Code'), '40551')

WebUI.click(findTestObject('Page_Swag Labs/input_continue'))

WebUI.click(findTestObject('Page_Swag Labs/h3_Epic sadface_ Username and password do not ma'))

WebUI.click(findTestObject('Page_Swag Labs/svg_img'))

WebUI.click(findTestObject('Page_Swag Labs/path_path_1'))

WebUI.setText(findTestObject('Page_Swag Labs/input_First Name'), 'Rachman')

WebUI.setText(findTestObject('Page_Swag Labs/input_Last Name'), '')

WebUI.click(findTestObject('Page_Swag Labs/input_continue'))

WebUI.click(findTestObject('Page_Swag Labs/h3_Epic sadface_ Username and password do not ma'))

WebUI.click(findTestObject('Page_Swag Labs/button_error-button'))

WebUI.setText(findTestObject('Page_Swag Labs/input_Zip_Postal Code'), '')

WebUI.setText(findTestObject('Page_Swag Labs/input_Last Name'), 'Perayoga')

WebUI.click(findTestObject('Page_Swag Labs/input_continue'))

WebUI.click(findTestObject('Page_Swag Labs/h3_Epic sadface_ Username and password do not ma'))

WebUI.click(findTestObject('Page_Swag Labs/path_path_1'))

WebUI.click(findTestObject('Page_Swag Labs/button_cancel'))

WebUI.click(findTestObject('Page_Swag Labs/button_continue-shopping'))

WebUI.click(findTestObject('Page_Swag Labs/button_add-to-cart-sauce-labs-bike-light'))

WebUI.click(findTestObject('Page_Swag Labs/a_1'))

WebUI.click(findTestObject('Page_Swag Labs/button_checkout'))

WebUI.setText(findTestObject('Page_Swag Labs/input_First Name'), 'Rachman')

WebUI.setText(findTestObject('Page_Swag Labs/input_Last Name'), 'Perayoga')

WebUI.setText(findTestObject('Page_Swag Labs/input_Zip_Postal Code'), '40551')

WebUI.click(findTestObject('Page_Swag Labs/input_continue'))

WebUI.click(findTestObject('Page_Swag Labs/div_Total_ 43.18'))

WebUI.click(findTestObject('Page_Swag Labs/button_finish'))

