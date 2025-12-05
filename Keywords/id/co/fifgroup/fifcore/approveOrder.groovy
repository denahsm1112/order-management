package id.co.fifgroup.fifcore

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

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
import org.openqa.selenium.Keys as Keys
import internal.GlobalVariable
import com.kms.katalon.core.configuration.RunConfiguration

public class approveOrder {

	@Keyword
	def inquiryOrder(String orderNumber) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/02 checkWithHierarcy'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/02_button_find'))
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Update Scrum/26 btnInProgress'), 2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/26 btnInProgress'))
		String loginApproverFirst = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/27 txtLogin'), FailureHandling.OPTIONAL)
		String loginApproverSecond = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum/30 txtLogin2'), FailureHandling.OPTIONAL)
		String loginApproverThird = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/20_text_approvalThird'), FailureHandling.OPTIONAL)
		String loginCreditApprovalForth = WebUI.getText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/22_second_creditApporval'), FailureHandling.OPTIONAL)
		//Store to Global Scope
		GlobalVariable.LoginApproverFirst = loginApproverFirst
		GlobalVariable.LoginApproverSecond = loginApproverSecond
		GlobalVariable.LoginApproveThird = loginApproverThird
		GlobalVariable.LoginCreditApprovalForth = loginCreditApprovalForth
		KeywordUtil.logInfo('Login Exception Approval '+GlobalVariable.LoginApproverFirst)
		KeywordUtil.logInfo('Login Exception Approval '+GlobalVariable.LoginApproverSecond)
		KeywordUtil.logInfo('Login Credit Approval '+GlobalVariable.LoginApproveThird)
		KeywordUtil.logInfo('Login Credit Approval '+GlobalVariable.LoginCreditApprovalForth)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/28 btnCancel'))
	}

	@Keyword
	def approvalFirst(String nomorOrder,String remark) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/29 btnException'))
		boolean noOrderPresent = WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/Update Scrum/31 btnNomorOrder',[('nomorOrder') : nomorOrder]), 0, FailureHandling.OPTIONAL)
		if(noOrderPresent) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/31 btnNomorOrder', [('nomorOrder') : nomorOrder]))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum/32 inputTextRemark'), remark)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/33 buttonApprove'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum/34 buttonOK'))
			WebUI.delay(2)
			WebUI.closeBrowser()
		}else {
			println('Continue')
			WebUI.closeBrowser()
		}
		//end
	}

	@Keyword
	def approveOrderMPF(String orderNumber) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Approve Order/01_inputText_orderNumber'), orderNumber)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/02_button_find'))
		WebUI.check(findTestObject('Object Repository/FIFCORE/Approve Order/03_radioButton'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/04_button_detail'))
		WebUI.delay(3)
	}

	@Keyword
	def approveOrderUFI(String orderNumber) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Approve Order/01_inputText_orderNumber'), orderNumber)
		WebUI.check(findTestObject('Object Repository/FIFCORE/Approve Order/26_cheklist_With_Hierarchy'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/02_button_find'))
		WebUI.check(findTestObject('Object Repository/FIFCORE/Approve Order/03_radioButton'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/04_button_detail'))
		WebUI.delay(3)
	}

	@Keyword
	def popUpOk() {
		WebUI.delay(3)
		WebUI.scrollToElement(findTestObject('Object Repository/FIFCORE/Approve Order/20_button_ok'), 2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/20_button_ok'))
	}

	@Keyword
	def saveOkOrder() {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/06_button_save'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/07_button_yes'))
		WebUI.sendKeys(null, Keys.chord(Keys.ENTER))
		//WebUI.sendKeys(null, Keys.chord(Keys.TAB))
	}

	@Keyword
	def cancelPopUp() {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/08_button_cancel'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/07_button_yes'))
		WebUI.check(findTestObject('Object Repository/FIFCORE/Approve Order/03_radioButton'))
	}

	@Keyword
	def approvalDecison(String statusApproval, String reason, String isContractSigned, String comment) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/09_button_approvalDecision'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/10_radioButton_approveDecs', [('statusApproval') : statusApproval]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/11_button_reason'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Approve Order/12_inputText_reasonDescription'), reason)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/15_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/13_result_reasonDesc'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/14_button_subReason'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/15_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/13_result_reasonDesc'))
		if(isContractSigned == 'Ceklis') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/16_button_isContractSigned'))
		} else {
			KeywordUtil.logInfo('Is Conctract Signed Not Ceklis')
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Approve Order/17_inputText_comment'), comment)
		if(statusApproval=='Approve') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/18_button_poPendingReason'))
		} else {
			KeywordUtil.logInfo("Status Approval = ${statusApproval}")
		}

		//WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/19_button_submit'))
	}

	@Keyword
	def getNoPO() {

		String po = WebUI.getText(findTestObject('Object Repository/FIFCORE/NewOrder/30_getNoPO')).replaceAll('[^0-9.]', '')
		GlobalVariable.noPO = po
		KeywordUtil.logInfo(po)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/17_button_okIndex1'), FailureHandling.OPTIONAL)
	}
	@Keyword
	def submitPoPending(String commentPoPending) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/23_button_detailPoPending'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Approve Order/21_inputText_comment_pOpending'), commentPoPending)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/22_button_ok_poPending'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/24_button_okPoPending'))
	}
	
	@Keyword
	def approvalThird(String nomorOrder, String statusApproval, String reason, String comment) {
		if(RunConfiguration.getExecutionProfile()=='TEST') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Legal Entity/09 approval/04 chkHierarchy'))
		}
	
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
}
