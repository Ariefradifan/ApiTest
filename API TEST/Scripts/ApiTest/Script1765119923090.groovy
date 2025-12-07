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

// AC 1 //
 Execute query untuk check param_active pada DB FIFWS
CustomKeywords.'id.co.fifgroup.apiWS.DBConnectionTest.ConnectDB'(hostFIFWS, portFIFWS, sidFIFWS, usernameFIFWS, passwordFIFWS)

String queryCheckParam = "SELECT VALUE FROM WS_MST_PARAM WHERE KEY = 'Param_Active'"
println("Query yang dieksekusi: " + queryCheckParam)

// Mendapatkan hasil query dalam bentuk list
List<List> paramActiveResult = CustomKeywords.'id.co.fifgroup.apiWS.DBConnectionTest.executeQueryAndReturnResult'(queryCheckParam)
println("Hasil query: " + paramActiveResult)

// Periksa jika hasil query tidak kosong
if (!paramActiveResult.isEmpty()) {
    // Ambil nilai param_active dari hasil query
    def paramActive = paramActiveResult.get(0).get("VALUE")

   // Cek nilai param_active
    if (paramActive == 'Y') {
        println("Nilai param_active adalah 'Y'")
    } else if (paramActive == 'N') {
        println("Nilai param_active adalah 'N'")
    } else {
        println("Nilai param_active tidak valid")
    }
} else {
    println("Tidak ada hasil dari query")
}

// Start Connect to FIFDAF
CustomKeywords.'id.co.fifgroup.apiWS.DBConnectionTest.ConnectDB'(hostFIFDAF, portFIFDAF, sidFIFDAF, usernameFIFDAF, passwordFIFDAF)

// Query check table trn_order
String querySelectTrnOrder = "SELECT  FLAG_AP , FLAG_BJJ , FLAG_STAGING_AP_BJJ , a.* FROM TRN_ORDER a WHERE FLAG_AP IS NOT NULL AND FLAG_BJJ IS NOT NULL AND FLAG_STAGING_AP_BJJ IS NOT NULL"
println(querySelectTrnOrder)
CustomKeywords.'id.co.fifgroup.apiWS.DBConnectionTest.executeQuery'(querySelectTrnOrder)

// Query update Flag Staging Ap Bjj
String queryUpdateFlagStgApBjj = "UPDATE TRN_ORDER SET FLAG_STAGING_AP_BJJ = '' WHERE FLAG_STAGING_AP_BJJ IS NOT NULL"
println(queryUpdateFlagStgApBjj)
CustomKeywords.'id.co.fifgroup.apiWS.DBConnectionTest.updateQuery'(queryUpdateFlagStgApBjj)

// Start Connect to FIFWS
CustomKeywords.'id.co.fifgroup.apiWS.DBConnectionTest.ConnectDB'(hostFIFWS, portFIFWS, sidFIFWS, usernameFIFWS, passwordFIFWS)

// Query to delete data from table WS_STG_AP_BJJ
String queryDeleteWsStgApBjj = "DELETE FROM WS_STG_AP_BJJ"
println(queryDeleteWsStgApBjj)
CustomKeywords.'id.co.fifgroup.apiWS.DBConnectionTest.updateQuery'(queryDeleteWsStgApBjj)

// Hit API scheduler sync trn_order to staging fifws
RequestObject objectRepo1 = findTestObject('Object Repository/Postman/SYNC_TRN_ORDER_TO_STG_FIFWS')
ResponseObject objectResp1 = WS.sendRequestAndVerify(objectRepo1, FailureHandling.STOP_ON_FAILURE)
CustomKeywords.'id.co.fifgroup.apiWS.Utilities.verifySchedullerSendDataStagingDAFToAP'(objectResp1)

// Check if data exists in the table WS_STG_AP_BJJ after sync
String queryCheckDataExists = "SELECT COUNT(*) AS data_count FROM WS_STG_AP_BJJ"
        def dataCount = CustomKeywords.'id.co.fifgroup.apiWS.DBConnectionTest.executeQueryAndReturnResult'(queryCheckDataExists)

        if (dataCount[0].data_count < 0) {
            println("Data exists in WS_STG_AP_BJJ after sync.")
        } else {
            println("No data found in WS_STG_AP_BJJ after sync.")
        }
// Hit API APBJJ Scheduler TEST
RequestObject objectRepo2 = findTestObject('Object Repository/AstraPay/APBJJ_Scheduler_TEST')
ResponseObject objectResp2 = WS.sendRequestAndVerify(objectRepo2, FailureHandling.STOP_ON_FAILURE)
CustomKeywords.'id.co.fifgroup.apiWS.Utilities.verifySchedullerSyncDataBJJToStagingDAF'(objectResp2)

// Query to check flag_send field in the table WS_STG_AP_BJJ after sync
String queryCheckFlagSend = "SELECT COUNT(*) AS flagged_count FROM WS_STG_AP_BJJ WHERE flag_send = 'SUCCESS'"
def flaggedCount = CustomKeywords.'id.co.fifgroup.apiWS.DBConnectionTest.executeQueryAndReturnResult'(queryCheckFlagSend)

if (flaggedCount[0].flagged_count < 0) {
	println("Data with flag_send = 'SUCCESS' found in WS_STG_AP_BJJ after sync.")
} else {
	println("No data found with flag_send = 'SUCCESS' in WS_STG_AP_BJJ after sync.")
}