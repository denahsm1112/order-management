import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import id.co.fifgroup.fifcore.utilities as utilities
import java.awt.Robot as Robot
import java.awt.event.KeyEvent as KeyEvent
import java.util.concurrent.ConcurrentHashMap.KeySetView as KeySetView
import com.kms.katalon.core.annotation.Keyword as Keyword
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import internal.GlobalVariable as GlobalVariable
import java.nio.file.Path as Path
import java.nio.file.Paths as Paths
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import org.openqa.selenium.Keys as Keys
import org.apache.commons.lang.RandomStringUtils as RandomStringUtils
import java.util.Random
import com.github.javafaker.Faker



TestData excelData = findTestData('Data Files/Submit UFI/Submit New Initial Order - UFI')

for (int i = 1; i <= excelData.getRowNumbers(); i++) {
	
	'Start Process'
	WS.comment('Start Process ke- ' +i)
	
	Faker faker = new Faker()
	
	String randomFullName = "${faker.name().firstName()} ${faker.name().lastName()}"
	println("Fake Name: " + randomFullName)
	
	GlobalVariable.RandomFullName = randomFullName
	
    String username = excelData.getValue('Username', i)
    String password = excelData.getValue('Password', i)
    String companyID = excelData.getValue('Company', i)
    String businessUnit = excelData.getValue('Business Unit', i)
    String branch = excelData.getValue('Branch', i)
    String platform = excelData.getValue('Platform', i)
    String ojk = excelData.getValue('OJK Code', i)
    String credit = excelData.getValue('Credit Objective', i)
    String subcredit = excelData.getValue('Sub Credit', i)
    String sektor = excelData.getValue('Sektor', i)

    //String nik = excelData.getValue('NIK' , 1)
    String custName = excelData.getValue('Cust Name', i)
    String fullName = excelData.getValue('Full Name', i)
    String title = excelData.getValue('Title', i)
    String placeBirth = excelData.getValue('Tempat Lahir', i)
    String tglLahir = excelData.getValue('Tgl Lahir', i)
    String namaIbu = excelData.getValue('Nama Ibu', i)
    String gender = excelData.getValue('Gender', i)
    String marital = excelData.getValue('Marital', i)
	String occupationonId = excelData.getValue('Occupation on ID', i)
    String occupation = excelData.getValue('Occupation', i)
	String subOccupation = excelData.getValue('Sub Occupation', i)
    String wp = excelData.getValue('Work Period Year', i)
    String education = excelData.getValue('Education', i)
    String address = excelData.getValue('Address', i)
    String rt = excelData.getValue('RT', i)
    String rw = excelData.getValue('RW', i)
    String kodePos = excelData.getValue('Kode Pos', i)
    String kodePos2 = excelData.getValue('Kode Pos 2', i)
    String contactInfo = excelData.getValue('Contact Info', i)
    String contactInfo2 = excelData.getValue('Contact Info 2', i)
    String tenor = excelData.getValue('Tenor', i)
    String objGroup = excelData.getValue('Object Group', i)
    String dealerID = excelData.getValue('Sales ID', i)
    String objCode = excelData.getValue('Object Code', i)
    String colour = excelData.getValue('Colour', i)
    String noChassis = excelData.getValue('No Chassis', i)
    String noEngine = excelData.getValue('No Engine', i)
    String km = excelData.getValue('KM', i)
    String year = excelData.getValue('Year', i)
    String stnkUntil = excelData.getValue('STNK Until', i)
    String tobeTransfer = excelData.getValue('To Be Transfer', i)
    String amountCredit = excelData.getValue('Amount Credit', i)
    String installment = excelData.getValue('Installment', i)
    String so = excelData.getValue('Source Order', i)
    String visitDate = excelData.getValue('Visit Date', i)
    String vID = excelData.getValue('Verifier ID', i)
    String salesType1 = excelData.getValue('Sales Type 1', i)
    String salesType2 = excelData.getValue('Sales Type 2', i)
    String salesType3 = excelData.getValue('Sales Type 3', i)
    String salesIdInfo1 = excelData.getValue('Sales ID Info 1', i)
    String salesIdInfo2 = excelData.getValue('Sales ID Info 2', i)
    String salesIdInfo3 = excelData.getValue('Sales ID Info 3', i)
    String ktp = excelData.getValue('File KTP', i)
    String kk = excelData.getValue('Slip Gaji Pasangan', i)
    String ktpPasangan = excelData.getValue('No Mesin', i)
	String promo = excelData.getValue('Promo', i)
    String contact = '1' //MOBILE PHONE 1
    String contact2 = '2' //MOBILE PHONE 2
    String wpm = excelData.getValue('Work Period Month', i)
    String businessType = 'New Order'
    String calculationMethod = excelData.getValue('Calculation Method', i)
	String namIbuRandom = 'Ibu ' + randomFullName
    //
    def nik = '32030125' + RandomStringUtils.randomNumeric(8)
    println('NIK: ' + nik)

    //Login Into Web
    CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, username, password)
    //Open Initial Order Form
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.newOrder'(businessType)
    //Order Form
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.formOrder'(companyID, businessUnit, branch, platform, ojk, credit, 
        subcredit, sektor)
    //Initial Info
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.initialInfo'(nik, randomFullName, title, placeBirth, tglLahir, namIbuRandom, 
        gender, randomFullName, marital, occupationonId, occupation, wp, education, wpm, ojk, subOccupation)
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.formVerificationAddress'(address, rt, rw, kodePos, kodePos2, occupation)
    //Contact Info
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.contactInfo'(contact, contactInfo, contact2, contactInfo2)
    //Object Info
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.objectInfoAutoInvoice'(tenor, objGroup, dealerID, objCode, colour, 
        noChassis, noEngine, km, year, stnkUntil, tobeTransfer, amountCredit, installment)
    //General Form
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.general'(so, visitDate, vID)
    //Sales Info
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.salesInfoUFI'(salesType1, salesIdInfo1, salesType2, salesIdInfo2, 
        salesType3, salesIdInfo3)
    //Upload Dokumen
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.addDocument'(ktp, kk, ktpPasangan)
    //promo
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.promo'(calculationMethod, promo)
    //AP Cabang
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.inputApCabang'()
    //Submit Data
    CustomKeywords.'id.co.fifgroup.fifcore.createOrder.submitData'()
