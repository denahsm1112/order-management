//////import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
//////import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
//////import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
//////import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
//////import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
//////import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
//////import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
//////import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
//////import com.kms.katalon.core.model.FailureHandling as FailureHandling
//////import com.kms.katalon.core.testcase.TestCase as TestCase
//////import com.kms.katalon.core.testdata.TestData as TestData
//////import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
//////import com.kms.katalon.core.testobject.TestObject as TestObject
//////import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
//////import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
//////import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
//////import internal.GlobalVariable as GlobalVariable
//////import org.openqa.selenium.Keys as Keys
//////
////////// String asal
////////String fullString = "PO berhasil tergenerate dengan PO Number: 1010024PO00002295";
////////
////////// Mencari indeks dari karakter '-'
////////int indexOfDash = fullString.indexOf(':');
////////
////////// Mengambil substring dari indeks 0 hingga indeks sebelum karakter '-'
////////String substring = fullString.substring(0, indexOfDash).trim();
////////
////////// Menampilkan hasil
////////System.out.println("Substring: " + substring);
//////
//////def teks = "PO berhasil tergenerate dengan PO Number: 1010024PO00002295 dan hanya mengambil teks ini saja 1010024PO00002295"
//////
//////def pattern = /(?<=PO Number: )\d+PO\d+/
//////def matcher = (teks =~ pattern)
//////
//////if (matcher.find()) {
//////	def nomorPO = matcher.group(0)
//////	println nomorPO
//////} else {
//////	println "Nomor PO tidak ditemukan dalam teks."
//////}
////
//////String invoiceString = "Invoice terbentuk dengan nomor invoice : [1010024I00001572]";
//////String nomorInvoice = invoiceString.replaceAll("[^0-9]", "");
//////System.out.println("Nomor invoice: " + nomorInvoice);
////
//////import java.util.Random
////import com.github.javafaker.Faker
//////
////loop = 50
////for(i = 1; i<=loop;i++) {
////Faker faker = new Faker()
//////String number = faker.number().randomNumber(8, false)
////String randomNik8digit = faker.number().randomDigitNotZero()
////def nik = '32030125' + randomNik8digit
//////String hacker = faker.number().digits(8)
//////println(hacker)
////println(nik)
////}
//////
//////String fullName = "${faker.name().fullName()} ${faker.name().firstName()} ${faker.name().lastName()}"
//////println("Fake Name: " + fullName)
////
////// Function to generate random full name
//////String generateRandomFullName() {
//////	def possibleFirstNames = ["John", "Jane", "Alice", "Bob", "Emma", "Michael", "Sophia", "William", "Olivia", "James", "Kitamaols", "Sapuh"]
//////	def possibleMiddleNames = ["Smith", "Johnson", "Brown", "Taylor", "Martinez", "White", "Harris", "Clark", "Lewis", "Young", "Doesin", "Pengki"]
//////	def possibleLastNames = ["Smith", "Johnson", "Brown", "Taylor", "Martinez", "White", "Harris", "Clark", "Lewis", "Young", "Doesin", "Pengki"]
//////	
//////    def randomFirstName = possibleFirstNames[new Random().nextInt(possibleFirstNames.size())]
//////	def randomMiddleName = possibleMiddleNames[new Random().nextInt(possibleMiddleNames.size())]
//////    def randomLastName = possibleLastNames[new Random().nextInt(possibleLastNames.size())]
//////    return "$randomFirstName $randomMiddleName $randomLastName"
//////}
//////
//////// Usage
//////def randomFullName = generateRandomFullName()
//////println "Random Full Name: $randomFullName"
//////
//////
//////import org.apache.commons.lang.RandomStringUtils as RandomStringUtils
//////def bpkbNo = 'R99' + RandomStringUtils.randomNumeric(8)
//////println(bpkbNo)
//////
//////import java.util.Calendar
//////
//////// Get current system date and time
//////Calendar calendar = Calendar.getInstance()
//////
//////// Add one hour to the current time
//////calendar.add(Calendar.HOUR_OF_DAY, 1)
//////
//////// Extract only the hour part
//////int hour = calendar.get(Calendar.HOUR_OF_DAY)
//////
//////println "Modified Hour: " + hour
////
//////def teksAwal = "IBU JULES. O'KEEFE"
//////def teksAkhir = teksAwal.replaceAll(/[^\p{L}\p{N}\s]/, '')
//////println(teksAkhir)
//
//def message = "Order id 10124003096 with Customer number 101240002091 get Reject treatment recommendation."
//
//// Definisikan pola ekspresi reguler untuk mencocokkan nomor pelanggan
//def pattern = /Customer number (\d+)/
//
//// Cari kecocokan pola dalam pesan
//def matcher = (message =~ pattern)
//
//// Jika ada kecocokan, ambil nomor pelanggan dari grup ke-1
//if (matcher.find()) {
//	def customerNumber = matcher.group(1)
//	println "Customer number: $customerNumber"
//} else {
//	println "Nomor pelanggan tidak ditemukan dalam pesan."
//}

def message = "Order id 10124003105 with Customer number 101240002097 get Reject treatment recommendation."

// Definisikan pola ekspresi reguler untuk mencocokkan Order id dan Customer number
def orderIdPattern = /Order id (\d+)/
def customerNumberPattern = /Customer number (\d+)/

// Cari kecocokan pola dalam pesan
def orderIdMatcher = (message =~ orderIdPattern)
def customerNumberMatcher = (message =~ customerNumberPattern)

// Jika ada kecocokan, ambil Order id dan Customer number
def orderId = orderIdMatcher.find() ? orderIdMatcher.group(1) : "Tidak ditemukan"
def customerNumber = customerNumberMatcher.find() ? customerNumberMatcher.group(1) : "Tidak ditemukan"

println "Order id: $orderId"
println "Customer number: $customerNumber"
