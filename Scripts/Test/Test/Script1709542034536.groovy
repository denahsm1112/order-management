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
import java.text.SimpleDateFormat as SimpleDateFormat
import java.util.Date as Date

TestData excelData = findTestData('Data Files/Test/Test')

//Data Login
//String parentMenu = 'CAP'
//
//String subMenu = 'Customer'
//
//String thirdMenu = 'Customer Maintenance'
//
//String orderNumber = '10123002918'
//
//String username = '14657'
//
//String password = 'abc'
GlobalVariable.teksOrder = '10124008174'

//Customer Maintenance
//Set test Data
String dataCustomerMaintenance = 'Data Files/Submit Order NMC/Customer Maintenance NMC'

GlobalVariable.testDataCustomerMaintenance = dataCustomerMaintenance

//Customer Maintenance
WebUI.callTestCase(findTestCase('Test Cases/Submit Order UFI/Customer Maintenance'), null)

WebUI.closeBrowser()

//Generate AR
TestData excelData4 = findTestData('Data Files/Submit Order NMC/Generate AR NMC')

for (int l = 1; l <= excelData4.getRowNumbers(); l++) {
    String username = excelData4.getValue('Username', l)

    String password = excelData4.getValue('Password', l)

    String companyIDGAR = excelData4.getValue('Company', l)

    String businessUnitGAR = excelData4.getValue('Business Unit', l)

    String branch = excelData4.getValue('Branch', l)

    SimpleDateFormat formatter = new SimpleDateFormat('dd-MM-yyyy')

    SimpleDateFormat formatterDD = new SimpleDateFormat('dd')

    Date date = new Date()

    String invoiceDateFrom = formatter.format(date)

    String invoiceDateTo = formatter.format(date)

    String parentMenu = 'CAP'

    String subMenu = 'Contract Activation'

    String thirdMenu = 'Generate AR'

    //Login Into Web
    CustomKeywords.'id.co.fifgroup.fifcore.loginFifcore.loginIntoWeb'(GlobalVariable.url, username, password)

    CustomKeywords.'id.co.fifgroup.fifcore.utilities.chooseMenuAndSubMenu'(parentMenu, subMenu, thirdMenu)

    //Generate AR
    CustomKeywords.'id.co.fifgroup.fifcore.generateAR.formGenerateAR'(companyIDGAR, businessUnitGAR, branch, invoiceDateFrom, 
        invoiceDateTo, GlobalVariable.teksOrder) //	WebUI.delay(60)
    //	CustomKeywords.'id.co.fifgroup.fifcore.utilities.logoutFromWeb'()
    //	WebUI.closeBrowser()
}

