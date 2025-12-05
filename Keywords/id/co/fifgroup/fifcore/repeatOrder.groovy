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

public class repeatOrder {
	@Keyword
	def initialInfo(String nik, String custName, String title, String placeBirth, String tglLahir, String namaIbu, String gender, String fullname, String marital,
			String occupationonId ,String occupation, String wp, String education, String wpm, String ojk, String subOccupation) {
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/1_idType/select_idType'), Keys.chord(Keys.DOWN, Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/2_NIK/input_NIK'), nik)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/3_customerName/input_custName'), custName)
		WebUI.setText(findTestObject('FIFCORE/form_Intial_Order/2_custInfo/3_customerName/input_custTitle'), title)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/4_birthInfo/input_placeOfBirth'), placeBirth)
		WebUI.waitForPageLoad(20)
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
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/09 popupZipcode'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Popup Zipcode')
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/01 btnUpdate'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/9_custFullName/input_custFullName'), fullname)
		if(gender == 'DIVORCED') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.ENTER))
		} else if(gender == 'MARRIED') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(gender == 'SINGLE') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		} else if(gender == 'OTHERS') {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/10_maritalStatus/select_maritalStatus'), Keys.chord(Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.DOWN, Keys.ENTER))
		}

		//Checkpoint
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/12_Occupation/select_Occupation'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupation)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		if(occupation == 'WIRASWASTA' || occupation == 'TIDAK TETAP' || occupation == 'LIMBAH' || occupation == 'PENGOBATAN ALTERNATIF') {
			KeywordUtil.logInfo('Occupation = '+ occupation)
		} else {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/11_button_subOccupatio'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), subOccupation)
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/12_button_occoOnI'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationonId)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/13_workingPeriod/input_workingPeriodY'), wp)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/2_custInfo/14_educationInfo/select_educationInfo'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), education)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_buCode', [('businessUnit') : education]))
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'))
		WebUI.waitForPageLoad(10)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.DOWN))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.DOWN))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.DOWN))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/NewOrder/12 monthPeriodeWork'), Keys.chord(Keys.ENTER))
	}

	@Keyword
	def formVerificationAddress(String address, String rt, String rw, String kodePos, String kodePos2) {
		WebUI.waitForPageLoad(2)
		WebUI.clearText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_Address'))
		if(WebUI.verifyElementVisible(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/01 popupAlamat'), FailureHandling.OPTIONAL)) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_okInformation'))
		} else {
			KeywordUtil.logInfo('Tidak Muncul Popup Alamat')
		}
		WebUI.acceptAlert(FailureHandling.OPTIONAL)
		WebUI.waitForPageLoad(2)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_Address'), address)
		WebUI.waitForPageLoad(2)
		WebUI.clearText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_RT'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_RT'), rt)
		WebUI.clearText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_RW'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/input_RW'), rw)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_zipCode'))
		WebUI.clearText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/NewOrder/16 txtOccupation'), kodePos)
		WebUI.delay(1)
		WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/1_Order/2_businessUnit/select_zipCode', [('businessUnit') : kodePos2]))
		WebUI.waitForPageLoad(2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_dataFirstSubZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_houseStatus'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/1_addressDetail/select_houseStatus2'), Keys.chord(Keys.DOWN, Keys.ENTER))
	}

	@Keyword
	def contactInfo(String contactInfo, String contactInfo2) {
		if(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/02 mobilePhone1'), 0, FailureHandling.OPTIONAL)) {
			WebUI.clearText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_mobilePhone1'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_mobilePhone1'), contactInfo)
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_mobilePhone1'), Keys.chord(Keys.TAB))
			WebUI.acceptAlert(FailureHandling.OPTIONAL)
		} else {
			KeywordUtil.logInfo('Mobile Phone 1 Tidak Ada')
		}
		if(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/03 mobilePhone2'), 0, FailureHandling.OPTIONAL)) {
			WebUI.clearText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_mobilePhone2'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_mobilePhone2'), contactInfo2)
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/input_mobilePhone2'), Keys.chord(Keys.TAB))
			WebUI.acceptAlert(FailureHandling.OPTIONAL)
		} else {
			KeywordUtil.logInfo('Mobile Phone 2 Tidak Ada')
		}
		if(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/15 officeFixedLine'), 0, FailureHandling.OPTIONAL)) {
			WebUI.clearText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/16 txtOfficeLine1'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/16 txtOfficeLine1'), '0216515551')
			WebUI.clearText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/17 txtOfficeLine2'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/17 txtOfficeLine2'), '0216515590')
			WebUI.clearText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/18 txtOfficeLine3'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/18 txtOfficeLine3'), '0216515385')
		} else {
			KeywordUtil.logInfo('Office Fixed Line Tidak Ada')
		}
		if(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/04 houseFixedLine'), 0, FailureHandling.OPTIONAL)) {
			WebUI.clearText(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/05 txtHouseFixedLine1'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/05 txtHouseFixedLine1'), '021')
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/05 txtHouseFixedLine1'), Keys.chord(Keys.TAB))
			WebUI.clearText(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/06 txtHouseFixedLine2'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/06 txtHouseFixedLine2'), '201928331')
			WebUI.acceptAlert(FailureHandling.OPTIONAL)
		} else {
			KeywordUtil.logInfo('House Fixed Line Tidak Ada')
		}

		if(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/13 primaryFirst'), 0, FailureHandling.OPTIONAL)) {
			if(WebUI.verifyElementChecked(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/13 primaryFirst'), 0, FailureHandling.OPTIONAL)) {
				KeywordUtil.logInfo('Nomor Pertama Sudah Checklist')
			} else {
				WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/13 primaryFirst'))
			}
		} else {
			KeywordUtil.logInfo('Nomor Pertama Tidak Ada')
		}
		if(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/checklistPrimary'), 0, FailureHandling.OPTIONAL)) {
			if(WebUI.verifyElementChecked(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/checklistPrimary'), 0, FailureHandling.OPTIONAL)) {
				KeywordUtil.logInfo('Nomor Kedua Sudah Checklist')
			} else {
				WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/3_addrVerification/2_contactInfo/checklistPrimary'))
			}
		} else {
			KeywordUtil.logInfo('Nomor Kedua Tidak Ada')
		}
		if(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/19 primaryThird'), 0, FailureHandling.OPTIONAL)) {
			if(WebUI.verifyElementChecked(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/19 primaryThird'), 0, FailureHandling.OPTIONAL)) {
				KeywordUtil.logInfo('Nomor Ketiga Sudah Checklist')
			} else {
				WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/19 primaryThird'))
			}
		} else {
			KeywordUtil.logInfo('Nomor Ketiga Tidak Ada')
		}
		if(WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/07 checklistPrimaryForth'), 0, FailureHandling.OPTIONAL)) {
			if(WebUI.verifyElementChecked(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/07 checklistPrimaryForth'), 0, FailureHandling.OPTIONAL)) {
				KeywordUtil.logInfo('Nomor Keempat Sudah Checklist')
			} else {
				WebUI.click(findTestObject('Object Repository/FIFCORE/Repeat Order/Initial Order/08 primaryForth'))
			}
		} else {
			KeywordUtil.logInfo('Nomor Keempat Tidak Ada')
		}
	}

	@Keyword
	def submitData(String occupationOnId, String ojk) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_Submit'))

		TestObject linkObject = findTestObject('Object Repository/FIFCORE/Update Scrum 2/21_occupatioOnId_status')
		List<WebElement> elements = WebUI.findWebElements(linkObject, 2)
		println(elements)
		def counter = 0
		def isYesAfterSubmit = WebUI.verifyElementPresent(findTestObject('Object Repository/FIFCORE/form_Intial_Order/btn_yesSaveData'), 0, FailureHandling.OPTIONAL)
		while(counter < elements.size()) {
			if(isYesAfterSubmit ==  false)
			{
				WebUI.click(findTestObject('Object Repository/FIFCORE/CLOP/01 Update Customer Data/02 txtOccupationId'))
				WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/04_inputText_bankName'), occupationOnId)
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/21 btnFind'))
				WebUI.waitForPageLoad(2)
				WebUI.click(findTestObject('Object Repository/FIFCORE/NewOrder/10 dataFirst'))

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
}
