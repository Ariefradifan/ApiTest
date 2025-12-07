package id.co.fifgroup.apiWS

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
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import groovy.json.JsonSlurper
import groovy.json.JsonBuilder as JsonBuilder
import groovy.json.JsonOutput as JsonOutput


import internal.GlobalVariable

public class Utilities {

	@Keyword
	def verifyLeadsFollowUp (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responseCode != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifyMstBranchFifcore (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responCode != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
		}
	}

	@Keyword
	def verifyMstBranchGran (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responCode != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
		}
	}

	@Keyword
	def verifyschedotp (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respStat == 'Scheduler Success') {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.respCode)
			KeywordUtil.logInfo("Message: " + jsonResp.respStat)
		}
	}

	@Keyword
	def verifyschedulerfifcore (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.resMessage == 'Scheduler Process') {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.error)
		}
	}

	@Keyword
	def verifyGetToken (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		KeywordUtil.logInfo("Access Token " + jsonResp.access_token)
		if (jsonResp.access_token != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.error_description)
		}
	}

	@Keyword
	def verifySendSignature (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.statusCode == '200') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo("Message " + jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.statusCode)
			KeywordUtil.logInfo("Message: " + jsonResp.message)
		}
	}

	@Keyword
	def verifySendSync (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responCode == '200') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo("Sync " + jsonResp.responStatus)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responStatus)
		}
	}

	@Keyword
	def verifyListSignCust (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responCode == '200') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.responMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
		}
	}

	@Keyword
	def verifyrestfifdocumentotp (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respCode == '200') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.respMsg)
			KeywordUtil.logInfo(jsonResp.addRespMsg)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.error)
		}
	}


	@Keyword
	def verifyrestfiffacecomparasion (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.code == 'SUCCESS') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.code)
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.message)
		}
	}

	@Keyword
	def verifyApiCekNosin (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == 200 ) {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
		}
	}

	@Keyword
	def verifyApiSte (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.StrategyOneResponse.Header.InquiryCode && jsonResp.StrategyOneResponse.Header.ProcessCode != null) {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
		}
	}

	@Keyword
	def verifyValidateServiceSMS (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responseCode == '0') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responseCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responseMessaage)
		}
	}

	@Keyword
	def verifyrestfifgetdata (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (response != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responseCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responseMessaage)
		}
	}

	@Keyword
	def verifyrrestfifcounter (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (response != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responseCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responseMessaage)
		}
	}

	@Keyword
	def verifyrestfifmobileotp (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respCode == '1') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo('Appl No: ' + jsonResp.applNo)
			KeywordUtil.logInfo(jsonResp.respStatus)
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.error)
		}
	}

	@Keyword
	def verifyrestfifmsctm (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responseCode == '200') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.responMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.error)
		}
	}

	@Keyword
	def verifyrestfifschedulerjob (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (response != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responseCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responseMessaage)
		}
	}

	def verifyrestfifsms (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (response != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responseCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responseMessaage)
		}
	}

	def verifyrestfifstgtasklistCheck (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (response != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responseCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responseMessaage)
		}
	}

	@Keyword
	def verifysimpandata (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responCode == '200') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.responMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.error)
		}
	}

	def verifyrestfifstgtasklistFlag (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (response != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.responseCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responseMessaage)
		}
	}

	@Keyword
	def verifyrestfifflagotp (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responeCode == '201') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.responeCode)
			KeywordUtil.logInfo(jsonResp.responeMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.error)
		}
	}

	def verifyDocContract (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (response != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
		}
	}

	@Keyword
	def verifyDocContractGenerate (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responCode == '200') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.uuid)
			KeywordUtil.logInfo(jsonResp.responMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.error)
		}
	}

	@Keyword
	def verifyDocContractSendWA (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responeCode == '200') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.responeCode)
			KeywordUtil.logInfo(jsonResp.responeMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.error)
		}
	}

	@Keyword
	def verifyalldatamatching (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (response != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
		}
	}

	@Keyword
	def verifyaversionServlet (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (response != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
		}
	}





	//---------------------------------------------------------------------------------------------------------------------
	//atas ipan
	@Keyword
	public String randomStringMaker(int strLength) {
		String s1 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
		Random rand = new Random()
		StringBuilder sb = new StringBuilder()
		for (int j = 1; j <= strLength; j++) {
			sb.append(s1.charAt(rand.nextInt(s1.length())))
		}
		return sb
		//bawah fauzi
	}
	//---------------------------------------------------------------------------------------------------------------------

	@Keyword
	def verifyRestFifCentralizedufi (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.dataObj != null) {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.respMsg)
			KeywordUtil.logInfo(jsonResp.respCode)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.respMsg)
			KeywordUtil.logInfo("Message: " + jsonResp.respCode)
		}
	}

	@Keyword
	def verifyRestFifCentralizedufiValidasi (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respCode != null) {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo('Response Code ' + jsonResp.respCode)
			KeywordUtil.logInfo(jsonResp.respMsg)
			KeywordUtil.logInfo(jsonResp.data.messageTaksasi)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.respMsg)
			KeywordUtil.logInfo("Message: " + jsonResp.respCode)
			KeywordUtil.logInfo(jsonResp.data.messageTaksasi)
		}
	}

	@Keyword
	def verifyRestFifCentralizedufiCheckStatus (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == 'online') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.respMsg)
			KeywordUtil.logInfo(jsonResp.respCode)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.respMsg)
			KeywordUtil.logInfo("Message: " + jsonResp.respCode)
		}
	}

	@Keyword
	def verifyRestFifCentralizedufiVehicle (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respCode == "200") {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo("Message: " + jsonResp.dataObj)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifyRestFifCentralizedufiCheckPIC (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respCode == "200") {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo("Message: " + jsonResp.dataObj)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifyRestFifGc (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responeCode == '200' && jsonResp.responeMessage == 'Success') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.respMsg)
			KeywordUtil.logInfo(jsonResp.respCode)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.respMsg)
			KeywordUtil.logInfo("Message: " + jsonResp.respCode)
		}
	}

	@Keyword
	def verifyRestFifOcr (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status != '500' ) {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.respMsg)
			KeywordUtil.logInfo(jsonResp.respCode)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.respMsg)
			KeywordUtil.logInfo("Message: " + jsonResp.respCode)
		}
	}

	@Keyword
	def verifyRestFifschedsign (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respMsg != null ) {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.respStat)
			KeywordUtil.logInfo(jsonResp.respMsg)
		}
		else {
			KeywordUtil.markFailed("API Failed")
			KeywordUtil.logInfo("Message: " + jsonResp.respStat)
			KeywordUtil.logInfo("Message: " + jsonResp.respMsg)
		}
	}

	@Keyword
	def verifyRestFifSchedulergran (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.resCode == "200") {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.resCode)
			KeywordUtil.logInfo(jsonResp.resMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.resCode)
			KeywordUtil.logInfo("Message: " + jsonResp.resMessage)
		}
	}

	@Keyword
	def verifyRestFiftrackingorder (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responCode == '200' && jsonResp.responMessage == 'Data ditemukan') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.responCode)
			KeywordUtil.logInfo(jsonResp.responMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed")
			KeywordUtil.logInfo("Message: " + jsonResp.responCode)
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
		}
	}

	@Keyword
	def verifyRestFifotp (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		//		if (jsonResp.errorMessage == 'Sukses' && jsonResp.responCode == '1') {
		//			KeywordUtil.logInfo("API Pass")
		//			KeywordUtil.logInfo(jsonResp.errorMessage)
		//			KeywordUtil.logInfo('Respon Code: ' + jsonResp.responCode)
		//			KeywordUtil.logInfo('URL Red ' + jsonResp.urlRed)
		//			KeywordUtil.logInfo('UUID ' + jsonResp.uuid)
		//			KeywordUtil.logInfo('OTP ' + jsonResp.otp)
		//			KeywordUtil.logInfo('Valid Date ' + jsonResp.validDate)
		//			KeywordUtil.logInfo('Squence Max ' + jsonResp.sequenceMax)
		//		}
		//		else {
		//			KeywordUtil.markFailed("API Failed")
		//			KeywordUtil.logInfo("Message: " + jsonResp.errorMessage)
		//			KeywordUtil.logInfo("Respon Code: " + jsonResp.responCode)
		//		}
	}

	@Keyword
	def verifyRestFifredirect (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status != '400' && jsonResp.error != 'Bad Request') {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.error)
		}
	}

	@Keyword
	def verifyRestFiftasklist (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.applNo != null) {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo("Message: " + jsonResp.responseMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed")
			KeywordUtil.logInfo("Message: " + jsonResp.status)
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.message)
		}
	}

	@Keyword
	def verifyDocContractCollectionDoc (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.uuid != null && jsonResp.token != null) {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed")
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
			KeywordUtil.logInfo("Message: " + jsonResp.responCode)
		}
	}

	@Keyword
	def verifyDocContractDownloadDoc (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())

	}

	@Keyword
	def verifyAllDataMatchingRo (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.data != null) {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed")
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
			KeywordUtil.logInfo("Message: " + jsonResp.responCode)
		}
	}

	@Keyword
	def verifyalldatamatchingRo (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.data != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
		}
	}

	@Keyword
	def verifyalldatamatchingMobile (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.data != null) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
		}
	}

	@Keyword
	def getDataMstCTM (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responseCode == '200') {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
		}
	}

	@Keyword
	def getAPIRequest (RequestObject request) {
		KeywordUtil.logInfo("HEADER\n"+request.getHttpHeaderProperties()+"\n\nBODY\n"+request.getBodyContent())
	}

	@Keyword
	public void flagRo(ResponseObject response) {
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		def roGrade = jsonResp.data[0].roGrade
		if (jsonResp.data[0].flagRo == '1') {
			KeywordUtil.logInfo("Flag RO: "+jsonResp.data[0].flagRo+"\nRO\nCustomer terdeteksi RO")
			KeywordUtil.logInfo('RO Grade = '+ roGrade)
		}else if (jsonResp.data[0].flagRo == '2') {
			KeywordUtil.logInfo("Flag RO: "+jsonResp.data[0].flagRo+"\nNew Cust\nCustomer terdeteksi New")
			KeywordUtil.logInfo('RO Grade = '+ roGrade)
		}else if (jsonResp.data[0].flagRo == '3') {
			KeywordUtil.logInfo("Flag RO: "+jsonResp.data[0].flagRo+"\nAPI RO Mati\nSistem tidak dapat melakukan validasi. Proses dapat dilanjutkan")
			KeywordUtil.logInfo('RO Grade = '+ roGrade)
		}else if (jsonResp.data[0].flagRo == '5') {
			KeywordUtil.logInfo("Flag RO: "+jsonResp.data[0].flagRo+"\nAPI Cust Main No Mati, Blocker\nSistem tidak dapat melakukan validasi. Proses tidak dapat dilanjutkan.")
			KeywordUtil.logInfo('RO Grade = '+ roGrade)
		}else {
			KeywordUtil.logInfo("Flag RO: "+jsonResp.data[0].flagRo+"\nFlag RO berisi Null")
			KeywordUtil.logInfo('RO Grade = '+ roGrade)
		}
	}

	@Keyword
	public void flagDukcapil(ResponseObject response) {
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.data[0].flagDukcapil == '1') {
			KeywordUtil.logInfo("Flag Duckcapil: "+jsonResp.data[0].flagDukcapil+"\nDukcapil Found, Compare Match\nData inputan sesuai dengan Dukcapil")
		}else if (jsonResp.data[0].flagDukcapil == '2') {
			KeywordUtil.logInfo("Flag Duckcapil: "+jsonResp.data[0].flagDukcapil+"\nDukcapil Found, Compare Not Match\nData inputan tidak sesuai dengan Dukcapil")
		}else if (jsonResp.data[0].flagDukcapil == '3') {
			KeywordUtil.logInfo"Flag Duckcapil: "+jsonResp.data[0].flagDukcapil+("\nAPI Dukcapil Mati, Non Blocker\nSistem tidak dapat melakukan validasi. Proses dapat dilanjutkan\nCek Data Input")
		}else if (jsonResp.data[0].flagDukcapil == '4') {
			KeywordUtil.logInfo"Flag Duckcapil: "+jsonResp.data[0].flagDukcapil+("\nDukcapil Not Found\nData inputan tidak terdeteksi di Dukcapil")
			//			KeywordUtil.markFailed("Flag Duckcapil: "+jsonResp.data[0].flagDukcapil+"\nDukcapil Not Found\nData inputan tidak terdeteksi di Dukcapil")
		}else if (jsonResp.data[0].flagDukcapil == '5') {
			KeywordUtil.markFailed("Flag Duckcapil: "+jsonResp.data[0].flagDukcapil+"\nAPI Dukcapil Mati, Blocker\nSistem tidak dapat melakukan validasi. Proses tidak dapat dilanjutkan.")
		}else {
			KeywordUtil.logInfo("Flag Duckcapil: "+jsonResp.data[0].flagDukcapil+"\nFlag Dukcapil berisi Null")
		}
	}

	@Keyword
	public void flagPefindo(ResponseObject response) {
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())

		if (jsonResp.data[0].flagPefindo == '1') {
			KeywordUtil.logInfo("Flag Pefindo: "+jsonResp.data[0].flagPefindo+"\nPefindo Found\nTidak perlu ada notifikasi pada UI")
			if(jsonResp.data[0].pefindoScore && jsonResp.data[0].pefindoGrade == null) {
				KeywordUtil.logInfo("Pefindo Score dan Pefindo Grade berisi NULL")
			} else {
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoScore)
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoGrade)
			}
		}else if (jsonResp.data[0].flagPefindo == '2') {
			KeywordUtil.logInfo("Flag Pefindo: "+jsonResp.data[0].flagPefindo+"\nPefindo Not Found\nTidak perlu ada notifikasi pada UI")
			if(jsonResp.data[0].pefindoScore && jsonResp.data[0].pefindoGrade == null) {
				KeywordUtil.logInfo("Pefindo Score dan Pefindo Grade berisi NULL")
			} else {
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoScore)
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoGrade)
			}
		}else if (jsonResp.data[0].flagPefindo == '3') {
			KeywordUtil.logInfo("Flag Pefindo: "+jsonResp.data[0].flagPefindo+"\nApi Pefindo Mati\nSistem tidak dapat melakukan validasi. Proses dapat dilanjutkan")
			if(jsonResp.data[0].pefindoScore && jsonResp.data[0].pefindoGrade == null) {
				KeywordUtil.logInfo("Pefindo Score dan Pefindo Grade berisi NULL")
			} else {
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoScore)
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoGrade)
			}
		}else if (jsonResp.data[0].flagPefindo == '4') {
			KeywordUtil.logInfo("Flag Pefindo: "+jsonResp.data[0].flagPefindo+"\nBU tidak di setup Pefindo\nTidak perlu ada notifikasi pada UI")
			if(jsonResp.data[0].pefindoScore && jsonResp.data[0].pefindoGrade == null) {
				KeywordUtil.logInfo("Pefindo Score dan Pefindo Grade berisi NULL")
			} else {
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoScore)
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoGrade)
			}
		}else if (jsonResp.data[0].flagPefindo == '5') {
			KeywordUtil.logInfo("Flag Pefindo: "+jsonResp.data[0].flagPefindo+"\nAPI Pefindo Mati, Blocker\nSistem tidak dapat melakukan validasi. Proses tidak dapat dilanjutkan.")
			if(jsonResp.data[0].pefindoScore && jsonResp.data[0].pefindoGrade == null) {
				KeywordUtil.logInfo("Pefindo Score dan Pefindo Grade berisi NULL")
			} else {
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoScore)
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoGrade)
			}
		}else {
			KeywordUtil.logInfo("Flag Pefindo: "+jsonResp.data[0].flagPefindo+"\nFlag Pefindo berisi Null")
			if(jsonResp.data[0].pefindoScore && jsonResp.data[0].pefindoGrade == null) {
				KeywordUtil.logInfo("Pefindo Score dan Pefindo Grade berisi NULL")
			} else {
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoScore)
				KeywordUtil.logInfo("Pefindo Score = "+jsonResp.data[0].pefindoGrade)
			}
		}
	}

	@Keyword
	public void flagCovadex(ResponseObject response) {
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.data[0].flagCovadex == '1') {
			KeywordUtil.logInfo("Flag Covadex: "+jsonResp.data[0].flagCovadex+"\nCovadex Found\nTidak perlu ada notifikasi terkait status Covadex pada UI")
		}else if (jsonResp.data[0].flagCovadex == '2') {
			KeywordUtil.logInfo("Flag Covadex: "+jsonResp.data[0].flagCovadex+"\nCovadex Not Found\nTidak perlu ada notifikasi pada UI")
		}else if (jsonResp.data[0].flagCovadex == '3') {
			KeywordUtil.logInfo("Flag Covadex: "+jsonResp.data[0].flagCovadex+"\nApi Covadex Mati\nSistem tidak dapat melakukan validasi. Proses dapat dilanjutkan")
		}else if (jsonResp.data[0].flagCovadex == '4') {
			KeywordUtil.logInfo("Flag Covadex: "+jsonResp.data[0].flagCovadex+"\nBU tidak di setup Covadex\nTidak perlu ada notifikasi pada UI")
		}else if (jsonResp.data[0].flagCovadex == '5') {
			KeywordUtil.logInfo("Flag Covadex: "+jsonResp.data[0].flagCovadex+"\nAPI Covadex Mati, Blocker\nSistem tidak dapat melakukan validasi. Proses tidak dapat dilanjutkan.")
		}else {
			KeywordUtil.logInfo("Flag Covadex: "+jsonResp.data[0].flagCovadex+"\nFlag Covadex berisi Null")
		}
	}

	@Keyword
	public void flagCori(ResponseObject response) {
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		def coriGrade = jsonResp.data[0].coriGrade
		if (jsonResp.data[0].flagCori == '1') {
			KeywordUtil.logInfo("Flag Cori: "+jsonResp.data[0].flagCori+"\nCori Found (Good Loyal, Good, Medium, Bad)\nTidak perlu ada notifikasi terkait CORI pada UI")
			KeywordUtil.logInfo("Cori Grade: "+coriGrade)
		}else if (jsonResp.data[0].flagCori == '2') {
			KeywordUtil.logInfo("Flag Cori: "+jsonResp.data[0].flagCori+"\nCori Not Found\nTidak perlu ada notifikasi pada UI")
			KeywordUtil.logInfo("Cori Grade: "+coriGrade)
		}else if (jsonResp.data[0].flagCori == '3') {
			KeywordUtil.logInfo("Flag Cori: "+jsonResp.data[0].flagCori+"\nApi Cori Mati\nSistem tidak dapat melakukan validasi. Proses dapat dilanjutkan")
			KeywordUtil.logInfo("Cori Grade: "+coriGrade)
		}else if (jsonResp.data[0].flagCori == '4') {
			KeywordUtil.logInfo("Flag Cori: "+jsonResp.data[0].flagCori+"\nBU tidak di setup Cori\nTidak perlu ada notifikasi pada UI")
			KeywordUtil.logInfo("Cori Grade: "+coriGrade)
		}else if (jsonResp.data[0].flagCori == '5') {
			KeywordUtil.logInfo("Flag Cori: "+jsonResp.data[0].flagCori+"\nAPI CORI Mati, Blocker, Blocker\nSistem tidak dapat melakukan validasi. Proses tidak dapat dilanjutkan.")
			KeywordUtil.logInfo("Cori Grade: "+coriGrade)
		}else {
			KeywordUtil.logInfo("Flag Cori: "+jsonResp.data[0].flagCori+"\nFlag Cori berisi Null")
			KeywordUtil.logInfo("Cori Grade: "+coriGrade)
		}
	}

	@Keyword
	public void flagFgc(ResponseObject response) {
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		def statusCustFgc = jsonResp.data[0].statusCustFgc
		def cardNoFgc = jsonResp.data[0].cardNoFgc
		def custNoFgc = jsonResp.data[0].custNoFgc
		if (jsonResp.data[0].flagFGC == '1') {
			KeywordUtil.logInfo("Flag FGC: "+jsonResp.data[0].flagFgc+"\nFGC Found (New, Active, Inactive, Expire)\nCustomer merupakan member FGC (New, Active, Inactive, Expired)")
			KeywordUtil.logInfo("Status Cust FGC "+statusCustFgc)
			KeywordUtil.logInfo("Card No FGC "+cardNoFgc)
			KeywordUtil.logInfo("Cust No FGC "+custNoFgc)
		}else if (jsonResp.data[0].flagFGC == '2') {
			KeywordUtil.logInfo("Flag FGC: "+jsonResp.data[0].flagFgc+"\nFGC Not Found\nTidak perlu ada notifikasi jika tidak terdeteksi FGC")
			KeywordUtil.logInfo("Status Cust FGC "+statusCustFgc)
			KeywordUtil.logInfo("Card No FGC "+cardNoFgc)
			KeywordUtil.logInfo("Cust No FGC "+custNoFgc)
		}else if (jsonResp.data[0].flagFGC == '3') {
			KeywordUtil.logInfo("Flag FGC: "+jsonResp.data[0].flagFgc+"\nApi FGC Mati\nSistem tidak dapat melakukan validasi. Proses dapat dilanjutkan")
			KeywordUtil.logInfo("Status Cust FGC "+statusCustFgc)
			KeywordUtil.logInfo("Card No FGC "+cardNoFgc)
			KeywordUtil.logInfo("Cust No FGC "+custNoFgc)
		}else if (jsonResp.data[0].flagFGC == '4') {
			KeywordUtil.logInfo("Flag FGC: "+jsonResp.data[0].flagFgc+"\nBU tidak di setup FGC\nTidak perlu ada notifikasi pada UI")
			KeywordUtil.logInfo("Status Cust FGC "+statusCustFgc)
			KeywordUtil.logInfo("Card No FGC "+cardNoFgc)
			KeywordUtil.logInfo("Cust No FGC "+custNoFgc)
		}else if (jsonResp.data[0].flagFGC == '5') {
			KeywordUtil.logInfo("Flag FGC: "+jsonResp.data[0].flagFgc+"\nAPI FGC Mati, Blocker, Blocker\nSistem tidak dapat melakukan validasi. Proses tidak dapat dilanjutkan.")
			KeywordUtil.logInfo("Status Cust FGC "+statusCustFgc)
			KeywordUtil.logInfo("Card No FGC "+cardNoFgc)
			KeywordUtil.logInfo("Cust No FGC "+custNoFgc)
		}else {
			KeywordUtil.logInfo("Flag FGC: "+jsonResp.data[0].flagFgc+"\nFlag FGC berisi Null")
			KeywordUtil.logInfo("Status Cust FGC "+statusCustFgc)
			KeywordUtil.logInfo("Card No FGC "+cardNoFgc)
			KeywordUtil.logInfo("Cust No FGC "+custNoFgc)
		}
	}

	@Keyword
	public void flagBlacklist(ResponseObject response) {
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.data[0].flagBlacklist == '1') {
			KeywordUtil.logInfo("Flag Blacklist: "+jsonResp.data[0].flagBlacklist+"\nBlacklist Found\nCustomer terdeteksi Blacklist")
		}else if (jsonResp.data[0].flagBlacklist == '2') {
			KeywordUtil.logInfo("Flag Blacklist: "+jsonResp.data[0].flagBlacklist+"\nBlacklist Not Found\nTidak perlu ada notifikasi jika tidak terdeteksi Blacklist")
		}else if (jsonResp.data[0].flagBlacklist == '3') {
			KeywordUtil.logInfo("Flag Blacklist: "+jsonResp.data[0].flagBlacklist+"\nApi Blacklist Mati\nTidak perlu ada notifikasi pada UI")
		}else if (jsonResp.data[0].flagBlacklist == '4') {
			KeywordUtil.logInfo("Flag Blacklist: "+jsonResp.data[0].flagBlacklist+"\nBU tidak di setup Blacklist\nTidak perlu ada notifikasi pada UI")
		}else if (jsonResp.data[0].flagBlacklist == '5') {
			KeywordUtil.logInfo("Flag Blacklist: "+jsonResp.data[0].flagBlacklist+"\nAPI Blacklist Mati, Blocker\nSistem tidak dapat melakukan validasi. Proses tidak dapat dilanjutkan.")
		}else {
			KeywordUtil.logInfo("Flag Blacklist: "+jsonResp.data[0].flagBlacklist+"\nFlag Blacklist berisi Null")
		}
	}

	@Keyword
	public void flagRelaksasi(ResponseObject response) {
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.data[0].flagRelaksasi == '1') {
			KeywordUtil.logInfo("Flag Relaksasi: "+jsonResp.data[0].flagRelaksasi+"\nRelaksasi Found\nTidak perlu ada notifikasi jika terkait Relaksasi")
		}else if (jsonResp.data[0].flagRelaksasi == '2') {
			KeywordUtil.logInfo("Flag Relaksasi: "+jsonResp.data[0].flagRelaksasi+"\nRelaksasi Not Found\nTidak perlu ada notifikasi pada UI")
		}else if (jsonResp.data[0].flagRelaksasi == '3') {
			KeywordUtil.logInfo("Flag Relaksasi: "+jsonResp.data[0].flagRelaksasi+"\nApi Relaksasi Mati\nSistem tidak dapat melakukan validasi. Proses dapat dilanjutkan")
		}else if (jsonResp.data[0].flagRelaksasi == '4') {
			KeywordUtil.logInfo("Flag Relaksasi: "+jsonResp.data[0].flagRelaksasi+"\nBU tidak di setup Relaksasi\nTidak perlu ada notifikasi pada UI")
		}else if (jsonResp.data[0].flagRelaksasi == '5') {
			KeywordUtil.logInfo("Flag Relaksasi: "+jsonResp.data[0].flagRelaksasi+"\nAPI Relaksasi Mati, Blocker\nSistem tidak dapat melakukan validasi. Proses tidak dapat dilanjutkan.")
		}else {
			KeywordUtil.logInfo("Flag Relaksasi: "+jsonResp.data[0].flagRelaksasi+"\nFlag Relaksasi berisi Null")
		}
	}

	@Keyword
	def verifyShortLink (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responCode == 200) {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
		}
	}


	@Keyword
	def verifyrestfifcommon (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respCode == '00') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.respMsg)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.respMsg)
		}
	}

	@Keyword
	def verifyrestfifmstbranchdatafound (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responMessage == 'Data ditemukan') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.responMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
		}
	}

	@Keyword
	def verifyrestfifmstbranchdatanotfound (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responMessage == 'Data tidak ditemukan') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.responMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
		}
	}

	@Keyword
	def verifyrestfifmstbranchdatamandatory (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responMessage == 'Parameter is mandatory  bussUnit/branchId/platform ') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.responMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.responMessage)
		}
	}

	@Keyword
	def verifyrestfifbranchdata (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == 'SUCCESS') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.message)
		}
	}

	@Keyword
	def verifyAstraPayDataFound (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.message == 'Data Found') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.message)
		}
	}

	@Keyword
	def verifyAstraPayDataNotFound (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.message == 'Data Not Found') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.message)
		}
	}

	@Keyword
	def verifyAstraPayReqIdMandatory (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.message == 'reqId Is Mandatory') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.message)
		}
	}

	@Keyword
	def verifyAstraPayMobiPhoneMandatory (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.message == 'mobilePhone/contractNo Is Mandatory') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.message)
		}
	}

	@Keyword
	def verifyAstraPayCreateByMandatory (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.message == 'createBy is Mandatory') {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
			KeywordUtil.logInfo("Message: " + jsonResp.message)
		}
	}

	@Keyword
	def LivenessScore (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.code == "200") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
		}
	}

	@Keyword
	def verifyRestFIFDocPPKJF (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respCode == "200") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 500")
		}
	}

	@Keyword
	def verifyrestfifgetrecord (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respCode == "00") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifyLivenessLicense (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		WS.verifyResponseStatusCode(response, 200)
		KeywordUtil.logInfo("Message: " + jsonResp.respMessage)
	}


	@Keyword
	def verifyScoreFrFIFAPPS (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.code == "200") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifyScoreFrFIFCORE (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respCode == "200") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifyrestfiflivecleansched (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.respCode == "02") {
			KeywordUtil.logInfo("API Pass")
		}else if(jsonResp.respCode == "01")
			KeywordUtil.logInfo("API Pass") {
			}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedGRAN (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.resCode == "200") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedSMSContract (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.message == "Success") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedBussType (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedCategories (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedKoorSurveyor (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedMapIntercoy (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedMstBranch (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedMstSurveyor (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedObjCode (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedObjGroup (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedPgcDtl (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedPgcHdr (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedPgcSupplier (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}else if(jsonResp.status == "IN_PROGRESS") {
			KeywordUtil.logInfo("API Pass")

		}else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}


	@Keyword
	def verifySchedBussUnitPenalties (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifyNoSinNoBlocker (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.data.result == "NON_BLOCKER") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifyNoSinBlocker (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.data.result == "BLOCKER") {
			KeywordUtil.logInfo("API Pass")
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def DataFailToSuccess (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSlurper = new JsonSlurper()
		def jsonResp = jsonSlurper.parseText(response.getResponseText())
		KeywordUtil.logInfo("Berikut Respon Message : " + jsonResp.respMessage)
		if (jsonResp.respMessage == "Scheduler Finish") {
			KeywordUtil.logInfo("API Pass Berhasil")
		}else if (jsonResp.respMessage == "Tidak ada data yang diproses") {
			KeywordUtil.logInfo("API Pass Berhasil")
		}
		else {
			KeywordUtil.markFailed("API Failed")
		}
	}

	@Keyword
	def verifyMstPurposeBank (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSlurper = new JsonSlurper()
		def jsonResp = jsonSlurper.parseText(response.getResponseText())
		KeywordUtil.logInfo("Berikut Respon Message : " + jsonResp.respMessage)
		if (jsonResp.status == "SUCCESS") {
			KeywordUtil.logInfo("API Pass Berhasil")
		}
		else {
			KeywordUtil.markFailed("API Failed")
		}
	}

	@Keyword
	def verifyPilotingBUSetup (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.responseCode == "200") {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.responseMessage)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedullerSyncDataBJJToStagingDAF (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.resultMessage != null) {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}

	@Keyword
	def verifySchedullerSyncDataBJJToStagingDAFNegative (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.resultMessage != null) {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)


		}
		else {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
	}

	@Keyword
	def verifySchedullerSendDataStagingDAFToAP (ResponseObject response){
		KeywordUtil.logInfo("HEADER\n"+response.getHeaderFields()+"\n\nBODY\n"+response.getResponseBodyContent())
		JsonSlurper jsonSluper = new JsonSlurper()
		def jsonResp = jsonSluper.parseText(response.getResponseText())
		if (jsonResp.code == "SUCCESS") {
			KeywordUtil.logInfo("API Pass")
			KeywordUtil.logInfo(jsonResp.message)
		}
		else {
			KeywordUtil.markFailed("API Failed 400")
			KeywordUtil.logInfo("Message: " + jsonResp.error)
			KeywordUtil.logInfo("Message: " + jsonResp.path)
		}
	}
}