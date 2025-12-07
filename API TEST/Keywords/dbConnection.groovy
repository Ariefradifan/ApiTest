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
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

import java.sql.Connection
import java.sql.DriverManager
import java.sql.ResultSet
import java.sql.Statement
import java.sql.PreparedStatement
import java.sql.Driver
import oracle.jdbc.driver.OracleDriver
import java.sql.*

import oracle.jdbc.*

public class DBConnectionTest {

	private static OracleConnection connection = null;

	@Keyword
	def ConnectDB(String host, String port, String sid, String username, String password) {
		String conn = "jdbc:oracle:thin:@" + host + ":" + port + ":" + sid
		if (connection != null && !connection.isClosed()) {
			connection.close()
		}
		connection = DriverManager.getConnection(conn, username, password)
		return connection
	}

	@Keyword
	def executeQuery(String queryString) {
		Statement stm = connection.createStatement()
		ResultSet resultSet = stm.executeQuery(queryString)
		ResultSetMetaData metadata = resultSet.getMetaData()
		int columnCount = metadata.getColumnCount()
		List<List<String>> rowList = new LinkedList<List<String>>()
		while (resultSet.next()) {
			List<String> row = new LinkedList<>()
			for(int i = 1; i <=columnCount; i++) {
				Object value = resultSet.getObject(i)
				row.add(value)
			}
			rowList.add(row)
		}
		for(List<String> row: rowList) {
			for(String data: row) {
				System.out.print(data + " ")
			}
			System.out.println()
		}
		return rowList
	}

	@Keyword
	def updateQuery(String queryString) {
		Statement stm = connection.createStatement()
		stm.executeQuery(queryString)
	}

	@Keyword
	public static List<Map<String, Object>> executeQueryAndReturnResult(String query) {
		List<Map<String, Object>> results = new ArrayList<>()
		Statement statement = null
		ResultSet resultSet = null

		try {
			if (connection != null && !connection.isClosed()) {
				statement = connection.createStatement()
				resultSet = statement.executeQuery(query)
				def metaData = resultSet.getMetaData()
				int columnCount = metaData.getColumnCount()

				while (resultSet.next()) {
					Map<String, Object> row = new HashMap<>()
					for (int i = 1; i <= columnCount; i++) {
						row.put(metaData.getColumnName(i), resultSet.getObject(i))
					}
					results.add(row)
				}
			}
		} catch (SQLException e) {
			e.printStackTrace()
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close()
				}
				if (statement != null) {
					statement.close()
				}
			} catch (SQLException e) {
				e.printStackTrace()
			}
		}
		return results
	}
}
