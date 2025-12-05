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
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

TestData excelData = findTestData('Data Files/Submit CLOP/CLOP Initial Order - UFI')
for (int i = 1; i <= excelData.getRowNumbers(); i++) {

	String username = excelData.getValue('Username' , 1)
	String password = excelData.getValue('Password' , 1)
	String parentMenu = 'CAP'
	String subMenu = 'Receive Order'
	String thirdMenu = 'Order Tracking'
	
	String noContract = excelData.getValue('No Contract' , 1)
	String noAppraisal = excelData.getValue('No Appraisal' , 1)
	String flagClop = excelData.getValue('Flag Contract' , 1)
	String companyID = excelData.getValue('Company' , 1)
	String businessUnit = excelData.getValue('Business Unit' , 1)
	String branch = excelData.getValue('Branch' , 1)
	String platform = excelData.getValue('Platform' , 1)
	String ojk = excelData.getValue('OJK Code' , 1)
	String credit = excelData.getValue('Credit Objective' , 1)
	String subcredit = excelData.getValue('Sub Credit' , 1)
	String sektor = excelData.getValue('Sektor' , 1)
	
	String so = excelData.getValue('Source Order' , 1)
	String visitDate = excelData.getValue('Visit Date' , 1)
	String vID = excelData.getValue('Verifier ID' , 1)
	String salesType1 = excelData.getValue('Sales Type 1', 1)
	String salesType2 = excelData.getValue('Sales Type 2', 1)
	String salesType3 = excelData.getValue('Sales Type 3', 1)
	String salesIdInfo1 = excelData.getValue('Sales ID Info 1', 1)
	String salesIdInfo2 = excelData.getValue('Sales ID Info 2', 1)
	String salesIdInfo3 = excelData.getValue('Sales ID Info 3', 1)
	String occupationOnId = excelData.getValue('Occupation On ID', 1)
	String occupation = excelData.getValue('Occupation', 1)
	String subOccupation = excelData.getValue('Sub Occupation', 1)
	String wp = excelData.getValue('Working Period', 1)
	String ktp = excelData.getValue('File KTP', 1)
	String stnkValidUntil = excelData.getValue('STNK Valid Until', 1)
	String amountTransfer = excelData.getValue('Amount  Transfer', 1)
	String amountCredit = excelData.getValue('Amount Credit Objective', 1)
	String promo = excelData.getValue('Promo', 1)
	String installment = excelData.getValue('Installment Amount Per Unit', 1)
	String colour = excelData.getValue('Colour', 1)
		
	String contact = '1' //MOBILE PHONE 1
	String contact2 = '2' //MOBILE PHONE 2
	String businessType = 'New Order'
	String calculationMethod = excelData.getValue('Calculation Method', 1)
	String officeLine1 = '0216515551'
	String officeLine2 = '0216515590'
	String officeLine3 = '0216515385'
	
	//Login Into Web
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, username, password)
	//Open Initial Order Form
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenu'(parentMenu, subMenu, thirdMenu)
	//Menu Clop
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.goToMenuClop'()
	//Order Form
	CustomKeywords.'id.co.fifgroup.fifcore.createOrder.formOrder'(companyID, businessUnit, branch, platform, ojk, credit, subcredit, sektor)
	//CLOP Form
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.formClop'(noContract, noAppraisal, flagClop, ojk)
	//General Form
	CustomKeywords.'id.co.fifgroup.fifcore.createOrder.general'(so, visitDate, vID)
	//Sales Info
	CustomKeywords.'id.co.fifgroup.fifcore.createOrder.salesInfoUFI'(salesType1, salesIdInfo1, salesType2, salesIdInfo2, salesType3, salesIdInfo3)
	//Upload Dokumen
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.addDocument'(ktp)
	//AP Cabang
	CustomKeywords.'id.co.fifgroup.fifcore.createOrder.inputApCabang'()
	//promo
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.promo'(calculationMethod, promo)
	//Update Customer Info
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.updateCustomerInfo'(occupationOnId, occupation, subOccupation, wp)
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.detailCustomer'(stnkValidUntil, colour, amountTransfer, amountCredit, installment, officeLine1, 
		officeLine2, officeLine3, occupationOnId)
	//Submit Data
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.submitData'(occupationOnId)

WebUI.closeBrowser()

}

