package id.co.fifgroup.fifcore

import org.openqa.selenium.WebElement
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
import com.kms.katalon.core.webui.driver.DriverFactory

public class submitClop {
	@Keyword
	def goToMenuClop() {
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/btn_New_Individual'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 btnClop'))
	}

	@Keyword
	def formClop(String noContract, String noAppraisal, String flagClop, String ojk) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/02 btnCheckContract'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/CLOP/03 txtLastContractNumber'), noContract)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/04 btnCheckContractForm'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/CLOP/05 txtAppraisalNumber'), noAppraisal)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/06 btnCheckAppraisalForm'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
		WebUI.delay(1)
		if(WebUI.verifyElementClickable(findTestObject('Object Repository/FIFCORE/CLOP/07 selectFlag'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/07 selectFlag'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/08 flagClop', [('flagClop') : flagClop]))
		} else {
			KeywordUtil.logInfo('Flag CLOP tidak clickable')
		}

		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/08 ojk'))
		WebUI.delay(1)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), ojk)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)

		//		boolean noOrderPresent = WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/Update Scrum 2/13_alertPopUp_harusDiisi'), 1, FailureHandling.OPTIONAL)
		//		if(noOrderPresent) {
		//			WebUI.waitForPageLoad(2)
		//			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/08 ojk'))
		//			WebUI.delay(1)
		//			WebUI.acceptAlert(FailureHandling.OPTIONAL)
		//			WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), ojk)
		//			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		//			WebUI.waitForPageLoad(2)
		//		}else {
		//			println('Continue')
		//		}

		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : ojk]))
		WebUI.waitForPageLoad(2)
	}

	@Keyword
	def updateCustomerInfo(String occupationOnId, String occupation, String subOccupation, String wp) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/01 btnUpdate'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/02 txtOccupationId'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationOnId)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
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
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/13_workingPeriod/input_workingPeriodY'), wp)
		WebUI.delay(1)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/13_workingPeriod/input_workingPeriodY'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'))
		WebUI.waitForPageLoad(10)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.DOWN))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.DOWN))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.DOWN))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.ENTER))

		//		WebUI.focus(findTestObject('Object Repository/FIFCORE/NewOrder/13 varMonthPeriodeWork', [('wpm') : wpm]))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/13 varMonthPeriodeWork', [('wpm') : wpm]))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'))
		//		WebUI.delay(1)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/12 txtVarMonthPeriode', [('wpm') : wpm]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/02 txtOccupationId'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationOnId)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
	}

	@Keyword
	def detailCustomer(String stnkValidUntil, String colour, String amountTransfer, String amountCredit, String installment,
			String officeLine1,	String officeLine2, String officeLine3, String occupationOnId) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/04 btnDetail'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/06 btnCheckAppraisalForm'))
		if(WebUI.verifyElementChecked(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/05 checkBpkbAsSameKtp'), 2, FailureHandling.OPTIONAL)) {
			KeywordUtil.logInfo('BPBK sudah terceklis')
		} else {
			WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/05 checkBpkbAsSameKtp'))
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/06 unitAvailable'))
		WebUI.delay(1)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/06 unitAvailable'), Keys.chord(Keys.DOWN))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/06 unitAvailable'), Keys.chord(Keys.ENTER))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/08 txtStnkValidUntil'), stnkValidUntil)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/CLOP/17 colour'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/17 colour'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), colour)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
			WebUI.waitForPageLoad(2)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Colour')
		}
		WebUI.clearText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/09 txtTransfer'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/09 txtTransfer'), amountTransfer)
		WebUI.clearText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/10 txtAmountCredit'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/10 txtAmountCredit'), amountCredit)
		WebUI.clearText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/21 txtInstallment'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/21 txtInstallment'), installment)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
		if(WebUI.verifyElementChecked(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/13 primaryFirst'), 2, FailureHandling.OPTIONAL)) {
			KeywordUtil.logInfo('Nomor Pertama Sudah Checklist')
		} else {
			WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/13 primaryFirst'))
		}
		if(WebUI.verifyElementChecked(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/checklistPrimary'), 2, FailureHandling.OPTIONAL)) {
			KeywordUtil.logInfo('Nomor Kedua Sudah Checklist')
		} else {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/checklistPrimary'))
		}
		if(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/15 officeFixedLine'), 2, FailureHandling.OPTIONAL)) {
			WebUI.clearText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/16 txtOfficeLine1'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/16 txtOfficeLine1'), officeLine1)
			WebUI.clearText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/17 txtOfficeLine2'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/17 txtOfficeLine2'), officeLine2)
			WebUI.clearText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/18 txtOfficeLine3'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/18 txtOfficeLine3'), officeLine3)
			if(WebUI.verifyElementChecked(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/19 primaryThird'), 2, FailureHandling.OPTIONAL)) {
				KeywordUtil.logInfo('Nomor Ketiga Sudah Checklist')
			} else {
				WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/19 primaryThird'))
			}
		} else {
			KeywordUtil.logInfo('Nomor Kedua Sudah Checklist')
		}
		WebUI.waitForPageLoad(50)
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/02 txtOccupationId'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationOnId)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
	}

	@Keyword
	def promo(String calculationMethod , String promo) {
		if(calculationMethod == 'DECLINE') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'), Keys.chord(Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'ANNUITY') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'NEW DECLINE (IRREGULAR CASHFLOW)') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'BASED ON CUSTOMER CASHFLOW') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'BALLOON') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'FIXED PRINCIPAL') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'STEP UP (BASED ON O/S PRINCIPAL)') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'STEP DOWN (BASED ON O/S PRINCIPAL)') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'CUSTOM BALLOON') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(calculationMethod == 'SEASONAL') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/14_inputText_installmentCalcMethod'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		}
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/16 varCalculationMethod', [('calculationMethod') : calculationMethod]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/15_select_frequency'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/15_select_frequency'), Keys.chord(Keys.ARROW_UP))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/15_select_frequency'), Keys.chord(Keys.ENTER))
		//WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/16_first_select_frequency'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/17_button_secondFreq'))
		//WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/18_select_secondFreq'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/17_button_secondFreq'), Keys.chord(Keys.ARROW_UP))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/17_button_secondFreq'), Keys.chord(Keys.ENTER))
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
	def submitData(String occupationOnId) {
		WebUI.waitForPageLoad(50)
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/02 txtOccupationId'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationOnId)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		WebUI.waitForPageLoad(60)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Submit'))

		TestObject linkObject = findTestObject('Object Repository/FIFCORE/Update Scrum 2/21_occupatioOnId_status')
		List<WebElement> elements = WebUI.findWebElements(linkObject, 10)
		println(elements)
		def counter = 0
		def isYesAfterSubmit = WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'), 2, FailureHandling.OPTIONAL)
		while(counter < elements.size()) {
			if(isYesAfterSubmit ==  false)
			{
				WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/02 txtOccupationId'))
				WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationOnId)
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
				WebUI.waitForPageLoad(2)
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
				WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Submit'))
				break
			} else {
				println("Kondisi tidak terpenuhi, lanjutkan looping")
			}
			counter++

		}

		//		def someCondition() {
		//			// Implementasikan kondisi sesuai kebutuhan
		//			// Misalnya, kembalikan true jika kondisi terpenuhi, false jika tidak
		//			return counter == 2
		//		}

		//		for (int i = 0;  i < elements.size(); ++i) {
		//
		//		}

		WebUI.waitForPageLoad(60)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
		WebUI.waitForPageLoad(60)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/CLOP/18 blacklist'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Blacklist')
		}
		WebUI.waitForPageLoad(60)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/CLOP/16 custMemilikiOrder'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Button Yes')
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		WebUI.waitForPageLoad(60)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/NewOrder/27 getTextOrder'), FailureHandling.OPTIONAL)) {
			String teksOrder = WebUI.getText(findTestObject('Object Repository/FIFCORE/NewOrder/27 getTextOrder')).replaceAll("[^0-9.]", "")
			GlobalVariable.teksOrder = teksOrder
			KeywordUtil.logInfo('Nomor Order : ' + GlobalVariable.teksOrder)
		} else {
			KeywordUtil.logInfo('No Order Gagal Didapatkan')
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		WebUI.delay(3)
	}

	@Keyword
	def addDocument(String ktp) {
		def projectDir = RunConfiguration.getProjectDir()
		Path projectPath = Paths.get(projectDir)
		Path imageFile1 = projectPath.resolve('Data Files').resolve(ktp)
		String jpgFile = imageFile1

		WebUI.waitForPageLoad(10)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/7_documentChecklist/select_docChecklist'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('FIFCORE/form_Intial_Order/7_documentChecklist/tick_docNameKTP'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('FIFCORE/form_Intial_Order/7_documentChecklist/uploadDoc_KTP'))
		WebUI.waitForPageLoad(10)
		utilities.uploadFile(findTestObject('Object Repository/FIFCORE/NewOrder/26 varBtnBrowse'), jpgFile)
		WebUI.delay(2)
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/7_documentChecklist/btn_ok'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/7_documentChecklist/btn_okUpload'))
		WebUI.waitForPageLoad(10)
	}

	@Keyword
	def submitStrukturUFIUpdate(String installment, String frequencyMonth, String frequencyNumber, String calculatedBy, String interestFlat,
			String interestEffective, String grossAdmin, String advanceArrear, String paymentMethod, String receiveBank, String bankName,
			String accountName, String accountNumber) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/01_button_installment'), FailureHandling.OPTIONAL)
		WebUI.focus(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/31_installment_calcMethodUl'), FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/02_selectOption_installment_variable', [('installment') : installment]), FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/03_selectOption_frequency'), frequencyMonth, false, FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/04_selectOption_frequencyNumber'), frequencyNumber, false, FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/05_selectOption_calculatedBy'), calculatedBy, false)
		if(calculatedBy == 'By Effective Rate') {
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/06_inputText_interestRateEffective'), interestEffective)
		} else{
			KeywordUtil.logInfo('Tidak muncul alert Yes')
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/15_inputText_grossAdmin'), grossAdmin)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/09_selectOption_advanceArrear'), advanceArrear, false)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/29_select_paymentMethod'), paymentMethod, false)
		if(paymentMethod == 'TRANSFER/ ATM') {
			WebUI.waitForPageLoad(10)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/10_inputText_receiveBank'))
			WebUI.delay(2)
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/10_inputText_receiveBank'), Keys.chord(Keys.DOWN))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/10_inputText_receiveBank'), Keys.chord(Keys.ENTER))
			//WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Update Scrum 2/01_button_receiveBank'), 2)
			//WebUI.focus(findTestObject('Object Repository/FIFCORE/Update Scrum 2/02_select_receiveBank'))
			//WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/02_select_receiveBank', [('receiveBank') : receiveBank]))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/03_button_bankName'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), bankName)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/05_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/06_firstRow'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/07_inputText_accountName'), accountName)
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/08_inputText_accountNumber'), accountNumber)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/09_button_checkBankAccount'))
			WebUI.waitForPageLoad(10)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
			WebUI.waitForPageLoad(10)
		} else {
			KeywordUtil.logInfo('Payment Method = Tunai')
		}
	}

	@Keyword
	def submitMS(String schemeCode) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/12 btnAddMS'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/CLOP/13 txtSchemeCode',['addRow' : x]), schemeCode)
	}

	@Keyword
	def submitOrderUFI(String commentInterest) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/11_button_submit'))
		WebUI.waitForPageLoad(100)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
			WebUI.waitForPageLoad(100)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/11_button_submit'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Button OK')
		}
		WebUI.waitForPageLoad(100)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
		WebUI.waitForPageLoad(100)
		boolean interestTidakSesuai = WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/Update Scrum/05 interestTidakSesuai'), 0, FailureHandling.OPTIONAL)
		boolean dpTidakSesuai = WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/CLOP/14 dpTidakSesuai'), 0, FailureHandling.OPTIONAL)
		if(interestTidakSesuai || dpTidakSesuai) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
			WebUI.waitForPageLoad(100)
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/06 txtCommentInterest'), commentInterest)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/07 btnSubmitComment'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Popup Tidak Sesuai')
		}
		if(interestTidakSesuai || dpTidakSesuai) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
			WebUI.waitForPageLoad(100)
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/06 txtCommentInterest'), commentInterest)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/07 btnSubmitComment'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Popup Tidak Sesuai')
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/10 btnOkSucesSubmit'))
		WebUI.waitForPageLoad(500)
		//		String text = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/12 txtInformation'))
		//		KeywordUtil.logInfo(text)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
	}

	@Keyword
	def approvalFirst(String nomorOrder,String remark) {
		boolean btnCredit = WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/CLOP/Approve/01 btnCredit'), 0, FailureHandling.OPTIONAL)
		if(btnCredit) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/Approve/01 btnCredit'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/23_button_ok_sourceNotNUll'), FailureHandling.OPTIONAL)
		}else {
			WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/15 btnException'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/23_button_ok_sourceNotNUll'), FailureHandling.OPTIONAL)
		}


		boolean noOrderPresent = WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/Update Scrum/31 btnNomorOrder',[('nomorOrder') : nomorOrder]), 0, FailureHandling.OPTIONAL)
		if(noOrderPresent) {
			TestObject linkObject = findTestObject('Object Repository/FIFCORE/Update Scrum/31 btnNomorOrder',[('nomorOrder') : nomorOrder])
			List<WebElement> elements = WebUI.findWebElements(linkObject, 10)
			for (int i = 0;  i < elements.size(); ++i) {
				KeywordUtil.logInfo(elements.get(i).toString())
				KeywordUtil.logInfo(elements.toString())
				println('total element: '+elements)
				WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/31 btnNomorOrder', [('nomorOrder') : nomorOrder]))
				WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/32 inputTextRemark'), remark)
				WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/33 buttonApprove'))
				WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/34 buttonOK'))
				WebUI.delay(2)
				WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/19_button_cancel'), FailureHandling.OPTIONAL)
			}
			WebUI.closeBrowser()
		}else {
			println('Continue')
			WebUI.closeBrowser()
		}
	}

	@Keyword
	def objectFinanceBpkbAddress(String province, String city, String kecamatan, String kelurahan, String address,
			String rt, String rw, String bpkbNumber, String bpkbDate) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/16_button_tabObjectFinanced'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/26_button_province'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), province)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/23_text_findResult_zipCode', [('keyword') : province]))
		//city
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/27_button_city'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), city)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/23_text_findResult_zipCode', [('keyword') : city]))
		//kecamatan
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/24_button_kecamatan'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), kecamatan)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/23_text_findResult_zipCode', [('keyword') : kecamatan]))
		//kelurahan
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/25_button_kelurahan'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), kelurahan)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/23_text_findResult_zipCode', [('keyword') : kelurahan]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/17_inputText_address'), address)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/18_inputText_rt'), rt)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/19_inputText_rw'), rw)
		//zipcode
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/20_button_zipCode'))
		//WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), zipcode)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/30_searchResult_zipAndSubZip'))
		//subZipcode
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/28_button_subZipcode'))
		//WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), subZipcode)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/31_searchResult_subZipCode'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/08 bpkbNumber'), bpkbNumber)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/09 bpkbDate'), bpkbDate)
	}
}
