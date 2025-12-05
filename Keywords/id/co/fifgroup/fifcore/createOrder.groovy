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
import java.util.Calendar

public class createOrder {
	@Keyword
	def newOrder(String businessType) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/span_BM_Menu'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/span_receive_Order'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/btn_orderTracking'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/btn_New_Individual'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/01_button_newOrder', [('businessType') : businessType]))
	}

	@Keyword
	def newOrderReceiveOrder(String businessType) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/btn_orderTracking'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/btn_New_Individual'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/01_button_newOrder', [('businessType') : businessType]))
	}

	@Keyword
	def formOrder(String companyID, String businessUnit, String branch, String platform, String ojk, String credit, String subcredit, String sektor) {
		WebUI.setText(findTestObject('FIFCORE/form_Intial_Order/1_Order/1_companyID/select_companyId'), companyID)
		WebUI.sendKeys(findTestObject('FIFCORE/form_Intial_Order/1_Order/1_companyID/select_companyId'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_businessUnit'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), businessUnit)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : businessUnit]))
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/02 txtBranch'), branch)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/02 txtBranch'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('FIFCORE/form_Intial_Order/1_Order/3_Platform/select_Platform'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/03 varPlatform', [('platform') : platform]))
		if (platform == 'SYARIAH'){
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/04 ifSyariah'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/05 murabahah'))
		} else {
			KeywordUtil.logInfo('Platform = KONVENSIONAL')
		}
		WebUI.delay(1)
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/08 ojk'))
		WebUI.delay(1)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), ojk)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : ojk]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/06 creditObject'))
		WebUI.delay(1)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), credit)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : credit]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/07 subCreditObject'))
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), subcredit)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : subcredit]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/09 sectorEconomi'))
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), sektor)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		WebUI.delay(1)
		WebUI.waitForPageLoad(2)
	}

	@Keyword
	def formOrderMMQ(String companyID, String businessUnit, String branch, String platform, String subPlatform, String ojk, String credit, String subcredit, String sektor) {
		WebUI.setText(findTestObject('FIFCORE/form_Intial_Order/1_Order/1_companyID/select_companyId'), companyID)
		WebUI.sendKeys(findTestObject('FIFCORE/form_Intial_Order/1_Order/1_companyID/select_companyId'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_businessUnit'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), businessUnit)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : businessUnit]))
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/02 txtBranch'), branch)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/02 txtBranch'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('FIFCORE/form_Intial_Order/1_Order/3_Platform/select_Platform'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/03 varPlatform', [('platform') : platform]))
		if (platform == 'SYARIAH'){
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/04 ifSyariah'))
			if(subPlatform == 'MUSYARAKAH MUTANAQISHAH') {
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/29_cb_MusyarakahMutanaqishah'))
			}else if (subPlatform == 'AL BAI WA AL ISTIJAR'){
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/28_cb_AlBaiWaAlIstijar'))
			}
		} else {
			KeywordUtil.logInfo('Platform = KONVENSIONAL')
		}
		WebUI.delay(1)
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/08 ojk'))
		WebUI.delay(1)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), ojk)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : ojk]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/06 creditObject'))
		WebUI.delay(1)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), credit)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : credit]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/07 subCreditObject'))
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), subcredit)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : subcredit]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/09 sectorEconomi'))
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), sektor)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		WebUI.delay(1)
		WebUI.waitForPageLoad(2)
	}

	@Keyword
	def initialInfo(String nik, String custName, String title, String placeBirth, String tglLahir, String namaIbu, String gender, String fullname, String marital,
			String occupationonId ,String occupation, String wp, String education, String wpm, String ojk, String subOccupation) {
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/1_idType/select_idType'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/2_NIK/input_NIK'), nik)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/3_customerName/input_custName'), custName)
		WebUI.setText(findTestObject('FIFCORE/form_Intial_Order/2_custInfo/3_customerName/input_custTitle'), title)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/4_birthInfo/input_placeOfBirth'), placeBirth)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/4_birthInfo/input_DOB'), tglLahir)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/5_motherName/input_motherName'), namaIbu)
		if (gender == 'MALE'){
			KeywordUtil.logInfo('Gender = MALE')
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/6_gender/select_gender'), Keys.chord(Keys.DOWN, Keys.ENTER))
		} else {
			KeywordUtil.logInfo('Gender = FEMALE')
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/6_gender/select_gender'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.ENTER))
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/7_checkCustomer/check_customerInfo'))
		WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/7_checkCustomer/check_popUp'), 10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/7_checkCustomer/btn_OK'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/8_checkDuplicate/check_Duplicate'))
		WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/8_checkDuplicate/check_popUp'), 5, FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/8_checkDuplicate/btn_OK'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/9_custFullName/input_custFullName'), fullname)
		if(marital == 'DIVORCED') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.ENTER))
		} else if(marital == 'MARRIED') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(marital == 'SINGLE') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(marital == 'OTHERS') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		}

		//Checkpoint
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/12_Occupation/select_Occupation'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupation)
		//WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		//WebUI.waitForPageLoad(10)
		if(occupation == 'WIRASWASTA' || occupation == 'TIDAK TETAP' || occupation == 'LIMBAH' || occupation == 'PENGOBATAN ALTERNATIF') {
			KeywordUtil.logInfo('Occupation = '+ occupation)
		} else {
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/11_button_subOccupatio'))
			//WebUI.delay(1)
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), subOccupation)
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
			//WebUI.waitForPageLoad(10)
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/12_button_occoOnI'))
		//WebUI.waitForPageLoad(3)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationonId)
		//WebUI.waitForPageLoad(3)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		//WebUI.waitForPageLoad(10)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/13_workingPeriod/input_workingPeriodY'), wp)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//		WebUI.waitForPageLoad(2)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		//		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/14_educationInfo/select_educationInfo'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), education)
		//WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : education]))
		//WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'))
		WebUI.waitForPageLoad(10)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.DOWN))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.DOWN))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.DOWN))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.ENTER))
		//WebUI.waitForPageLoad(2)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/20 selectOccupation'))
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), occupation)
		//		WebUI.delay(1)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//		WebUI.delay(2)
		//		WebUI.waitForPageLoad(2)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		//		WebUI.delay(2)
		//WebUI.waitForPageLoad(10)
		//Occupation on ID
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/12_button_occoOnI'))
		//WebUI.waitForPageLoad(3)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationonId)
		//WebUI.waitForPageLoad(3)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		//WebUI.waitForPageLoad(10)
		//Sub Occupation
		if(occupation == 'WIRASWASTA' || occupation == 'TIDAK TETAP' || occupation == 'LIMBAH' || occupation == 'PENGOBATAN ALTERNATIF') {
			KeywordUtil.logInfo('Occupation = '+ occupation)
		} else {
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/11_button_subOccupatio'))
			//WebUI.delay(1)
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), subOccupation)
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
			//WebUI.waitForPageLoad(10)
		}
		//Sub Occupation
		if(occupation == 'WIRASWASTA' || occupation == 'TIDAK TETAP' || occupation == 'LIMBAH' || occupation == 'PENGOBATAN ALTERNATIF') {
			KeywordUtil.logInfo('Occupation = '+ occupation)
		} else {
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/11_button_subOccupatio'))
			//WebUI.delay(1)
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), subOccupation)
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
			//WebUI.waitForPageLoad(10)
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/12_button_occoOnI'))
		//WebUI.waitForPageLoad(3)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationonId)
		//WebUI.waitForPageLoad(3)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		//WebUI.waitForPageLoad(10)
	}

	@Keyword
	def initialInfoMMQ(String nik, String custName, String title, String placeBirth, String tglLahir, String namaIbu, String gender, String fullname, String marital,
			String occupationonId ,String occupation, String wp, String education, String wpm, String ojk, String subOccupation) {
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/1_idType/select_idType'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/2_NIK/input_NIK'), nik)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/3_customerName/input_custName'), custName)
		WebUI.setText(findTestObject('FIFCORE/form_Intial_Order/2_custInfo/3_customerName/input_custTitle'), title)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/4_birthInfo/input_placeOfBirth'), placeBirth)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/4_birthInfo/input_DOB'), tglLahir)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/5_motherName/input_motherName'), namaIbu)
		if (gender == 'MALE'){
			KeywordUtil.logInfo('Gender = MALE')
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/6_gender/select_gender'), Keys.chord(Keys.DOWN, Keys.ENTER))
		} else {
			KeywordUtil.logInfo('Gender = FEMALE')
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/6_gender/select_gender'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.ENTER))
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/7_checkCustomer/check_customerInfo'))
		WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/7_checkCustomer/check_popUp'), 10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/7_checkCustomer/btn_OK'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/8_checkDuplicate/check_Duplicate'))
		WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/8_checkDuplicate/check_popUp'), 5, FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/8_checkDuplicate/btn_OK'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/9_custFullName/input_custFullName'), fullname)
		if(marital == 'DIVORCED') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.ENTER))
		} else if(marital == 'MARRIED') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(marital == 'SINGLE') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(marital == 'OTHERS') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		}

		//Checkpoint
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/12_Occupation/select_Occupation'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupation)
		//WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		//WebUI.waitForPageLoad(10)
		if(occupation == 'WIRASWASTA' || occupation == 'TIDAK TETAP' || occupation == 'LIMBAH' || occupation == 'PENGOBATAN ALTERNATIF') {
			KeywordUtil.logInfo('Occupation = '+ occupation)
		} else {
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/11_button_subOccupatio'))
			//WebUI.delay(1)
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), subOccupation)
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
			//WebUI.delay(1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
			//WebUI.waitForPageLoad(10)
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/12_button_occoOnI'))
		//WebUI.waitForPageLoad(3)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationonId)
		//WebUI.waitForPageLoad(3)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		//WebUI.waitForPageLoad(10)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/13_workingPeriod/input_workingPeriodY'), wp)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//		WebUI.waitForPageLoad(2)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		//		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/14_educationInfo/select_educationInfo'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), education)
		//WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : education]))
		//WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/13_workingPeriod/span_workingMonth', [('wpm') : wpm]))

	}
	@Keyword
	def formVerificationAddress(String address, String rt, String rw, String kodePos, String kodePos2, String occupation) {

		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_Address'), address)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_RT'), rt)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_RW'), rw)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_zipCode'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), kodePos)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_zipCode', [('businessUnit') : kodePos2]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_dataFirstSubZipCode'))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_subZipCodeCode', [('subkodepos') : kodePos2]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_houseStatus'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_houseStatus2'), Keys.chord(Keys.DOWN, Keys.ENTER))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/20 selectOccupation'))
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), occupation)
		//		WebUI.delay(1)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//		WebUI.delay(2)
		//		WebUI.waitForPageLoad(2)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		//		WebUI.delay(2)
	}

	@Keyword
	def formVerificationAddress2(String address, String rt, String rw, String kodePos, String kodePos2, String occupation) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_Address'), address)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_RT'), rt)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_RW'), rw)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_zipCode'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), kodePos)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_zipCode', [('businessUnit') : kodePos2]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_dataFirstSubZipCode2'))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_subZipCodeCode', [('subkodepos') : kodePos2]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_houseStatus'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_houseStatus2'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/20 selectOccupation'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), occupation)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.delay(2)
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		WebUI.delay(2)
	}

	@Keyword
	def contactInfo(String contact, String contactInfo, String contact2, String contactInfo2) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/add_contactInfo'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/select_contactType'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/17 optionContact', [('contact') : contact]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_mobilePhone1'), contactInfo)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/checkList'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/add_contactInfo'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/select_contactType2'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/17 optionContact', [('contact') : contact2]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_mobilePhone2'), contactInfo2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/checklist2'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/checklistPrimary'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/checklist_primary_fristPhone'))
	}

	@Keyword
	def contactInfoMMQ(String contact, String contactInfo, String contact2, String contactInfo2, String contact3, String email) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/add_contactInfo'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/select_contactType'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/17 optionContact', [('contact') : contact]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_mobilePhone1'), contactInfo)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/checkList'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/add_contactInfo'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/select_contactType2'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/17 optionContact', [('contact') : contact2]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_mobilePhone2'), contactInfo2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/chk_Primary2'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/chk_Smartphone2'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/add_contactInfo'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/select_contactType3'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/17 optionContact', [('contact') : contact3]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_Email'), email)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/chk_Primary3'))
	}

	@Keyword
	def objectInfo(String tenor, String objGroup, String dealerID, String objCode, String colour, String price, String dp, String installment) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/input_tenorM'), tenor)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/add_Product'))
		WebUI.setText(findTestObject('FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_objGroup'), objGroup)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_Dealer'), dealerID)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_newUsed'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_objCode'), objCode)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_unitAvailbility'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_Colour'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), colour)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		WebUI.waitForPageLoad(2)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_unitPrice'), price)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_unitPrice'), Keys.chord(Keys.TAB))
		WebUI.waitForPageLoad(2)
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_grossDpDealer'), 2)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_grossDpDealer'), dp)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_grossDpDealer'), Keys.chord(Keys.TAB))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_installmentAmt'), installment)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_installmentAmt'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/check_bpkbSameCust'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/click_btnOK'))
	}

	@Keyword
	def objectInfoMMQ(String waktuFasilitas, String objGroup, String dealerID, String objCode, String colour, String noChassis, String noEngine, String km, String year, String stnkUntil,
			String tobeTransfer, String amountCredit, String installment) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/input_WaktuFasilitas'), waktuFasilitas)

		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/add_Product'))
		WebUI.setText(findTestObject('FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_objGroup'), objGroup)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_Dealer'), dealerID)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_newUsed'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_objCode'), objCode)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_unitAvailbility'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/01 color'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), colour)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		WebUI.waitForPageLoad(2)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/02 txtChassisNumber'), noChassis)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/03 txtEngineNumber'), noEngine)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/04 txtKM'), km)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/05 txtYear'), year)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/06 txtSTNK'), stnkUntil)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/07 btnCheckAppraisal'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/08 tobeTransfer'), tobeTransfer)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/09 amountCredit'), amountCredit)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/10 installmentPerUnit'), installment)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/11 bpkbSameAsKTP'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/click_btnOK'))
	}

	@Keyword
	def objectInfoMPF(String tenor, String objGroup, String dealerID, String objCode, String price, String dp, String installment) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/input_tenorM'), tenor)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/add_Product'))
		WebUI.setText(findTestObject('FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_objGroup'), objGroup)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_Dealer'), dealerID)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_objCode'), objCode)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/MPF/01 txtPrice'), price)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/MPF/02 txtGDP'), dp)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/MPF/03 txtInstallment'), installment)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_unitAvailbility'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/click_btnOK'))
	}

	@Keyword
	def objectInfoNMC(String tenor, String objGroup, String dealerID, String objCode, String colour, String price, String dpDealer, String dpFIF, String installment) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/input_tenorM'), tenor)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/add_Product'))
		WebUI.setText(findTestObject('FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_objGroup'), objGroup)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_Dealer'), dealerID)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_newUsed'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_objCode'), objCode)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_unitAvailbility'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_Colour'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), colour)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		WebUI.waitForPageLoad(2)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_unitPrice'), price)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_unitPrice'), Keys.chord(Keys.TAB))
		WebUI.waitForPageLoad(2)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/3_NMC/3_fld_GrossDPDealer'), dpDealer)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/3_NMC/4_fld_GrossDPFIF'), dpFIF)
		//		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_grossDpDealer'), Keys.chord(Keys.TAB))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_installmentAmt'), installment)
		//		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_installmentAmt'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/check_bpkbSameCust'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/click_btnOK'))
	}
	@Keyword
	def objectInfoAutoInvoice(String tenor, String objGroup, String dealerID, String objCode, String colour, String noChassis, String noEngine, String km, String year, String stnkUntil,
			String tobeTransfer, String amountCredit, String installment) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/input_tenorM'), tenor)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/add_Product'))
		WebUI.setText(findTestObject('FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_objGroup'), objGroup)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_Dealer'), dealerID)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_newUsed'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/input_objCode'), objCode)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/select_unitAvailbility'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/01 color'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), colour)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		WebUI.waitForPageLoad(2)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/02 txtChassisNumber'), noChassis)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/03 txtEngineNumber'), noEngine)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/04 txtKM'), km)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/05 txtYear'), year)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/06 txtSTNK'), stnkUntil)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/07 btnCheckAppraisal'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/08 tobeTransfer'), tobeTransfer)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/09 amountCredit'), amountCredit)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/10 installmentPerUnit'), installment)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/11 bpkbSameAsKTP'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/click_btnOK'))
	}

	@Keyword
	def general(String so, String visitDate, String vID) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/1_sourceOrder/input_sourceOrderId'), so)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/18 txtVisitDate'), visitDate)

		// Get current system date and time
		Calendar calendar = Calendar.getInstance()

		// Add one hour to the current time
		calendar.add(Calendar.HOUR_OF_DAY, 1)

		// Extract only the hour part
		int hour = calendar.get(Calendar.HOUR_OF_DAY)

		// Perform click action repeatedly according to the hour
		for (int i = 0; i < hour; i++) {
			println "Clicking... " + (i + 1) + " time(s)"
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/2_visitDate/button_arrow_up'))
			// Add a delay between clicks if needed
			// Thread.sleep(1000) // Add 1 second delay between clicks (uncomment if needed)
		}

		//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/2_visitDate/inputText_promiseToVisit'), Keys.chord(Keys.CONTROL, "a"))
		//WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/2_visitDate/input_timeVisit'), '1700')
		//WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/2_visitDate/inputText_promiseToVisitInvalid'), '1800')
		//		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/19 txtTime'), Keys.chord(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE))
		//		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/19 txtTime'), Keys.chord(Keys.NUMPAD1, Keys.NUMPAD5, Keys.NUMPAD0, Keys.NUMPAD0))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/23 ceklisPreFlag'))
		WebUI.delay(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/6_dropDown_sendVia'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/7_select_sendVia', [('sendVia') : 'JASA']))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/22 txtVerifier'), vID)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/22 txtVerifier'), Keys.chord(Keys.TAB))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/24 jasaPengiriman'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/8_button_verifierId'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/9_btnFind_infoVerifierID'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/10_datFirst'))
	}

	@Keyword
	def generalMPF(String so, String visitDate, String vID, String caCoord) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/1_sourceOrder/input_sourceOrderId'), so)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/18 txtVisitDate'), visitDate)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/19 txtTime'), Keys.chord(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/19 txtTime'), Keys.chord(Keys.NUMPAD0, Keys.NUMPAD9, Keys.NUMPAD0, Keys.NUMPAD0))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/23 ceklisPreFlag'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/22 txtVerifier'), vID)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/22 txtVerifier'), Keys.chord(Keys.TAB))
		WebUI.delay(2)
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/MPF/04 txtCACoord'), caCoord)
		//		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/MPF/04 txtCACoord'), Keys.chord(Keys.TAB))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/24 jasaPengiriman'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
	}

	@Keyword
	def salesInfo(String salesType, String salesID) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/1_addRow'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/select_salesType'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/25 varSalesType', [('salesType') : salesType]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID1'), salesID)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID1'), Keys.chord(Keys.TAB))
	}

	@Keyword
	def salesInfoUFI(String salesType1, String salesIdInfo1, String salesType2, String salesIdInfo2, String salesType3, String salesIdInfo3) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/1_addRow'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/select_salesType'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/25 varSalesType', [('salesType') : salesType1]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID1'), salesIdInfo1)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID1'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/1_addRow'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/select_salesType2'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/25 varSalesType', [('salesType') : salesType2]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID2'), salesIdInfo2)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID2'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/1_addRow'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/select_salesType3'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/25 varSalesType', [('salesType') : salesType3]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID3'), salesIdInfo3)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID3'), Keys.chord(Keys.TAB))
	}

	@Keyword
	def salesInfoMPF(String salesType1, String salesIdInfo1, String salesType2, String salesIdInfo2) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/1_addRow'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/select_salesType'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/25 varSalesType', [('salesType') : salesType1]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID1'), salesIdInfo1)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID1'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/1_addRow'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/select_salesType2'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/25 varSalesType', [('salesType') : salesType2]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID2'), salesIdInfo2)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/6_salesInfo/input_aoID2'), Keys.chord(Keys.TAB))
	}

	@Keyword
	def addDocument(String ktp, String kk, String ktpPasangan) {
		//		def projectDir = RunConfiguration.getProjectDir()
		//		Path projectPath = Paths.get(projectDir)
		//		Path imageFile1 = projectPath.resolve('Data Files').resolve(ktp)
		//		Path imageFile2 = projectPath.resolve('Data Files').resolve(kk)
		//		Path imageFile3 = projectPath.resolve('Data Files').resolve(ktpPasangan)
		//		String jpgFile = imageFile1
		//		String jpgFile2 = imageFile2
		//		String jpgFile3 = imageFile3

		// Define the file path relative to the project directory
		String filePath = '/Data Files/ktp testing.jpeg'

		// Concatenate the file path with the project directory
		String jpgFile = RunConfiguration.getProjectDir() + filePath

		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/7_documentChecklist/select_docChecklist'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('FIFCORE/form_Intial_Order/7_documentChecklist/tick_docNameKTP'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('FIFCORE/form_Intial_Order/7_documentChecklist/uploadDoc_KTP'))
		WebUI.waitForPageLoad(10)
		WebUI.uploadFile(findTestObject('Object Repository/FIFCORE/Reusable Element/18_upload_doc'), jpgFile)
		//utilities.uploadFile(findTestObject('Object Repository/FIFCORE/NewOrder/26 varBtnBrowse'), jpgFile)
		WebUI.delay(2)
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/7_documentChecklist/btn_ok'))
		//		WebUI.waitForPageLoad(10)
		//		WebUI.click(findTestObject('FIFCORE/form_Intial_Order/7_documentChecklist/tick_docNameKK'))
		//		WebUI.waitForPageLoad(10)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/7_documentChecklist/uploadDoc_KK'))
		//		WebUI.waitForPageLoad(10)
		//		WebUI.uploadFile(findTestObject('Object Repository/FIFCORE/Reusable Element/18_upload_doc'), jpgFile)
		//		//		utilities.uploadFile(findTestObject('Object Repository/FIFCORE/NewOrder/26 varBtnBrowse'), jpgFile2)
		//		//		WebUI.delay(2)
		//		WebUI.waitForPageLoad(10)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/7_documentChecklist/btn_ok'))
		//		WebUI.waitForPageLoad(10)
		//		WebUI.click(findTestObject('FIFCORE/form_Intial_Order/7_documentChecklist/tick_docNameKTPIstri'))
		//		WebUI.waitForPageLoad(10)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/7_documentChecklist/uploadDoc_KTPIstri'))
		//		WebUI.waitForPageLoad(10)
		//		WebUI.uploadFile(findTestObject('Object Repository/FIFCORE/Reusable Element/18_upload_doc'), jpgFile)
		//		//		utilities.uploadFile(findTestObject('Object Repository/FIFCORE/NewOrder/26 varBtnBrowse'), jpgFile3)
		//		//		WebUI.delay(2)
		//		WebUI.waitForPageLoad(10)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/7_documentChecklist/btn_ok'))
		//		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/7_documentChecklist/btn_okUpload'))
		WebUI.waitForPageLoad(10)
	}

	@Keyword
	def promo(String calculationMethod , String promo) {
		WebUI.delay(1)
		WebUI.focus(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'))
		if(calculationMethod == 'DECLINE') {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'), Keys.chord(Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'ANNUITY') {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'NEW DECLINE (IRREGULAR CASHFLOW)') {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'BASED ON CUSTOMER CASHFLOW') {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'BALLOON') {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'FIXED PRINCIPAL') {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'STEP UP (BASED ON O/S PRINCIPAL)') {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'STEP DOWN (BASED ON O/S PRINCIPAL)') {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'CUSTOM BALLOON') {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'SEASONAL') {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		}
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/16 varCalculationMethod', [('calculationMethod') : calculationMethod]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/14 frequency'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/14 frequency'), Keys.chord(Keys.DOWN, Keys.ENTER))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/18 varFrequency'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/15 frequencySecond'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/15 frequencySecond'), Keys.chord(Keys.DOWN, Keys.ENTER))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/17 select1'))
		if(promo == 'Yes') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/12 checkedPromo'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/19 promo'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
			WebUI.waitForPageLoad(2)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		} else {
			KeywordUtil.logInfo('Tidak memilih promo')
		}
	}

	@Keyword
	def promoMPF(String calculationMethod) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/13 calculationMethod'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/16 varCalculationMethod', [('calculationMethod') : calculationMethod]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/14 frequency'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/18 varFrequency'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/15 frequencySecond'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/17 select1'))
	}

	@Keyword
	def promoMMQ(String installmentType) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/input_Installment Type'))

		switch (installmentType) {
			case 'ANNUITY':
					WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_InstallmentType_ANNUITY')); break;
			case 'NEW DECLINE (IRREGULAR CASHFLOW)' :
					WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_InstallmentType_NEW DECLINE (IRREGULAR CASHFLOW)')); break;
			case 'BASED ON CUSTOMER CASHFLOW' :
					WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_InstallmentType_BASED ON CUSTOMER CASHFLOW')); break;
			case 'BALLOON':
					WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_InstallmentType_BALLOON')); break;
			case 'FIXED PRINCIPAL' :
					WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_InstallmentType_FIXED PRINCIPAL')); break;
			case 'STEP UP (BASED ON O/S PRINCIPAL)' :
					WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_InstallmentType_STEP UP (BASED ON OS PRINCIPAL)')); break;
			case 'STEP DOWN (BASED ON O/S PRINCIPAL)':
					WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_InstallmentType_STEP DOWN (BASED ON OS PRINCIPAL)')); break;
			case 'CUSTOM BALLOON' :
					WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_InstallmentType_CUSTOM BALLOON')); break;
			case 'SEASONAL' :
					WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_InstallmentType_SEASONAL')); break;
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/input_Frequency'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_Frequency_monthly'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/input_NumberFrequency'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/2_Syariah/cb_FrequencyNumber_Row2'))

	}
	@Keyword
	def inputApCabang() {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/8_apCabang/01_button_addRow'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/8_apCabang/02_button_apCabang'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/9_btnFind_infoVerifierID'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/8_apCabang/03_dataFirst_apCabang'))
	}

	@Keyword
	def submitData() {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Submit'))
		WebUI.waitForPageLoad(60)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
		WebUI.waitForPageLoad(60)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/form_Intial_Order/9_Update/01 rejectTreatment'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Reject Treatment')
		}
		WebUI.waitForPageLoad(60)
		String teksOrder = WebUI.getText(findTestObject('Object Repository/FIFCORE/NewOrder/27 getTextOrder')).replaceAll("[^0-9.]", "")
		GlobalVariable.teksOrder = teksOrder
		KeywordUtil.logInfo('Nomor Order : ' + GlobalVariable.teksOrder)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		WebUI.waitForPageLoad(60)
	}
	@Keyword
	def submitDataMMQ(String ojk, String occupationonId, String occupation, String subOccupation) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Submit'))
		WebUI.waitForPageLoad(60)
		while(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/form_Intial_Order/msg_validasi'), 1, FailureHandling.OPTIONAL)) {
			//input ojk
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/08 ojk'))
			WebUI.delay(1)
			WebUI.acceptAlert(FailureHandling.OPTIONAL)
			WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), ojk)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
			WebUI.waitForPageLoad(2)
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : ojk]))
			WebUI.waitForPageLoad(2)
			//Occupation
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/12_Occupation/select_Occupation'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupation)

			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
			//WebUI.waitForPageLoad(2)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
			//Sub Occupation
			if(occupation == 'WIRASWASTA' || occupation == 'TIDAK TETAP' || occupation == 'LIMBAH' || occupation == 'PENGOBATAN ALTERNATIF') {
				KeywordUtil.logInfo('Occupation = '+ occupation)
			} else {
				//WebUI.delay(1)
				WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/11_button_subOccupatio'))
				//WebUI.delay(1)
				WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), subOccupation)
				//WebUI.delay(1)
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
				//WebUI.delay(1)
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
				//WebUI.waitForPageLoad(10)
			}
			//input Occupation ID
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/12_button_occoOnI'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationonId)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))

			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Submit'))
			//			WebUI.waitForPageLoad(60)
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
		WebUI.waitForPageLoad(60)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/form_Intial_Order/9_Update/01 rejectTreatment'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Reject Treatment')

		}
		WebUI.waitForPageLoad(60)
		WebUI.delay(2)
		String teksOrder = WebUI.getText(findTestObject('Object Repository/FIFCORE/NewOrder/27 getTextOrder')).replaceAll("[^0-9.]", "")
		GlobalVariable.teksOrder = teksOrder
		KeywordUtil.logInfo('Nomor Order : ' + GlobalVariable.teksOrder)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		WebUI.waitForPageLoad(60)
	}
}