TestData excelData2 = findTestData('Data Files/Submit CLOP/CLOP Struktur Kredit - UFI')
for (int i = 1; i <= excelData2.getRowNumbers(); i++) {
	//login data
	String username = excelData2.getValue('Username' , 1)
	String password = excelData2.getValue('Password' , 1)
	String parentMenu = excelData2.getValue('Parent Menu' , 1)
	String subMenu = 'Receive Order'
	String thirdMenu = 'Order Tracking'
	
	//order number edit
	String branch = excelData2.getValue('Branch' , 1)
	String ddlNavigation1 = excelData2.getValue('DDL Navigation 1' , 1)
	String ddlNavigation2 = excelData2.getValue('DDL Navigation 2' , 1)
	
	//submit struktur edit
	String installment = excelData2.getValue('Installment' , 1)
	String frequecnyMonth = excelData2.getValue('Frequency Month' , 1)
	String frequencyNumber = excelData2.getValue('Frequency Number' , 1)
	String calculatedBy = excelData2.getValue('Calculated By' , 1)
	String interestRateEffective = excelData2.getValue('Interest Rate - Effective' , 1)
	String interestRateFlat = excelData2.getValue('Interest Rate - Flat' , 1)
	String grossAdmin = excelData2.getValue('Gross Admin' , 1)
	String advanceArrear = excelData2.getValue('Advance Arrear' , 1)
	String paymentMethod = excelData2.getValue('Payment Method' , 1)
	String commentInterest = excelData2.getValue('Comment Interest' , 1)
	
	//Address
	String provinsi = excelData2.getValue('Provinsi' , 1)
	String kota = excelData2.getValue('Kota' , 1)
	String kecamatan = excelData2.getValue('Kecamatan' , 1)
	String kelurahan = excelData2.getValue('Kelurahan' , 1)
	String alamat = excelData2.getValue('Alamat' , 1)
	String rt = excelData2.getValue('RT' , 1)
	String rw = excelData2.getValue('RW' , 1)
	String bpkbNumber = excelData2.getValue('BPKB Number' , 1)
	String bpkbDate = excelData2.getValue('BPKB Date' , 1)
	String receiveBank = excelData2.getValue('Receive Bank', 1)
	
	String bankName = excelData2.getValue('Bank Name', 1)
	String accountName = excelData2.getValue('Account Name', 1)
	String accountNumber = excelData2.getValue('Account Number', 1)
	String frequencyMonth = excelData2.getValue('Frequency Month', 1)
	
	String menuAppraisal = 'Credit Section Head Menu'
	String menuCredit = 'Credit Application Processor Regular Menu'
	
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, username, password)
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenu'(parentMenu, subMenu, thirdMenu)
	CustomKeywords.'id.co.fifgroup.fifcore.submitStrukturKredit.cekUserAppraisalUFI'(branch, GlobalVariable.teksOrder, ddlNavigation1)
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.logout'()
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.login'(GlobalVariable.appraisalUFI, password)
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenuPath'(subMenu, thirdMenu)
	CustomKeywords.'id.co.fifgroup.fifcore.submitStrukturKredit.appraisalKreditUFI'(branch, GlobalVariable.teksOrder, ddlNavigation1)
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.logout'()
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.login'(GlobalVariable.creditStructureUFI, password)
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenuPath'(subMenu, thirdMenu)
	
	CustomKeywords.'id.co.fifgroup.fifcore.submitStrukturKredit.orderKreditUFIStruktur'(branch, GlobalVariable.teksOrder, ddlNavigation2)
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.submitStrukturUFIUpdate'(installment, frequecnyMonth, frequencyNumber, 
        calculatedBy, interestRateEffective, interestRateFlat, grossAdmin, advanceArrear, paymentMethod, receiveBank, 
        bankName, accountName, accountNumber)
	
	//MS looping
	TestData excelDataMSLooping = findTestData('Data Files/Submit CLOP/CLOP MS')
	for (int x = 1; x <= excelDataMSLooping.getRowNumbers(); x++) {
		String schemeCode = excelDataMSLooping.getValue('Scheme Code' , x)
		if(schemeCode=='') {
			KeywordUtil.logInfo('Scheme Code Tidak Diisi')
		} else {
			WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/12 btnAddMS'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/CLOP/13 txtSchemeCode',['addRow' : x]), schemeCode)
		}
	}
	
	//MP looping
	TestData excelDataMPLooping = findTestData('Data Files/Submit CLOP/CLOP MP')
	for (int y = 1; y <= excelDataMPLooping.getRowNumbers(); y++) {
		String marketingProgram = excelDataMPLooping.getValue('Marketing Program' , y)
		if(marketingProgram=='') {
			KeywordUtil.logInfo('Marketing Program Tidak Diisi')
		} else {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Penambahan/01 btnAddRowMP'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Penambahan/02 AddMP',['addRow' : y]))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), marketingProgram)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/05_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Penambahan/03 dataFirst'))
		}
	}
	
	WebUI.click(findTestObject('Object Repository/FIFCORE/Submit Struktur Kredit/Detail Order/16_button_tabObjectFinanced'))
	
	//Object Detail looping
	TestData excelDataOSLooping = findTestData('Data Files/Submit CLOP/CLOP OS')
	for (int z = 1; z <= excelDataOSLooping.getRowNumbers(); z++) {
		String objectScheme = excelDataOSLooping.getValue('Object Scheme' , z)
		if(objectScheme=='') {
			KeywordUtil.logInfo('Object Detail Tidak Diisi')
		} else {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Penambahan/04 btnAddRowOS'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Penambahan/05 txtOS',['addRow' : z]), objectScheme)
		}
	}
	
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.objectFinanceBpkbAddress'(provinsi, kota, kecamatan,
		kelurahan, alamat, rt, rw, bpkbNumber, bpkbDate)
	
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.submitOrderUFI'(commentInterest)
	
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.logout'()
	
	//Approve flag if N
	WebUI.callTestCase(findTestCase('Test Cases/Database Query'),
		[
			('orderId') : GlobalVariable.teksOrder
		],FailureHandling.OPTIONAL)
	
}

