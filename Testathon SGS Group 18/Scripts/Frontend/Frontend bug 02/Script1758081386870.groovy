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

WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost:5173/')

WebUI.click(findTestObject('Object Repository/button_We Need Your Feedback_inline-flex it_bf98a6 (2)'))

WebUI.click(findTestObject('Object Repository/button_Contact_inline-flex items-center jus_751527 (2)'))

WebUI.setText(findTestObject('Object Repository/input_Email_email (2)'), 'minh.dinh4@rmit.edu.vn')

WebUI.setEncryptedText(findTestObject('Object Repository/input_Password_password (2)'), 'zJiA/cIgEQY=')

WebUI.click(findTestObject('Object Repository/html (1)'))

WebUI.click(findTestObject('Object Repository/div_Settings_data-variantdestructivetext-de_2076fc (1)'))

WebUI.click(findTestObject('Object Repository/button_Contact_inline-flex items-center jus_751527 (2)'))

WebUI.setText(findTestObject('Object Repository/input_Email_email (2)'), 'minh.dinh4@rmit.edu.vn')

WebUI.click(findTestObject('Object Repository/div_Email_space-y-2'))

WebUI.setEncryptedText(findTestObject('Object Repository/input_Password_password (2)'), 'GYDmRgS5yd5PL6pQTxDpCg==')

WebUI.click(findTestObject('Object Repository/div_Sign Up_flex min-h-screen items-center _5b2b9f'))

