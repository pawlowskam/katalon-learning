import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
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

WebUI.callTestCase(findTestCase('Common/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.selectOptionByValue(findTestObject('Page_CURA Healthcare Service/select_Facility'), 'Hongkong CURA Healthcare Center', 
    false)

WebUI.click(findTestObject('Page_CURA Healthcare Service/label_Apply for hospital readmission'))

WebUI.click(findTestObject('Page_CURA Healthcare Service/label_Medicaid'))

WebUI.setText(findTestObject('Page_CURA Healthcare Service/input_Visit Date'), '30/01/2027')

WebUI.setText(findTestObject('Page_CURA Healthcare Service/textarea_Comment'), 'Automated test appointment')

WebUI.click(findTestObject('Page_CURA Healthcare Service/button_btn-book-appointment'))

WebUI.verifyElementText(findTestObject('Page_CURA Healthcare Service/lbl_ConfirmTitle'), 'Appointment Confirmation')

WebUI.verifyElementText(findTestObject('Page_CURA Healthcare Service/lbl_ConfirmFacility'), 'Hongkong CURA Healthcare Center')

WebUI.verifyElementText(findTestObject('Page_CURA Healthcare Service/lbl_ConfirmReadmission'), 'Yes')

WebUI.verifyElementText(findTestObject('Page_CURA Healthcare Service/lbl_ConfirmProgram'), 'Medicaid')

WebUI.verifyElementText(findTestObject('Page_CURA Healthcare Service/lbl_ConfirmVisitDate'), '30/01/2027')

WebUI.verifyElementText(findTestObject('Page_CURA Healthcare Service/lbl_ConfirmComment'), 'Automated test appointment')

WebUI.closeBrowser()

