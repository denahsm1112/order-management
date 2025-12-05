package id.co.fifgroup.fifcore

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import groovy.transform.CompileStatic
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
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import id.co.fifgroup.fifcore.utilities


public class customerMaintenance {

	/**
	 *  Use for search Order Number In Customer Maintenance
	 * @param orderNumber
	 */
	@CompileStatic
	@Keyword
	public static void inquiryNomorOrder(String orderNumber, String customerNumber) {
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/00_inputTxt_orderNumber'), orderNumber)
		if(customerNumber !=  null) {
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/41_inputText_customerNumber'), customerNumber)
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/02_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Approve Order/04_button_detail'))
	}

	/**
	 *  Use for searcSh Order Number In Customer Maintenance
	 * @param orderNumber
	 */
	@CompileStatic
	@Keyword
	public static void idInfo(String customerName, String title, String nickname, String identityTipe, String identityNumber, String placeOfBirth, String dateOfBirth, String motherName,
			String customerFullName, String gender, String birthPlace, String address, String rt, String rw, String zipCode, String subZipCode, String province, String cityKabupaten,
			String kecamatan, String kelurahanDesa, String religion, String maritalStatus, String occupationOnId, String occupation, String nationality, String customerNumber) {
		String customerFullNameField = WebUI.getAttribute(findTestObject('Object Repository/FIFCORE/Customer Maintenance/01_inputText_customerName'), "value")
		//WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/01_inputText_customerName'), customerName)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/02_inputText_title'), title)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/03_inputText_nickname'), nickname)
		//		if (identityTipe == 'KTP'){
		//			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/05_type_ktp'), Keys.chord(Keys.DOWN))
		//			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/05_type_ktp'), Keys.chord(Keys.ENTER))
		//		} else if (identityTipe == 'RESI KTP') {
		//			for(int i = 0; i <2; i++) {
		//				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/05_type_ktp'), Keys.chord(Keys.DOWN))
		//			}
		//			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/05_type_ktp'), Keys.chord(Keys.ENTER))
		//		}
		//		//WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/07_inputText_identityNumber'), identityNumber)
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/08_inputText_placeBirth'), placeOfBirth)
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/09_inputText_dateBirth'), dateOfBirth)
		//		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/10_inputText_motherName'), motherName)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/11_inputText_customerFullName'), customerFullNameField)
		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/12_button_gender'))
		//		if (identityTipe == 'MALE'){
		//			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/12_button_gender'), Keys.chord(Keys.DOWN))
		//			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/12_button_gender'), Keys.chord(Keys.ENTER))
		//		} else if (identityTipe == 'FEMALE') {
		//			for(int i = 0; i <2; i++) {
		//				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/12_button_gender'), Keys.chord(Keys.DOWN))
		//			}
		//			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/12_button_gender'), Keys.chord(Keys.ENTER))
		//		}

		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/13_inputText_birthPlace'), birthPlace)
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/12_button_gender'), Keys.chord(Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/14_inputText_address'), address)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/15_inputText_rt'), rt)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/16_inputText_rw'), rw)

		//Zip Code
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/17_button_zipCode'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/18_inputText_zipCode'), zipCode)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/05_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/19_text_firstResult_zipCode'))

		//Sub Zip Code
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/20_button_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/05_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/32_firstResult_subZipCode'))

		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/26_button_religion'))
		//
		def religionMap = [
			'ISLAM': 2,
			'KRISTEN PROTESTAN': 3,
			'KRISTEN KHATOLIK': 4,
			'HINDU': 5,
			'BUDHA': 6,
			'KEPERCAYAAN': 7,
			'KONG HU CU': 8
		]

		def steps = religionMap[religion]

		if (steps != null) {
			for (def index : (1..steps)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/34_select_religion'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/34_select_religion'), Keys.chord(Keys.ENTER))
		}


		//		WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/25_button_nationality'))
		if(nationality == 'WNI') {
			for(int i = 0; i <1; i++ ) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/26_select_nationality'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Update Scrum 2/26_select_nationality'), Keys.chord(Keys.ENTER))
		}
		//		String isSingle = WebUI.getAttribute(findTestObject('Object Repository/FIFCORE/Customer Maintenance/37_text_marital'), 'value')
		//		if(isSingle == 'SINGLE') {
		//			KeywordUtil.logInfo('Marital is Single')

		String isSingle = WebUI.getAttribute(findTestObject('Object Repository/FIFCORE/Customer Maintenance/37_text_marital'), 'value')
		if(isSingle == 'SINGLE') {
			KeywordUtil.logInfo('Marital is Single')

		}else {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/27_button_spouseName'))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Update Scrum 2/28_inputText_customerNumberSpouseName'), customerNumber)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Update Scrum 2/28_firstResult_spouseName'))
		}
	}

	/**
	 *  Use for input in Customer Job Info and Financial Individual
	 * @param orderNumber
	 */
	@CompileStatic
	@Keyword
	public static void individualJob(String occupationType, String companyName, String sectorIndustry, String subSectorIndustry,
			String workSince, String salesIncome, String position, String companyAddress) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/01_button_header'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/02_button_addRow_plsChangeIndextoUse'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/02_button_occupationType'))
		if(occupationType == 'EMPLOYEE') {
			WebUI.click(findTestObject('Object Repository/Test/Page_IndividualJobBusinessInfo/21_cb_OccupationType_EMPLOYEE'))
		}else if(occupationType == 'NON EMPLOYEE') {
			WebUI.click(findTestObject('Object Repository/Test/Page_IndividualJobBusinessInfo/22_cb_OccupationType_NON EMPLOYEE'))
		}else if(occupationType == 'PROFESSIONAL') {
			WebUI.click(findTestObject('Object Repository/Test/Page_IndividualJobBusinessInfo/23_cb_OccupationType_PROFESSIONAL'))
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/03_inputText_companyName'), companyName)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/04_button_sectorIndustry'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Reusable Element/03_inputText_withFormatCodenDesciption'), sectorIndustry)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/04_firstResult'))

		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/05_button_subSectorIndustry'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Reusable Element/03_inputText_withFormatCodenDesciption'), subSectorIndustry)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/04_firstResult'))

		//WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/06_inputText_licenseNumber'), licenseNumber)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/07_inputText_workSince'), workSince)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/08_inputText_salesTurnover'), salesIncome)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/09_inputText_positition'), position)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/10_inputText_companyAddress'), companyAddress)
	}


	/**
	 *  Use for input in Customer Job Info and Financial Individual
	 * @param orderNumber
	 */
	@CompileStatic
	@Keyword
	public static void financialIndividual(String borrowerIncome, String spouseIncome, String otherIncome, String expense) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/15_button_ccy_borrowerIncome'))
		for(int i = 0; i <2; i++) {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/15_button_ccy_borrowerIncome'), Keys.chord(Keys.DOWN))
		}
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/15_button_ccy_borrowerIncome'), Keys.chord(Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/11_inputText_borrowerIncome'), borrowerIncome)

		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/16_button_ccy_spouseIncome'))
		for(int i = 0; i <2; i++) {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/16_button_ccy_spouseIncome'), Keys.chord(Keys.DOWN))
		}
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/16_button_ccy_spouseIncome'), Keys.chord(Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/12_inputText_spouseIncome'), spouseIncome)

		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/17_button_ccy_otherIncome'))
		for(int i = 0; i <2; i++) {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/17_button_ccy_otherIncome'), Keys.chord(Keys.DOWN))
		}
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/17_button_ccy_otherIncome'), Keys.chord(Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/13_inputText_otherIncome'), otherIncome)

		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/18_button_ccy_expense'))
		for(int i = 0; i <2; i++) {
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/18_button_ccy_expense'), Keys.chord(Keys.DOWN))
		}
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/18_button_ccy_expense'), Keys.chord(Keys.ENTER))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Customer Job Info dan Financial Individu/14_inputText_expense'), expense)
	}

	/**
	 *  Use for input in Customer Job Info and Financial Individual
	 * @param orderNumber
	 */
	@CompileStatic
	@Keyword
	public static void inputEmergencyInfo(String name, String relationship, String occupationType, String companyName, String companyAddress) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/00_button_emergencyInfo'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/01_inputText_name'), name)

		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/02_button_relationship'))
		def relationshipMap = [
			'SUAMI': 1,
			'ISTERI': 2,
			'ANAK': 3,
			'AYAH': 4,
			'IBU': 5,
			'KAKAK': 6,
			'ADIK': 7,
			'KAKEK': 8,
			'NENEK': 9,
			'CUCU': 10,
			'SEPUPU': 11,
			'KEPONAKAN': 12,
			'PAMAN': 13,
			'BIBI': 14,
			'BESAN': 15,
			'MERTUA': 16,
			'MENANTU': 17,
			'IPAR': 18,
			'SAHABAT': 19,
			'TETANGGA': 20,
			'PEMIMPIN LOKAL': 21,
			'REKAN KERJA': 22,
			'ATASAN': 23,
			'BAWAHAN': 24,
			'ORANG TUA': 25,
			'SAUDARA': 26,
			'LAIN-LAIN': 27,
		]

		def steps = relationshipMap[relationship]

		if (steps != null) {
			for (def index : (0..steps)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/02_button_relationship'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/02_button_relationship'), Keys.chord(Keys.ENTER))
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/05_ddl_occupationType'))
		if(occupationType == 'EMPLOYEE') {
			WebUI.click(findTestObject('Object Repository/Test/Page_IndividualJobBusinessInfo/21_cb_OccupationType_EMPLOYEE'))
		}else if(occupationType == 'NON EMPLOYEE') {
			WebUI.click(findTestObject('Object Repository/Test/Page_IndividualJobBusinessInfo/22_cb_OccupationType_NON EMPLOYEE'))
		}else if(occupationType == 'PROFESSIONAL') {
			WebUI.click(findTestObject('Object Repository/Test/Page_IndividualJobBusinessInfo/23_cb_OccupationType_PROFESSIONAL'))
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/03_inputText_companyName'), companyName)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/04_inputText_companyAddress'), companyAddress)


	}

	/**
	 *  Use for input in Customer Job Info and Financial Individual RO
	 * @param orderNumber
	 */
	@CompileStatic
	@Keyword
	public static void inputEmergencyInfoAddressRO(String addressType, String address, String rt, String rw, String zipCode,
			String addressType1, String addressType2, String addressType3, String addressType4) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/13_button_add_emergencyInfo'))

		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'))
		//var
		def addressTypeMap = [
			'COLLECTION ADDRESS': 1,
			'HOME ADDRESS': 2,
			'MAILING ADDRESS': 3,
			'OFFICE ADDRESS': 4,
			'VERIFICATION ADDRESS': 5
		]
		def steps = addressTypeMap[addressType]

		if (steps != null) {
			for (def index : (1..steps)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.ENTER))
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/05_inputText_address'), address)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/06_inputText_rt'), rt)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/07_inputText_rw'), rw)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/08_button_zipCode'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Reusable Element/07_inputText_modalId'), zipCode)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/08_tr_firstResult'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/09_button_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))

		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/13_button_add_emergencyInfo'))
		def steps1 = addressTypeMap[addressType1]
		if (steps1 != null) {
			for (def index : (1..steps1)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.ENTER))
		}
		if (steps != null) {
			for (def index : (0..steps)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.ENTER))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/09_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
		}

		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/13_button_add_emergencyInfo'))
		def steps2 = addressTypeMap[addressType2]
		if (steps2 != null) {
			for (def index : (1..steps2)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.ENTER))
		}
		if (steps1 != null) {
			for (def index : (0..steps1)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.ENTER))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/09_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
		}
		
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/13_button_add_emergencyInfo'))
		def steps3 = addressTypeMap[addressType3]
		if (steps3 != null) {
			for (def index : (1..steps3)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.ENTER))
		}
		if (steps2 != null) {
			for (def index : (0..steps2)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.ENTER))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/09_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
		}

				WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/13_button_add_emergencyInfo'))
				def steps4 = addressTypeMap[addressType4]
				if (steps4 != null) {
					for (def index : (1..steps4)) {
						WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.DOWN))
					}
					WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.ENTER))
				}
				if (steps3 != null) {
					for (def index : (0..steps3)) {
						WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.DOWN))
					}
					WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.ENTER))
					WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/09_button_subZipCode'))
					WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
					WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
					WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
				}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/12_button_checklist1'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/13_button_checklist2'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/14_button_checklist3'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/15_button_checklist4'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/16_button_checklist5'))

		//		WebDriver driver = DriverFactory.getWebDriver()
		//		WebElement TableTarget = driver.findElement(By.xpath("(//div[@class='z-listbox-body'])[11]//tbody[1]"))
		//		List<WebElement> rows_tableTarget = TableTarget.findElements(By.tagName('tr'))
		//		int rows_countTarget = rows_tableTarget.size()
		//		for ( int x=0; x<rows_countTarget; x++) {
		//				WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'), ['addRow' : x])
		//				WebUI.setText(findTestObject('Object Repository/MBS Parent Child Flag/Page Marketing/58 varTableTarget',['addCol' : i, 'addRow' : x]), addressType4)
		//			}
		//		}

		//		// Lakukan perulangan dari tr 1 hingga 5
		//		for (int trValue = 1; trValue <= 5; trValue++) {
		//		    String xpath = "(//div[@class='z-listbox-body'])[11]//tbody[1]/tr["+trValue.toString()+"]/td[9]//input"
		//			println(xpath)
		//			WebUI.click(findTestObject(xpath))
		//		}
	}

	/**
	 *  Use for input in Customer Job Info and Financial Individual
	 * @param orderNumber
	 */
	@CompileStatic
	@Keyword
	public static void inputEmergencyInfoAddress(String addressType, String address, String rt, String rw, String zipCode,
			String addressType1, String addressType2, String addressType3, String addressType4) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/13_button_add_emergencyInfo'))

		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'))
		//var
		def addressTypeMap = [
			'COLLECTION ADDRESS': 1,
			'HOME ADDRESS': 2,
			'MAILING ADDRESS': 3,
			'OFFICE ADDRESS': 4,
			'VERIFICATION ADDRESS': 5
		]
		def steps = addressTypeMap[addressType]

		if (steps != null) {
			for (def index : (1..steps)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.ENTER))
		}
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/05_inputText_address'), address)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/06_inputText_rt'), rt)
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/07_inputText_rw'), rw)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/08_button_zipCode'))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Reusable Element/07_inputText_modalId'), zipCode)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/08_tr_firstResult'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/09_button_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))

		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/13_button_add_emergencyInfo'))
		def steps1 = addressTypeMap[addressType1]
		if (steps1 != null) {
			for (def index : (1..steps1)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.ENTER))
		}
		if (steps != null) {
			for (def index : (0..steps)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.ENTER))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/09_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
		}

		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/13_button_add_emergencyInfo'))
		def steps2 = addressTypeMap[addressType2]
		if (steps2 != null) {
			for (def index : (1..steps2)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.ENTER))
		}
		if (steps1 != null) {
			for (def index : (0..steps1)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.ENTER))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/09_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
		}

		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/13_button_add_emergencyInfo'))
		def steps3 = addressTypeMap[addressType3]
		if (steps3 != null) {
			for (def index : (1..steps3)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.ENTER))
		}
		if (steps2 != null) {
			for (def index : (0..steps2)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.ENTER))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/09_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
		}

		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/13_button_add_emergencyInfo'))
		def steps4 = addressTypeMap[addressType4]
		if (steps4 != null) {
			for (def index : (1..steps4)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/35_button_addressType'), Keys.chord(Keys.ENTER))
		}
		if (steps3 != null) {
			for (def index : (0..steps3)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/10_button_copyFrom'), Keys.chord(Keys.ENTER))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/09_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/12_button_checklist1'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/13_button_checklist2'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/14_button_checklist3'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/15_button_checklist4'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/16_button_checklist5'))

		//		WebDriver driver = DriverFactory.getWebDriver()
		//		WebElement TableTarget = driver.findElement(By.xpath("(//div[@class='z-listbox-body'])[11]//tbody[1]"))
		//		List<WebElement> rows_tableTarget = TableTarget.findElements(By.tagName('tr'))
		//		int rows_countTarget = rows_tableTarget.size()
		//		for ( int x=0; x<rows_countTarget; x++) {
		//				WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'), ['addRow' : x])
		//				WebUI.setText(findTestObject('Object Repository/MBS Parent Child Flag/Page Marketing/58 varTableTarget',['addCol' : i, 'addRow' : x]), addressType4)
		//			}
		//		}

		//		// Lakukan perulangan dari tr 1 hingga 5
		//		for (int trValue = 1; trValue <= 5; trValue++) {
		//		    String xpath = "(//div[@class='z-listbox-body'])[11]//tbody[1]/tr["+trValue.toString()+"]/td[9]//input"
		//			println(xpath)
		//			WebUI.click(findTestObject(xpath))
		//		}
	}

	/**
	 *  Use for input in Customer Job Info and Financial Individual
	 * @param orderNumber
	 */
	@CompileStatic
	@Keyword
	public static void inputEmergencyInfoContactInfo(String contactType1, String contactType2, String contactType3,
			String email, String phoneNumber1, String phoneNumber2, String specialNotes) {
		int contactInfoMuch = 3
		for(int i = 1; i <= contactInfoMuch; i++) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/11_button_addRow_contactInfo'))
		}

		//var
		def contactTypeMap = [
			'EMAIL': 1,
			'FAX': 2,
			'HOUSE': 3,
			'MOBILE': 4,
			'2': 5,
			'OFFICE':6
		]
		def steps = contactTypeMap[contactType1]

		if (steps != null) {
			for (def index : (0..steps)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/17_button_contactType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/17_button_contactType'), Keys.chord(Keys.ENTER))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/18_inputText_contactInfo1'), email)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/20_button_checklist1'))
		}

		if(contactType3 == 'MOBILE PHONE 2') {
			for(int i=0;i<=8;i++) {
				//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/26_button_contactType3'))
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/25_button_contactType2'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/25_button_contactType2'), Keys.chord(Keys.ENTER))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/19_inputText_contactInfo2'), phoneNumber1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/21_button_smartphone_checklist1'))

		}

		def steps1 = contactTypeMap[contactType2]
		if (steps1 != null) {
			for (def index : (0..steps1)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/26_button_contactType3'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/26_button_contactType3'), Keys.chord(Keys.ENTER))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/22_inputText_contactInfo3'), phoneNumber2)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/23_button_checklist_smartphone2'))
		}

		//		def steps2 = contactTypeMap[contactType3]
		//		if (steps2 != null) {
		//			for (def index : (1..steps2)) {
		//				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/26_button_contactType3'), Keys.chord(Keys.DOWN))
		//			}
		//			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/26_button_contactType3'), Keys.chord(Keys.ENTER))
		//			WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/22_inputText_contactInfo3'), phoneNumber2)
		//			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/23_button_checklist_smartphone2'))
		//			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/24_button_checklist_primary2'))
		//		}

		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/28_inputText_specialNotes'), specialNotes)
	}

	//	@CompileStatic
	@Keyword
	public static void inputEmergencyInfoContactInfoNMCRO(String contactType1, String contactType2, String contactType3,
			String email, String phoneNumber1, String phoneNumber2, String specialNotes, int howMuchContactInfo) {
		int contactInfoMuch = 3
		for(int i = 1; i <= contactInfoMuch; i++) {
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/11_button_addRow_contactInfo'))
		}

		//var
		def contactTypeMap = [
			'EMAIL': 1,
			'FAX': 2,
			'HOUSE': 3,
			'MOBILE': 4,
			'2': 5,
			'OFFICE':6
		]
		def steps = contactTypeMap[contactType1]

		if (steps != null) {
			for (def index : (0..steps)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/17_button_contactType'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/17_button_contactType'), Keys.chord(Keys.ENTER))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/18_inputText_contactInfo1'), email)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/20_button_checklist1'))
		}

		if(contactType3 == 'MOBILE PHONE 2') {
			for(int i=0;i<=8;i++) {
				//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/26_button_contactType3'))
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/25_button_contactType2'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/25_button_contactType2'), Keys.chord(Keys.ENTER))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/19_inputText_contactInfo2'), phoneNumber1)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/21_button_smartphone_checklist1'))

		}

		def steps1 = contactTypeMap[contactType2]
		if (steps1 != null) {
			for (def index : (0..steps1)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/26_button_contactType3'), Keys.chord(Keys.DOWN))
			}
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/26_button_contactType3'), Keys.chord(Keys.ENTER))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/22_inputText_contactInfo3'), phoneNumber2)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/23_button_checklist_smartphone2'))
		}

		//		def steps2 = contactTypeMap[contactType3]
		//		if (steps2 != null) {
		//			for (def index : (1..steps2)) {
		//				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/26_button_contactType3'), Keys.chord(Keys.DOWN))
		//			}
		//			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/26_button_contactType3'), Keys.chord(Keys.ENTER))
		//			WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/22_inputText_contactInfo3'), phoneNumber2)
		//			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/23_button_checklist_smartphone2'))
		//			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/24_button_checklist_primary2'))
		//		}

		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Emergency Info/28_inputText_specialNotes'), specialNotes)
	}
	/**
	 *  Use for input in Other Address and Contact Info
	 * @param orderNumber
	 */
	@CompileStatic
	@Keyword
	public static void inputOtherAddresandContactInfo(String addressType1, String addressType2, String addressType3, String addressType4,
			String addressType5, String addressType6, String addressType7, String addressType8, String email) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/01_button_otherAddressAndContactInfo'))
		String dataNotFound = WebUI.getText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/14_text_noDataFound'))
		if(dataNotFound == 'No Data Found') {
			
		}
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/12_button_add_atindex2'))
		def addressTypeMap = [
			'COLLECTION ADDRESS': 1,
			'HOME ADDRESS': 2,
			'MAILING ADDRESS': 3,
			'OFFICE ADDRESS': 4,
			'VERIFICATION ADDRESS': 5
		]

		//Set Address
		def steps = addressTypeMap[addressType1]
		//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'))
		if (steps != null) {
			for (def index : (1..steps)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.DOWN))
			}
			//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
		}

		//Copy From
		utilities.sendKeysWithAddressType(addressType2)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/03_button_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/04_checklist_collectionAddress'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
		//		public static void sendKeysWithAddressType(String addressType, TestObject testObject) {
		//		def steps1 = addressTypeMap[addressType2]
		//
		//		if (steps1 != null) {
		//			for (def index : (0..steps1)) {
		//				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_copyFrom'), Keys.chord(Keys.DOWN))
		//			}
		//			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_copyFrom'), Keys.chord(Keys.ENTER))
		//		}
		//		}

		//Set Address
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/12_button_add_atindex2'))
		def steps2 = addressTypeMap[addressType3]
		//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'))
		if (steps != null) {
			for (def index : (1..steps2)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.DOWN))
			}
			//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
		}

		utilities.sendKeysWithAddressType(addressType4)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/03_button_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/05_checklist_homeAddress'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))

		//Set Address
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/12_button_add_atindex2'))
		def steps3 = addressTypeMap[addressType5]
		//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'))
		if (steps != null) {
			for (def index : (1..steps3)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.DOWN))
			}
			//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
		}

		utilities.sendKeysWithAddressType(addressType6)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/03_button_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/06_checklist_mailingAddress'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))

		//Set Address
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/12_button_add_atindex2'))
		def steps4 = addressTypeMap[addressType7]
		//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'))
		if (steps != null) {
			for (def index : (1..steps4)) {
				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.DOWN))
			}
			//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
		}

		utilities.sendKeysWithAddressType(addressType8)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/03_button_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/07_checklist_officeAddress'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))

		//Contact info
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/08_button_addRow'))
		WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/09_button_contactType'), Keys.chord(Keys.DOWN))
		WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/10_inputText_email'), email)
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/11_checklist_primaryEmail'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/12_checklist_smartphoneMobilePhone1'))
		//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
	}

	@CompileStatic
	@Keyword
	public static void inputOtherAddresandContactInfoNMCRO(String addressType1, String addressType2, String addressType3, String addressType4,
			String addressType5, String addressType6, String addressType7, String addressType8, String email) {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/01_button_otherAddressAndContactInfo'))

		boolean isColAddress = WebUI.verifyTextPresent('COLLECTION ADDRESS', false)
		boolean isHomeAddress = WebUI.verifyTextPresent('HOME ADDRESS', false)
		boolean isVerAddress = WebUI.verifyTextPresent('VERIFICATION ADDRESS', false)
		if(isColAddress && isHomeAddress && isVerAddress) {
			KeywordUtil.logInfo("Ini Jalan IF Statement")
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/12_button_add_atindex2'))
			def addressTypeMap = [
				'COLLECTION ADDRESS': 1,
				'HOME ADDRESS': 2,
				'MAILING ADDRESS': 3,
				'OFFICE ADDRESS': 4,
				'VERIFICATION ADDRESS': 5
			]

			//Set Address
			def steps = addressTypeMap[addressType1]
			//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'))
			if (steps != null) {
				for (def index : (1..steps)) {
					WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.DOWN))
				}
				//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
			}

			//Copy From

			utilities.sendKeysWithAddressType(addressType2)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/03_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/06_checklist_mailingAddress'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))

			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/12_button_add_atindex2'))
			def steps2 = addressTypeMap[addressType3]
			//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'))
			if (steps != null) {
				for (def index : (1..steps2)) {
					WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.DOWN))
				}
				//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
			}

			utilities.sendKeysWithAddressType(addressType4)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/03_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/07_checklist_officeAddress'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
		} else {
			KeywordUtil.logInfo("Ini Jalan ELSE Statement")
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/12_button_add_atindex2'))
			def addressTypeMap = [
				'COLLECTION ADDRESS': 1,
				'HOME ADDRESS': 2,
				'MAILING ADDRESS': 3,
				'OFFICE ADDRESS': 4,
				'VERIFICATION ADDRESS': 5
			]

			//Set Address
			def steps = addressTypeMap[addressType1]
			//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'))
			if (steps != null) {
				for (def index : (1..steps)) {
					WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.DOWN))
				}
				//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
			}

			//Copy From

			utilities.sendKeysWithAddressType(addressType2)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/03_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/05_checklist_homeAddress'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))
			//		public static void sendKeysWithAddressType(String addressType, TestObject testObject) {
			//		def steps1 = addressTypeMap[addressType2]
			//
			//		if (steps1 != null) {
			//			for (def index : (0..steps1)) {
			//				WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_copyFrom'), Keys.chord(Keys.DOWN))
			//			}
			//			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_copyFrom'), Keys.chord(Keys.ENTER))
			//		}
			//		}

			//Set Address
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/12_button_add_atindex2'))
			def steps2 = addressTypeMap[addressType3]
			//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'))
			if (steps != null) {
				for (def index : (1..steps2)) {
					WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.DOWN))
				}
				//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
			}

			utilities.sendKeysWithAddressType(addressType4)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/03_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/05_checklist_homeAddress'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))

			//Set Address
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/12_button_add_atindex2'))
			def steps3 = addressTypeMap[addressType5]
			//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'))
			if (steps != null) {
				for (def index : (1..steps3)) {
					WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.DOWN))
				}
				//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
			}

			utilities.sendKeysWithAddressType(addressType6)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/03_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/06_checklist_mailingAddress'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))

			//Set Address
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/12_button_add_atindex2'))
			def steps4 = addressTypeMap[addressType7]
			//WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'))
			if (steps != null) {
				for (def index : (1..steps4)) {
					WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.DOWN))
				}
				//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
			}

			utilities.sendKeysWithAddressType(addressType8)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/03_button_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/01_button_find'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/09_tr_firstResult_subZipCode'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/07_checklist_officeAddress'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/10_button_oke'))

			//Contact info
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/08_button_addRow'))
			WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/09_button_contactType'), Keys.chord(Keys.DOWN))
			WebUI.setText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/10_inputText_email'), email)
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/11_checklist_primaryEmail'))
			WebUI.click(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/12_checklist_smartphoneMobilePhone1'))
			//WebUI.sendKeys(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/02_button_addressType'), Keys.chord(Keys.ENTER))
		}
	}


	/**
	 *  Use for input in Other Address and Contact Info
	 * @param orderNumber
	 */
	@CompileStatic
	@Keyword
	public static void inputSave() {
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/14_button_save'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/15_button_yes'))
		WebUI.waitForPageLoad(10)
		String customerNumber = WebUI.getText(findTestObject('Object Repository/FIFCORE/Customer Maintenance/Other Addresses and Contact Info/13_text_successSave'))
		WebUI.click(findTestObject('Object Repository/FIFCORE/Reusable Element/16_button_ok_tanpaSpasi'))
	}

}