TestData excelData3 = findTestData('Data Files/Submit CLOP/CLOP Approve Order - UFI')

for(int k = 1; k <= excelData3.getRowNumbers(); k++) {
	
	String username = excelData3.getValue('Username' , 1)
	String password = excelData3.getValue('Password' , 1)
	String parentMenu = excelData3.getValue('ParentMenu' , 1)
	String remark = excelData3.getValue('Remark' , 1)
	//Approval
	String statusApproval = excelData3.getValue('Status Approval' , 1)
	String reason  = excelData3.getValue('Reason' , 1)
	String isContractSigned = excelData3.getValue('Is Contract Signed' , 1)
	String comment = excelData3.getValue('Comment' , 1)
	String commentPo = excelData3.getValue('Comment PO Pending' , 1)
	String subMenuFirst = 'Receive Order'
	String thirdMenuFirst = 'Order Tracking'
	String subMenu = 'Credit Approval'
	String thirdMenu = 'Branch Approval'
	
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.login'(username, password)
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenu'(parentMenu, subMenuFirst, thirdMenuFirst)
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.inquiryOrder'(GlobalVariable.teksOrder)
	WebUI.closeBrowser()
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, GlobalVariable.LoginApproverFirst, password)
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.approvalFirst'(GlobalVariable.teksOrder, remark)
	//Credit Approval
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, GlobalVariable.LoginApproveThird, password)
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.approvalFirst'(GlobalVariable.teksOrder, remark)
	//Credit Approval 2
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, GlobalVariable.LoginCreditApprovalForth, password)
	CustomKeywords.'id.co.fifgroup.fifcore.submitClop.approvalFirst'(GlobalVariable.teksOrder, remark)
	//Login Into Web
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, username, password)
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenu'(parentMenu, subMenu, thirdMenu)
	//new is upper
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.approveOrderUFI'(GlobalVariable.teksOrder)
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.popUpOk'()
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.approvalDecison'(statusApproval, reason, isContractSigned, comment)
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.submitPoPending'(commentPo)
	WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/19_button_submit'))
	WebUI.delay(3)
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.logoutFromWeb'()
	WebUI.closeBrowser()
}

TestData excelData4 = findTestData('Data Files/Submit CLOP/CLOP Generate AR')

for (int l = 1; l <= excelData4.getRowNumbers(); l++) {
    String username = excelData4.getValue('Username', 1)
    String password = excelData4.getValue('Password', 1)
    String companyID = excelData4.getValue('Company', 1)
    String businessUnit = excelData4.getValue('Business Unit', 1)
    String branch = excelData4.getValue('Branch', 1)
    String invoiceDateFrom = excelData4.getValue('Invoice Date From', 1)
    String invoiceDateTo = excelData4.getValue('Invoice Date To', 1)
    String parentMenu = 'CAP'
    String subMenu = 'Contract Activation'
    String thirdMenu = 'Generate AR'

    //Login Into Web
    CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, username, password)
    CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenu'(parentMenu, subMenu, thirdMenu)
    CustomKeywords.'id.co.fifgroup.fifcore.generateAR.formGenerateAR'(companyID, businessUnit, branch, invoiceDateFrom, 
        invoiceDateTo, GlobalVariable.teksOrder)
}