//}

WebUI.closeBrowser()

TestData excelData2 = findTestData('Data Files/Submit UFI/Submit Struktur Kredit - UFI')


//for (int j = 1; j <= excelData2.getRowNumbers(); j++) {
    //login data
    String username2 = excelData2.getValue('Username', i)
    String password2 = excelData2.getValue('Password', i)
    String parentMenu1 = excelData2.getValue('Parent Menu', i)
    String subMenu1 = 'Receive Order'
    String thirdMenu1 = 'Order Tracking'
    //order number edit
    String branch2 = excelData2.getValue('Branch', 1)
    String ddlNavigation1 = excelData2.getValue('DDL Navigation 1', i)
    String ddlNavigation2 = excelData2.getValue('DDL Navigation 2', i)
    //submit struktur edit
    String installment2 = excelData2.getValue('Installment', i)
    String frequecnyMonth = excelData2.getValue('Frequency Month', i)
    String frequencyNumber = excelData2.getValue('Frequency Number', i)
    String calculatedBy = excelData2.getValue('Calculated By', i)
    String interestRateEffective = excelData2.getValue('Interest Rate - Effective', i)
    String interestRateFlat = excelData2.getValue('Interest Rate - Flat', i)
    String grossAdmin = excelData2.getValue('Gross Admin', i)
    String advanceArrear = excelData2.getValue('Advance Arrear', i)
    String paymentMethod = excelData2.getValue('Payment Method', i)
    String commentInterest = excelData2.getValue('Comment Interest', i)

    //Address
    String provinsi = excelData2.getValue('Provinsi', i)
    String kota = excelData2.getValue('Kota', i)
    String kecamatan = excelData2.getValue('Kecamatan', i)
    String kelurahan = excelData2.getValue('Kelurahan', i)
    String alamat = excelData2.getValue('Alamat', i)
    String rt2 = excelData2.getValue('RT', i)
    String rw2 = excelData2.getValue('RW', i)
    String bpkbNumber = excelData2.getValue('BPKB Number', i)
    String bpkbDate = excelData2.getValue('BPKB Date', i)
    String menuAppraisal = 'Credit Section Head Menu'
    String menuCredit = 'Credit Application Processor Regular Menu'
	def bpkbNo = 'R99' + RandomStringUtils.randomNumeric(8)

    //Uppdate
    String receiveBank = excelData2.getValue('Receive Bank', i)
    String bankName = excelData2.getValue('Bank Name', i)
    String accountName = excelData2.getValue('Account Name', i)
    String accountNumber = excelData2.getValue('Account Number', i)
	
    CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url,username2, password2)
    CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenu'(parentMenu1, subMenu1, thirdMenu1)
    CustomKeywords.'id.co.fifgroup.fifcore.submitStrukturKredit.cekUserAppraisalUFI'(branch2, GlobalVariable.teksOrder, ddlNavigation1)
    CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.logout'()
    CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.login'(GlobalVariable.appraisalUFI, password)
    CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenuPath'(subMenu1, thirdMenu1)
    CustomKeywords.'id.co.fifgroup.fifcore.submitStrukturKredit.appraisalKreditUFI'(branch2, GlobalVariable.teksOrder, ddlNavigation1)
    CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.logout'()
    CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.login'(GlobalVariable.creditStructureUFI, password)
    CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenuPath'(subMenu1, thirdMenu1)
    CustomKeywords.'id.co.fifgroup.fifcore.submitStrukturKredit.orderKreditUFIStruktur'(branch2, GlobalVariable.teksOrder, 
        ddlNavigation2)
    CustomKeywords.'id.co.fifgroup.fifcore.submitStrukturKredit.submitStrukturUFIUpdate'(installment2, frequecnyMonth, frequencyNumber, 
        calculatedBy, interestRateEffective, interestRateFlat, grossAdmin, advanceArrear, paymentMethod, receiveBank, 
        bankName, accountName, accountNumber)
	
	//MS looping
	TestData excelDataMSLooping = findTestData('Data Files/Submit UFI/MS - UFI')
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
	TestData excelDataMPLooping = findTestData('Data Files/Submit UFI/MP - UFI')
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
	TestData excelDataOSLooping = findTestData('Data Files/Submit UFI/OS - UFI')
	for (int z = 1; z <= excelDataOSLooping.getRowNumbers(); z++) {
		String objectScheme = excelDataOSLooping.getValue('Object Scheme' , z)
		if(objectScheme=='') {
			KeywordUtil.logInfo('Object Detail Tidak Diisi')
		} else {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Penambahan/04 btnAddRowOS'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Penambahan/05 txtOS',['addRow' : z]), objectScheme)
		}
	}

    CustomKeywords.'id.co.fifgroup.fifcore.submitStrukturKredit.objectFinanceBpkbAddress'(provinsi, kota, kecamatan, kelurahan, 
        alamat, rt2, rw2, bpkbNo, bpkbDate)
    CustomKeywords.'id.co.fifgroup.fifcore.submitStrukturKredit.submitOrderUFI'(commentInterest)
    CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.logout'()

    //Approve flag if N
    WebUI.callTestCase(findTestCase('Test Cases/Database Query'), [('orderId') : GlobalVariable.teksOrder], FailureHandling.STOP_ON_FAILURE)
