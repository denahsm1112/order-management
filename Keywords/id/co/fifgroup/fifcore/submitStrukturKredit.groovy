package id.co.fifgroup.fifcore

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import org.openqa.selenium.Keys as Keys

import internal.GlobalVariable

public class submitStrukturKredit {

	@Keyword
	def cekUserAppraisalUFI(String branch, String orderNumber, String ddlNavigation1) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/01 txtBranch'), branch)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/02 checkWithHierarcy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/02_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/03_radioButton_varOrderNumber', [('orderNumber') : orderNumber]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/04_button_ddlNavigation'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/05_select_ddlNavigation', [('ddlNavigation') : ddlNavigation1]))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Update Scrum/18 tabelAppraisal'), 0)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/18 tabelAppraisal'))

		String textAppraisal = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/19 getTextAppraisal'), FailureHandling.OPTIONAL)
		String textCreditStructure = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/20 getTextCreditStructure'), FailureHandling.OPTIONAL)
		String textApproval = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/21 getTextApproval'), FailureHandling.OPTIONAL)
		// Mencari indeks dari karakter '-'
		int indexOfDash1 = textAppraisal.indexOf('-');
		int indexOfDash2 = textCreditStructure.indexOf('-');
		int indexOfDash3 = textApproval.indexOf('-');
		// Mengambil substring dari indeks 0 hingga indeks sebelum karakter '-'
		String substring1 = textAppraisal.substring(0, indexOfDash1).trim();
		String substring2 = textCreditStructure.substring(0, indexOfDash2).trim();
		String substring3 = textApproval.substring(0, indexOfDash3).trim();
		// Menampilkan hasil
		GlobalVariable.appraisalUFI = substring1
		GlobalVariable.creditStructureUFI = substring2
		GlobalVariable.approvalUFI = substring3
		KeywordUtil.logInfo('Appraisal UFI: ' + GlobalVariable.appraisalUFI)
		KeywordUtil.logInfo('Credit Structure UFI: ' + GlobalVariable.creditStructureUFI)
		KeywordUtil.logInfo('Approval UFI: ' + GlobalVariable.approvalUFI)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
	}

	@Keyword
	def cekUserProcessNMC (String branch, String orderNumber, String ddlNavigation1, String process) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/01 txtBranch'), branch)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/02 checkWithHierarcy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/02_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/03_radioButton_varOrderNumber', [('orderNumber') : orderNumber]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/04_button_ddlNavigation'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/05_select_ddlNavigation', [('ddlNavigation') : ddlNavigation1]))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Update Scrum/35 a_Process', [('process') : process]), 0)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/35 a_Process', [('process') : process]))

		String textCreditStructure = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/37 getTextPICCreditStructure'), FailureHandling.OPTIONAL)
		String textApproval = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/36 getTextPICApproval'), FailureHandling.OPTIONAL)
		// Mencari indeks dari karakter '-'
		int indexOfDash2 = textCreditStructure.indexOf('-');
		int indexOfDash3 = textApproval.indexOf('-');
		// Mengambil substring dari indeks 0 hingga indeks sebelum karakter '-'
		String substring2 = textCreditStructure.substring(0, indexOfDash2).trim();
		String substring3 = textApproval.substring(0, indexOfDash3).trim();
		// Menampilkan hasil
		GlobalVariable.creditStructureUFI = substring2
		GlobalVariable.approvalUFI = substring3
		KeywordUtil.logInfo('Credit Structure UFI: ' + GlobalVariable.creditStructureUFI)
		KeywordUtil.logInfo('Approval UFI: ' + GlobalVariable.approvalUFI)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
	}

	@Keyword
	def appraisalKreditUFI(String branch, String orderNumber, String ddlNavigation1) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/01 txtBranch'), branch)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/02 checkWithHierarcy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/02_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/03_radioButton_varOrderNumber', [('orderNumber') : orderNumber]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/04_button_ddlNavigation'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/05_select_ddlNavigation', [('ddlNavigation') : ddlNavigation1]))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Update Scrum/18 tabelAppraisal'), 0)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/06_button_edit'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/14 btnDetail'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/15 btnView'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/16 btnOkAppraisal'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/22 btnSave'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/23 btnYes'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
	}

	@Keyword
	def orderKreditUFI(String branch, String orderNumber, String ddlNavigation2) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/01 txtBranch'), branch)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/02 checkWithHierarcy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/02_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/03_radioButton_varOrderNumber', [('orderNumber') : orderNumber]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/04_button_ddlNavigation'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/05_select_ddlNavigation', [('ddlNavigation') : ddlNavigation2]))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Update Scrum/18 tabelAppraisal'), 0)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/06_button_edit'))
	}

	@Keyword
	def orderKreditUFIStruktur(String branch, String orderNumber, String ddlNavigation2) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/01 txtBranch'), branch)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/02 checkWithHierarcy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/02_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/03_radioButton_varOrderNumber', [('orderNumber') : orderNumber]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/04_button_ddlNavigation'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/05_select_ddlNavigation', [('ddlNavigation') : ddlNavigation2]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/06_button_edit'))
	}

	@Keyword
	def submitKreditNMC(String orderNumber, String ddlNavigation) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/02_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/03_radioButton_varOrderNumber', [('orderNumber') : orderNumber]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/04_button_ddlNavigation'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/05_select_ddlNavigation', [('ddlNavigation') : ddlNavigation]))
		//WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/06_button_edit'))
	}

	@Keyword
	def inputDetailOrder(String installment, String frequencyMonth, String frequencyNumber, String calculatedBy, String interestEffective,
			String interestFlat, String netAdmin, String promoFee, String advanceArrear, String paymentMethod) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/01_button_installment'), FailureHandling.OPTIONAL)
		WebUI.focus(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/31_installment_calcMethodUl'), FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/02_selectOption_installment_variable', [('installment') : installment]), FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/03_selectOption_frequency'), frequencyMonth, false, FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/04_selectOption_frequencyNumber'), frequencyNumber, false, FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/05_selectOption_calculatedBy'), calculatedBy, false)
		if(calculatedBy == 'By Effective Rate') {
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/06_inputText_interestRateEffective'), interestEffective)
		} else{
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/14_inputText_interestRateFlat'), interestFlat)
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/07_inputText_netAdmin'), netAdmin)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/08_inputText_promoFee'), promoFee)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/09_selectOption_advanceArrear'), advanceArrear, false)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/10_selectOption_paymentMethod'), paymentMethod, false)
	}

	@Keyword
	def submitOrder() {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/12_button_yes'))
	}

	@Keyword
	def submitOrderUFI(String commentInterest) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/11_button_submit'))
		WebUI.waitForPageLoad(100)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
		WebUI.waitForPageLoad(100)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/Update Scrum/05 interestTidakSesuai'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
			WebUI.waitForPageLoad(100)
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/06 txtCommentInterest'), commentInterest)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/07 btnSubmitComment'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Interest Tidak Sesuai')
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/17_button_okIndex1'), FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/10 btnOkSucesSubmit'), FailureHandling.OPTIONAL)
		WebUI.waitForPageLoad(500)
		//		String text = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/12 txtInformation'))
		//		KeywordUtil.logInfo(text)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'), FailureHandling.OPTIONAL)
	}

	@Keyword
	def validationNetAdminTidakSesuai() {
		String text = WebUI.getText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/13_text_validation_netAdminTidakSesuai'))
		KeywordUtil.logInfo(text)
	}

	@Keyword
	def submitStrukturUFI(String installment, String frequencyMonth, String frequencyNumber, String calculatedBy, String interestFlat, String interestEffective, String grossAdmin, String advanceArrear, String paymentMethod) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/01_button_installment'), FailureHandling.OPTIONAL)
		WebUI.focus(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/31_installment_calcMethodUl'), FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/02_selectOption_installment_variable', [('installment') : installment]), FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/03_selectOption_frequency'), frequencyMonth, false, FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/04_selectOption_frequencyNumber'), frequencyNumber, false, FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/05_selectOption_calculatedBy'), calculatedBy, false)
		if(calculatedBy == 'By Effective Rate') {
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/06_inputText_interestRateEffective'), interestEffective)
		} else{
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/14_inputText_interestRateFlat'), interestFlat)
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/15_inputText_grossAdmin'), grossAdmin)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/09_selectOption_advanceArrear'), advanceArrear, false)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/29_select_paymentMethod'), paymentMethod, false)
	}

	@Keyword
	def submitStrukturUFIUpdate(String installment, String frequencyMonth, String frequencyNumber, String calculatedBy, String interestFlat,
			String interestEffective, String grossAdmin, String advanceArrear, String paymentMethod, String receiveBank, String bankName, String accountName, String accountNumber) {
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
	def submitStrukturNMC(String installment, String frequencyMonth, String frequencyNumber, String calculatedBy, String interestRate,
			String netAdmin, String promoFee, String advanceArrear, String paymentMethod, String receiveBank, String bankName, String accountName, String accountNumber) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/01_button_installment'), FailureHandling.OPTIONAL)
		WebUI.focus(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/31_installment_calcMethodUl'), FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/32_Select Calculation Method', [('installment') : installment]), FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/03_selectOption_frequency'), frequencyMonth, false, FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/04_selectOption_frequencyNumber'), frequencyNumber, false, FailureHandling.OPTIONAL)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/05_selectOption_calculatedBy'), calculatedBy, false)
		if(calculatedBy == 'By Effective Rate') {
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/06_inputText_interestRateEffective'), interestRate)
		} else if(calculatedBy == 'By Flat Rate'){
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/14_inputText_interestRateFlat'), interestRate)
		}else{
			KeywordUtil.logInfo('Tidak muncul alert Yes')
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/07_inputText_netAdmin'), netAdmin)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/08_inputText_promoFee'), promoFee)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/09_selectOption_advanceArrear'), advanceArrear, false)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/10_selectOption_paymentMethod'), paymentMethod, false)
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
