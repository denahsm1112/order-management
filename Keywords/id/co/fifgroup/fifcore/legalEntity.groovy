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

public class legalEntity {
	@Keyword
	def newOrder() {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/01 menu/01 menuCAP'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/span_receive_Order'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/BM_dashBoard/btn_orderTracking'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/01 menu/02 btnNewLegalEntity'))
	}

	@Keyword
	def formOrder(String companyID, String businessUnit, String branch, String platform, String ojk, String credit, String subcredit, String sektor) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/02 order/01 txtCompany'), companyID)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Legal Entity/02 order/01 txtCompany'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/02 order/02 btnBusinessUnit'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), businessUnit)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : businessUnit]))
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/02 order/03 txtBranch'), branch)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Legal Entity/02 order/03 txtBranch'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/02 order/04 btnPlatform'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/03 varPlatform', [('platform') : platform]))
		if (platform == 'SYARIAH'){
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/04 ifSyariah'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/05 murabahah'))
		} else {
			KeywordUtil.logInfo('Platform = KONVENSIONAL')
		}
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Legal Entity/03 customer info/05 txtKelurahan'), 0)
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/02 order/05 btnOJK'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), ojk)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : ojk]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/02 order/06 btnCreditObjective'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), credit)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : credit]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/02 order/07 btnSubCreditObjective'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), subcredit)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : subcredit]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/02 order/08 btnSectorEconomy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), sektor)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		WebUI.waitForPageLoad(2)
	}

	@Keyword
	def customerInfo(String custNumber) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/03 customer info/01 btnCustomerNo'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/03 customer info/02 txtCustomerNo'), custNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/03 customer info/03 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : custNumber]))
	}

	@Keyword
	def contactInfo() {
		if(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/Legal Entity/03 customer info/04 chkMobilePhone1'), 0, FailureHandling.OPTIONAL)) {
			if(WebUI.verifyElementChecked(findTestObject('Object Repository/FIFCORE/Legal Entity/03 customer info/04 chkMobilePhone1'), 0, FailureHandling.OPTIONAL)) {
				KeywordUtil.logInfo('Nomor Pertama Sudah Checklist')
			} else {
				WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/03 customer info/04 chkMobilePhone1'))
			}
		} else {
			KeywordUtil.logInfo('Nomor Pertama Tidak Ada')
		}
	}

	@Keyword
	def objectInfoAutoInvoice(String tenor, String objGroup, String dealerID, String objCode, String colour,
			String pricePerUnit, String dpDealer, String dpFif, String installment) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/input_tenorM'), tenor)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/04 object info/01 btnAddRow'))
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
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/04 object info/02 txtPricePerUnit'), pricePerUnit)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/04 object info/03 txtGrossDpDealer'), dpDealer)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/04 object info/04 txtGrossDpFif'), dpFif)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/04 object info/05 txtInstallmentAmount'), installment)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/1_autoInvoice/11 bpkbSameAsKTP'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/4_objectFinance/1_tenor/0_objFinance/click_btnOK'))
	}

	@Keyword
	def general(String so, String visitDate, String vID) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/05 general/01 txtSourceOrder'), so)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/05 general/02 txtPromiseVisitDate'), visitDate)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Legal Entity/05 general/03 txtTimeVisit'), Keys.chord(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Legal Entity/05 general/03 txtTimeVisit'), Keys.chord(Keys.NUMPAD1, Keys.NUMPAD5, Keys.NUMPAD0, Keys.NUMPAD0))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/05 general/04 chkPreFlag'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/05 general/05 btnSendVia'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/5_generalInfo/7_select_sendVia', [('sendVia') : 'KASIR']))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/05 general/06 txtVerifierId'), vID)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Legal Entity/05 general/06 txtVerifierId'), Keys.chord(Keys.TAB))
	}

	@Keyword
	def salesInfoNMC(String salesType1, String salesIdInfo1, String salesType2, String salesIdInfo2, String salesType3, String salesIdInfo3) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/01 btnAddRow'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/02 btnSalesType1'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/25 varSalesType', [('salesType') : salesType1]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/05 txtSalesInfo1'), salesIdInfo1)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/05 txtSalesInfo1'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/01 btnAddRow'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/03 btnSalesType2'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/25 varSalesType', [('salesType') : salesType2]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/06 txtSalesInfo2'), salesIdInfo2)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/06 txtSalesInfo2'), Keys.chord(Keys.TAB))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/01 btnAddRow'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/04 btnSalesType3'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/25 varSalesType', [('salesType') : salesType3]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/07 txtSalesInfo3'), salesIdInfo3)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Legal Entity/06 sales info/07 txtSalesInfo3'), Keys.chord(Keys.TAB))
	}

	@Keyword
	def addDocument(String siup, String npwp, String fidusia, String transaksiUsaha, String npwpPengurus) {
		def projectDir = RunConfiguration.getProjectDir()
		Path projectPath = Paths.get(projectDir)
		Path imageFile1 = projectPath.resolve('Data Files').resolve(siup)
		Path imageFile2 = projectPath.resolve('Data Files').resolve(npwp)
		Path imageFile3 = projectPath.resolve('Data Files').resolve(fidusia)
		Path imageFile4 = projectPath.resolve('Data Files').resolve(transaksiUsaha)
		Path imageFile5 = projectPath.resolve('Data Files').resolve(npwpPengurus)
		String jpgFile1 = imageFile1
		String jpgFile2 = imageFile2
		String jpgFile3 = imageFile3
		String jpgFile4 = imageFile4
		String jpgFile5 = imageFile5

		WebUI.waitForPageLoad(10)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/01 btnDocChecklist'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/02 chkReceiveFlag'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/03 btnUpload'))
		WebUI.waitForPageLoad(10)
		utilities.uploadFile(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/04 btnBrowse'), jpgFile1)
		WebUI.waitForPageLoad(10)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/05 btnOk'))
		WebUI.waitForPageLoad(10)

		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/07 chkReceiveFlagNpwp'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/08 btnUpload2'))
		WebUI.waitForPageLoad(10)
		utilities.uploadFile(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/04 btnBrowse'), jpgFile2)
		WebUI.waitForPageLoad(10)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/05 btnOk'))
		WebUI.waitForPageLoad(10)

		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/09 chkFidusia'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/10 btnUpload3'))
		WebUI.waitForPageLoad(10)
		utilities.uploadFile(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/04 btnBrowse'), jpgFile3)
		WebUI.waitForPageLoad(10)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/05 btnOk'))
		WebUI.waitForPageLoad(10)

		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/11 chkBuktiTransaksiUsaha'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/12 btnUpload4'))
		WebUI.waitForPageLoad(10)
		utilities.uploadFile(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/04 btnBrowse'), jpgFile4)
		WebUI.waitForPageLoad(10)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/05 btnOk'))
		WebUI.waitForPageLoad(10)

		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/13 chkNpwpPengurus'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/14 btnUpload5'))
		WebUI.waitForPageLoad(10)
		utilities.uploadFile(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/04 btnBrowse'), jpgFile5)
		WebUI.waitForPageLoad(10)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/05 btnOk'))
		WebUI.waitForPageLoad(10)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/07 document checklist/06 btnOkSecond'))
		WebUI.waitForPageLoad(10)
	}

	@Keyword
	def submitData(String ojk) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Submit'))

		TestObject linkObject = findTestObject('Object Repository/FIFCORE/Update Scrum 2/21_occupatioOnId_status')
		List<WebElement> elements = WebUI.findWebElements(linkObject, 2)
		println(elements)
		def counter = 0
		def isYesAfterSubmit = WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'), 0, FailureHandling.OPTIONAL)
		while(counter < elements.size()) {
			if(isYesAfterSubmit ==  false) {
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/08 ojk'))
				WebUI.acceptAlert(FailureHandling.OPTIONAL)
				WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), ojk)
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))

				WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Submit'))
				break
			} else {
				println("Kondisi tidak terpenuhi, lanjutkan looping")
			}
			counter++
		}
		WebUI.waitForPageLoad(60)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
		WebUI.waitForPageLoad(60)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/CLOP/18 blacklist'), FailureHandling.OPTIONAL)) {
			WebUI.waitForPageLoad(60)
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Blacklist')
		}
		WebUI.waitForPageLoad(60)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/form_Intial_Order/9_Update/01 rejectTreatment'), FailureHandling.OPTIONAL)) {
			WebUI.waitForPageLoad(60)
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Reject Treatment')
		}
		WebUI.waitForPageLoad(60)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/CLOP/16 custMemilikiOrder'), FailureHandling.OPTIONAL)) {
			WebUI.waitForPageLoad(60)
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Button Yes')
		}
		WebUI.waitForPageLoad(60)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/form_Intial_Order/9_Update/01 rejectTreatment'), FailureHandling.OPTIONAL)) {
			WebUI.waitForPageLoad(60)
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Reject Treatment')
		}
		WebUI.waitForPageLoad(60)
		String teksOrder = WebUI.getText(findTestObject('Object Repository/FIFCORE/NewOrder/27 getTextOrder')).replaceAll("[^0-9.]", "")
		GlobalVariable.teksOrder = teksOrder
		KeywordUtil.logInfo('Nomor Order : ' + GlobalVariable.teksOrder)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		WebUI.delay(3)
	}

	@Keyword
	def cekUserStructureNMC(String branch, String orderNumber, String ddlNavigation1) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/01 txtBranch'), branch)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/02 checkWithHierarcy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/02_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/03_radioButton_varOrderNumber', [('orderNumber') : orderNumber]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/04_button_ddlNavigation'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/05_select_ddlNavigation', [('ddlNavigation') : ddlNavigation1]))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/01 tabelStructureCredit'), 0)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/01 tabelStructureCredit'))

		String textCreditStructure = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/19 getTextAppraisal'), FailureHandling.OPTIONAL)
		String textApproval = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/20 getTextCreditStructure'), FailureHandling.OPTIONAL)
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
	def structureKreditNMC(String branch, String orderNumber, String ddlNavigation1) {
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
	def submitStrukturUFIUpdate(String installment, String frequencyMonth, String frequencyNumber, String calculatedBy, String interestFlat,
			String interestEffective, String netAdmin, String promoFee, String advanceArrear, String paymentMethod, String receiveBank,
			String bankName, String accountName, String accountNumber) {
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
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/03 txtNetAdmin'), netAdmin)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/04 txtPromoFee'), promoFee)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/09_selectOption_advanceArrear'), advanceArrear, false)
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/02 selectPaymentMethod'), paymentMethod, false)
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
			String rt, String rw, String bpkbNumber, String bpkbDate, String stnkNumber, String stnkDate) {
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/16_button_tabObjectFinanced'))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/26_button_province'))
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), province)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/23_text_findResult_zipCode', [('keyword') : province]))
		//		//city
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/27_button_city'))
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), city)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/23_text_findResult_zipCode', [('keyword') : city]))
		//		//kecamatan
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/24_button_kecamatan'))
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), kecamatan)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/23_text_findResult_zipCode', [('keyword') : kecamatan]))
		//		//kelurahan
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/25_button_kelurahan'))
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), kelurahan)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/23_text_findResult_zipCode', [('keyword') : kelurahan]))
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/17_inputText_address'), address)
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/18_inputText_rt'), rt)
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/19_inputText_rw'), rw)
		//		//zipcode
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/20_button_zipCode'))
		//		//WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), zipcode)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/30_searchResult_zipAndSubZip'))
		//		//subZipcode
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/28_button_subZipcode'))
		//		//WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/21_inputText_zipCode'), subZipcode)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/22_button_find'))
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/31_searchResult_subZipCode'))
		WebUI.selectOptionByLabel(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/07 selectIdentityType'), 'KTP', false, FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/08 txtIdentityNumber'), '31789054534523')
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/09 txtOccupation'), 'WIRASWASTA')
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/08 bpkbNumber'), bpkbNumber)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/09 bpkbDate'), bpkbDate)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/05 txtStnkNumber'), stnkNumber)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/06 txtStnkValidUntil'), stnkDate)
	}

	@Keyword
	def submitOrderNMC(String commentInterest) {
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
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/10 btnOkSucesSubmit'))
		WebUI.waitForPageLoad(500)
		//		String text = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/12 txtInformation'))
		//		KeywordUtil.logInfo(text)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
	}

	@Keyword
	def approvalThird(String nomorOrder, String statusApproval, String reason, String comment) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/04 chkHierarchy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/05 txtOrderNumber'), nomorOrder)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/06 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/01 btnDetail', [('nomorOrder') : nomorOrder]))
		WebUI.delay(3)
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'), 2, FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/02 btnApprovalDecision'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/10_radioButton_approveDecs', [('statusApproval') : statusApproval]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/11_button_reason'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Approve Order/12_inputText_reasonDescription'), reason)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/15_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/13_result_reasonDesc'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/14_button_subReason'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/15_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/13_result_reasonDesc'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Approve Order/17_inputText_comment'), comment)
		if(statusApproval=='Approve') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/18_button_poPendingReason'))
		} else {
			KeywordUtil.logInfo("Status Approval = ${statusApproval}")
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/23_button_detailPoPending'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Approve Order/21_inputText_comment_pOpending'), comment)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/22_button_ok_poPending'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/24_button_okPoPending'))
		WebUI.waitForPageLoad(20)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/12 chkContractSigned'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/19_button_submit'))
		WebUI.waitForPageLoad(60)
		String teksPO = WebUI.getText(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/13 getTextNoPo'))

		def pattern = /(?<=PO Number: )\d+PO\d+/
		def matcher = (teksPO =~ pattern)

		if (matcher.find()) {
			def nomorPO = matcher.group(0)
			println nomorPO
			GlobalVariable.teksPO = nomorPO
			KeywordUtil.logInfo('Nomor PO : ' + GlobalVariable.teksPO)
		} else {
			println "Nomor PO tidak ditemukan dalam teks."
		}

		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		WebUI.delay(2)
		WebUI.closeBrowser()
	}

	@Keyword
	def inquiryOrderNMC(String orderNumber) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/02 checkWithHierarcy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/02_button_find'))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Update Scrum/26 btnInProgress'), 2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/26 btnInProgress'))
		String loginApproverFirst = WebUI.getText(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/07 getTextApproval1'), FailureHandling.OPTIONAL)
		String loginApproverSecond = WebUI.getText(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/08 getTextApproval2'), FailureHandling.OPTIONAL)
		String loginApproverThird = WebUI.getText(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/09 getTextApproval3'), FailureHandling.OPTIONAL)
		String loginApprovalForth = WebUI.getText(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/10 getTextApproval4'), FailureHandling.OPTIONAL)
		//Store to Global Scope
		GlobalVariable.LoginApproverFirst = loginApproverFirst
		GlobalVariable.LoginApproverSecond = loginApproverSecond
		GlobalVariable.LoginApproveThird = loginApproverThird
		GlobalVariable.LoginApproveForth = loginApprovalForth
		KeywordUtil.logInfo('Login Approval 1 '+GlobalVariable.LoginApproverFirst)
		KeywordUtil.logInfo('Login Approval 2 '+GlobalVariable.LoginApproverSecond)
		KeywordUtil.logInfo('Login Approval 3 '+GlobalVariable.LoginApproveThird)
		KeywordUtil.logInfo('Login Approval 4 '+GlobalVariable.LoginApproveForth)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/28 btnCancel'))
	}

	@Keyword
	def inquiryOrderInProgressNMC(String orderNumber) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/02 checkWithHierarcy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/02_button_find'))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Update Scrum/26 btnInProgress'), 2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/26 btnInProgress'))
		String loginApproverFirst = WebUI.getText(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/11 getTextCreditApproval'), FailureHandling.OPTIONAL)
		//Store to Global Scope
		GlobalVariable.LoginApproverFirst = loginApproverFirst
		KeywordUtil.logInfo('Login Approver In Progress '+GlobalVariable.LoginApproverFirst)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/28 btnCancel'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
	}

	@Keyword
	def purchaseOrderNMC(String noPO, String dateForm, String dateTo) {
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/01 txtNoPO'), noPO)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/02 chkHierarchy'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/10 fldPODateFrom'), dateForm)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/11 fldPODateTo'), dateTo)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/03 btnFind'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.delay(3)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/05 btnDetailPO', [('noPO') : noPO]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/06 btnCancel'), 0)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/06 btnCancel'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.delay(1)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/07 chkNoPO', [('noPO') : noPO]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/08 chkPrintComplete'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/09 btnSendPO'), 0)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/10 purchase order/09 btnSendPO'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
	}

	@Keyword
	def receiveInvoice(String noPO, String dealerID) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/11 invoice/01 btnNew'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/11 invoice/02 txtNoPO'), noPO)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/11 invoice/03 chkHierarchy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/11 invoice/05 txtDealerId'), dealerID)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/11 invoice/04 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/11 invoice/06 chkNoPO', [('noPO') : noPO]))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Update Scrum/22 btnSave'), 0)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/22 btnSave'))
		WebUI.waitForPageLoad(60)
		String teksReceipt = WebUI.getText(findTestObject('Object Repository/FIFCORE/Legal Entity/11 invoice/07 getTextNoReceipt')).replaceAll("[^0-9]", "")
		GlobalVariable.teksReceipt = teksReceipt
		KeywordUtil.logInfo('Nomor Receipt : ' + GlobalVariable.teksReceipt)
		WebUI.delay(3)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
	}

	@Keyword
	def receiveRecept(String dealerID, String noRecept) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/04 chkHierarchy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/05 txtDealer'), dealerID)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/01 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/02 chkRecept', [('noRecept') : noRecept]))
	}

	@Keyword
	def entryInvoice(String dealerID, String noPO, String bastNo, String bastDate, String invoiceDealerNo,
			String invoiceDealerDate, String noka, String nosin, String noPlat, String noFaktur, String dateFaktur) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/10 btnMenuReceive'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/26 chkHierachy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/07 txtDealer'), dealerID)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/09 txtNoPO'), noPO)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/08 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/02 chkRecept', [('noRecept') : noPO]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/11 btnDetailPO', [('noRecept') : noPO]))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/12 txtBastNumber'), bastNo)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/13 txtBastDate'), bastDate)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/14 txtInvoiceDealerNo'), invoiceDealerNo)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/13 txtBastDate'), invoiceDealerDate)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/16 btnDetail'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/17 txtChassisNo'), noka)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/18 txtEngineNo'), nosin)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/19 txtPlatNo'), noPlat)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/20 txtNoFaktur'), noFaktur)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/21 txtFakturDate'), dateFaktur)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/22 btnOk'))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/23 btnConfirm'), 0)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/23 btnConfirm'))
		WebUI.waitForPageLoad(60)
		String teksInvoice = WebUI.getText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/24 getTextInvoice'))

		def pattern = /(?<=PO Number: )\d+I\d+/
		def matcher = (teksInvoice =~ pattern)

		if (matcher.find()) {
			def nomorInvoice = matcher.group(0)
			println nomorInvoice
			GlobalVariable.teksInvoice = nomorInvoice
			KeywordUtil.logInfo('Nomor Invoice : ' + GlobalVariable.teksInvoice)
		} else {
			println "Nomor Invoice tidak ditemukan dalam teks."
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/25 btnOk'))
	}

	@Keyword
	def entryInvoiceNMC(String dealerID, String noPO, String bastNo, String bastDate, String invoiceDealerNo,
			String invoiceDealerDate, String noka, String nosin, String noPlat, String noFaktur, String dateFaktur) {
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/10 btnMenuReceive'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/27_chkWithHierarchy'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/28_fldDealer'), dealerID)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/29_fldPONumber'), noPO)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/30_btnFind'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/02 chkRecept', [('noRecept') : noPO]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/11 btnDetailPO', [('noRecept') : noPO]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/12 txtBastNumber'), bastNo)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/32_fldBASTDate'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/31_btnBASTDate',[('bastDate') : bastDate]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/14 txtInvoiceDealerNo'), invoiceDealerNo)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/33_btnInvoiceDate'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/34_fldInvoiceDate',[('invoiceDate') : invoiceDealerDate]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/16 btnDetail'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/17 txtChassisNo'), noka)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/18 txtEngineNo'), nosin)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/19 txtPlatNo'), noPlat)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/20 txtNoFaktur'), noFaktur)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/21 txtFakturDate'), dateFaktur)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/22 btnOk'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/23 btnConfirm'), 0)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/23 btnConfirm'))
		WebUI.waitForPageLoad(60)
		String teksInvoice = WebUI.getText(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/24 getTextInvoice'))

		def pattern = /(?<=PO Number: )\d+I\d+/
		def matcher = (teksInvoice =~ pattern)

		if (matcher.find()) {
			def nomorInvoice = matcher.group(0)
			println nomorInvoice
			GlobalVariable.teksInvoice = nomorInvoice
			KeywordUtil.logInfo('Nomor Invoice : ' + GlobalVariable.teksInvoice)
		} else {
			println "Nomor Invoice tidak ditemukan dalam teks."
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/12 recept/25 btnOk'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
	}
	@Keyword
	def generateAR(String companyID, String businessUnit, String invoiceFrom, String invoiceTo, String nomorOrder) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/01 txtCompany'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), companyID)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : companyID]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/02 txtBU'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), businessUnit)
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : businessUnit]))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/03 chkHierarchy'))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/04 txtInvoiceFrom'), invoiceFrom)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/04 txtInvoiceFrom'), Keys.chord(Keys.TAB))
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.delay(1)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/05 txtInvoiceTo'), invoiceTo)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/05 txtInvoiceTo'), Keys.chord(Keys.TAB))

		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.delay(2)
		WebUI.focus(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/06 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/06 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/08 btnDetailGenAR', [('nomorOrder') : nomorOrder]))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/09 btnGenAR'), 0)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/13 generate AR/09 btnGenAR'))
	}

	@Keyword
	def submitStructureCreditNMC(String commentInterest) {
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
		WebUI.delay(1)
		WebUI.waitForPageLoad(10)
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/10 btnOkGaJelas'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/08 credit structure/10 btnOkGaJelas'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Button OK')
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/10 btnOkSucesSubmit'))
		WebUI.waitForPageLoad(500)
		//		String text = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/12 txtInformation'))
		//		KeywordUtil.logInfo(text)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/11 btnOk'))
	}
}