//}

TestData excelData3 = findTestData('Data Files/Submit UFI/Approve Order BU - UFI')

//for(int k = 1; k <= excelData3.getRowNumbers(); k++) {
	
	String username3 = excelData3.getValue('Username' , i)
	String password3 = excelData3.getValue('Password' , i)
	String parentMenu2 = excelData3.getValue('ParentMenu' , i)
	String remark = excelData3.getValue('Remark' , i)
	//Approval
	String statusApproval = excelData3.getValue('Status Approval' , i)
	String reason  = excelData3.getValue('Reason' , i)
	String isContractSigned = excelData3.getValue('Is Contract Signed' , i)
	String comment = excelData3.getValue('Comment' , i)
	String commentPo = excelData3.getValue('Comment PO Pending' , i)
	String subMenuFirst = 'Receive Order'
	String thirdMenuFirst = 'Order Tracking'
	String subMenu2 = 'Credit Approval'
	String thirdMenu2 = 'Branch Approval'
	
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, username3, password3)
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenu'(parentMenu2, subMenuFirst, thirdMenuFirst)
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.inquiryOrder'(GlobalVariable.teksOrder)
	WebUI.closeBrowser()
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, GlobalVariable.LoginApproverFirst, password)
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.approvalFirst'(GlobalVariable.teksOrder, remark)
	
	
	//Login Into Web
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, GlobalVariable.LoginApproverFirst, password)
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenu'(parentMenu2, subMenu2, thirdMenu2)
	//new is upper
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.approveOrderUFI'(GlobalVariable.teksOrder)
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.popUpOk'()
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.approvalDecison'(statusApproval, reason, isContractSigned, comment)
	CustomKeywords.'id.co.fifgroup.fifcore.approveOrder.submitPoPending'(commentPo)
	WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/19_button_submit'))
	WebUI.delay(3)
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.logoutFromWeb'()
	WebUI.closeBrowser()
//}

	//Set test Data
	String dataCustomerMaintenance = 'Data Files/Submit UFI/Customer Maintenance - UFI'
	GlobalVariable.testDataCustomerMaintenance = dataCustomerMaintenance
	WebUI.callTestCase(findTestCase('Test Cases/Submit Order UFI/Customer Maintenance'), null)
	
	'End Process'
	WS.comment('End Process ke- '+i)
	
}
	TestData excelData4 = findTestData('Data Files/Submit UFI/Generate AR - UFI')
	
for(int l = 1; l <= excelData4.getRowNumbers(); l++) {
		
	String username4 = excelData4.getValue('Username' , l)
	String password4 = excelData4.getValue('Password' , l)
	String companyID = excelData4.getValue('Company' , l)
	String businessUnit = excelData4.getValue('Business Unit' , l)
	String branch3 = excelData4.getValue('Branch' , l)
	String invoiceDateFrom = excelData4.getValue('Invoice Date From' , l)
	String invoiceDateTo = excelData4.getValue('Invoice Date To' , l)
	String parentMenu3 = 'CAP'
	String subMenu3 = 'Contract Activation'
	String thirdMenu3 = 'Generate AR'
		
	//Login Into Web
	CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, username4, password4)
	CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenu'(parentMenu3, subMenu3, thirdMenu3)
	CustomKeywords.'id.co.fifgroup.fifcore.generateAR.formGenerateAR'(companyID, businessUnit, branch3,
		invoiceDateFrom, invoiceDateTo, GlobalVariable.teksOrder)
}