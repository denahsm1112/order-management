package id.co.fifgroup.fifcore

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import id.co.fifgroup.fifcore.utilities
import java.awt.Robot
import java.awt.event.KeyEvent
import java.util.concurrent.ConcurrentHashMap.KeySetView
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.kms.katalon.core.configuration.RunConfiguration
import internal.GlobalVariable
import java.nio.file.Path
import java.nio.file.Paths
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import org.openqa.selenium.Keys as Keys

public class generateAR {
	@Keyword
	def formGenerateAR(String companyID, String businessUnit, String branch, String invoiceDateFrom, String invoiceDateTo, String teksOrder) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/01 btnCompany'))
		// Main loop
		while (true) {
			try {
				// Accept alert if present within 5 seconds
				WebUI.acceptAlert(5)
				println("Alert accepted.")
			} catch (Exception e) {
				println("No alert present.")
				break // Exit the loop if no alert is present
			}
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), companyID)
		// Main loop
		while (true) {
			try {
				// Accept alert if present within 5 seconds
				WebUI.acceptAlert(5)
				println("Alert accepted.")
			} catch (Exception e) {
				println("No alert present.")
				break // Exit the loop if no alert is present
			}
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		// Main loop
		while (true) {
			try {
				// Accept alert if present within 5 seconds
				WebUI.acceptAlert(5)
				println("Alert accepted.")
			} catch (Exception e) {
				println("No alert present.")
				break // Exit the loop if no alert is present
			}
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : companyID]))
		// Main loop
		while (true) {
			try {
				// Accept alert if present within 5 seconds
				WebUI.acceptAlert(5)
				println("Alert accepted.")
			} catch (Exception e) {
				println("No alert present.")
				break // Exit the loop if no alert is present
			}
		}

		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/02 btnBusinessId'))
		// Main loop
		while (true) {
			try {
				// Accept alert if present within 5 seconds
				WebUI.acceptAlert(5)
				println("Alert accepted.")
			} catch (Exception e) {
				println("No alert present.")
				break // Exit the loop if no alert is present
			}
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), businessUnit)
		// Main loop
		while (true) {
			try {
				// Accept alert if present within 5 seconds
				WebUI.acceptAlert(5)
				println("Alert accepted.")
			} catch (Exception e) {
				println("No alert present.")
				break // Exit the loop if no alert is present
			}
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		while (true) {
			try {
				// Accept alert if present within 5 seconds
				WebUI.acceptAlert(5)
				println("Alert accepted.")
			} catch (Exception e) {
				println("No alert present.")
				break // Exit the loop if no alert is present
			}
		}
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : businessUnit]))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/03 btnBranch'))
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/generate_AR/05 txtBranch'), branch)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/06 btnFind'))
		//		WebUI.waitForPageLoad(2)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : branch]))
		while (true) {
			try {
				// Accept alert if present within 5 seconds
				WebUI.acceptAlert(5)
				println("Alert accepted.")
			} catch (Exception e) {
				println("No alert present.")
				break // Exit the loop if no alert is present
			}
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/04 chechWithHierarchy'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/generate_AR/07 txtInvoiceDateFrom'), invoiceDateFrom)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/generate_AR/08 txtInvoiceDateTo'), invoiceDateTo)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.waitForPageLoad(10)
		WebUI.delay(2)
		WebUI.focus(findTestObject('Object Repository/FIFCORE/generate_AR/09 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/09 btnFind'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		//WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/11 checkNoOrder',[('teksOrder') : teksOrder]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/12_checklistAll'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/10 btnGenerateAR'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.waitForPageLoad(50)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
	}

	@Keyword
	def formGenerateARSingle(String companyID, String businessUnit, String branch, String invoiceDateFrom, String invoiceDateTo, String teksOrder) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/01 btnCompany'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), companyID)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : companyID]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/02 btnBusinessId'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), businessUnit)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : businessUnit]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/04 chechWithHierarchy'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/generate_AR/07 txtInvoiceDateFrom'), invoiceDateFrom)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/generate_AR/08 txtInvoiceDateTo'), invoiceDateTo)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.delay(2)
		WebUI.focus(findTestObject('Object Repository/FIFCORE/generate_AR/09 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/09 btnFind'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/11 checkNoOrder',[('teksOrder') : teksOrder]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/generate_AR/10 btnGenerateAR'))
		WebUI.waitForPageLoad(50)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
	}
}
