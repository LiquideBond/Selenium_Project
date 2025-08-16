package selenium_basics;


import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class ExcelRead {

	public int getRFQCount() {


		String file = System.getProperty("user.dir") + "\\src\\main\\resources\\files\\rfq.xlsx";
		Fillo fillo = new Fillo();
		Connection con = null;
		 Set<String> set = new HashSet<String>();
		try {
			 con=fillo.getConnection(file);
			 String query = "select * from Worksheet " ;
			 Recordset rec=con.executeQuery(query);
			 while(rec.next()) {
				 
				 System.out.println(rec.getField("RFQ Number"));
				
				 set.add(rec.getField("RFQ Number"));
			 }
			
		} catch (FilloException e) {
			
			e.printStackTrace();
		}
		int rfqCount = set.size();
		System.out.println(rfqCount);
		return rfqCount;
	}


	public int getQuoteTViewCount() {


		String file = System.getProperty("user.dir") + "\\src\\main\\resources\\files\\Quotations.xlsx";
		Fillo fillo = new Fillo();
		Connection con = null;
		Set<String> set = new HashSet<String>();
		try {
			con=fillo.getConnection(file);
			String query = "select * from Worksheet " ;
			Recordset rec=con.executeQuery(query);
			while(rec.next()) {

				System.out.println(rec.getField("Quote Number"));

				set.add(rec.getField("Quote Number"));
			}

		} catch (FilloException e) {

			e.printStackTrace();
		}
		int quoteTViewCount = set.size();
		System.out.println(quoteTViewCount);
		return quoteTViewCount;

	}

	public int getQuoteCountNew() {
		String inputFile = System.getProperty("user.dir") + "\\src\\main\\resources\\files\\Orders.xlsx";
		String outputFile = System.getProperty("user.dir") + "\\src\\main\\resources\\files\\UniqueQuotes.xlsx";

		Fillo fillo = new Fillo();
		Connection con = null;
		Set<String> set = new HashSet<String>();

		try {
			con = fillo.getConnection(inputFile);
			String query = "select * from Worksheet";
			Recordset rec = con.executeQuery(query);

			while (rec.next()) {
				String quoteNum = rec.getField("Quote Number");
				System.out.println(quoteNum);
				set.add(quoteNum);
			}

			rec.close();
			con.close();

			// Write unique order numbers to a new Excel file
			Workbook workbook = new XSSFWorkbook();
			Sheet sheet = workbook.createSheet("Unique Quotes");
			int rowNum = 0;
			for (String order : set) {
				Row row = sheet.createRow(rowNum++);
				Cell cell = row.createCell(0);
				cell.setCellValue(order);
			}

			FileOutputStream out = new FileOutputStream(outputFile);
			workbook.write(out);
			out.close();
			workbook.close();

			System.out.println("Data written to " + outputFile);

		} catch (FilloException | IOException e) {
			e.printStackTrace();
		}

		int QuotesCount = set.size();
		System.out.println("Unique Order Count: " + QuotesCount);
		return QuotesCount;
	}

	public int getOrdersCount() {


		String file = System.getProperty("user.dir") + "\\src\\main\\resources\\files\\Orders.xlsx";
		Fillo fillo = new Fillo();
		Connection con = null;
		Set<String> set = new HashSet<String>();
		try {
			con=fillo.getConnection(file);
			String query = "select * from Worksheet " ;
			Recordset rec=con.executeQuery(query);
			while(rec.next()) {

				System.out.println(rec.getField("Order Number"));

				set.add(rec.getField("Order Number"));
			}

		} catch (FilloException e) {

			e.printStackTrace();
		}
		int OrdersCount = set.size();
		System.out.println(OrdersCount);
		return OrdersCount;

	}

	public int getOrdersCountNew() {
		String inputFile = System.getProperty("user.dir") + "\\src\\main\\resources\\files\\Orders.xlsx";
		String outputFile = System.getProperty("user.dir") + "\\src\\main\\resources\\files\\UniqueOrders.xlsx";

		Fillo fillo = new Fillo();
		Connection con = null;
		Set<String> set = new HashSet<String>();

		try {
			con = fillo.getConnection(inputFile);
			String query = "select * from Worksheet";
			Recordset rec = con.executeQuery(query);

			while (rec.next()) {
				String orderNum = rec.getField("Order Number");
				System.out.println(orderNum);
				set.add(orderNum);
			}

			rec.close();
			con.close();

			// Write unique order numbers to a new Excel file
			Workbook workbook = new XSSFWorkbook();
			Sheet sheet = workbook.createSheet("Unique Orders");
			int rowNum = 0;
			for (String order : set) {
				Row row = sheet.createRow(rowNum++);
				Cell cell = row.createCell(0);
				cell.setCellValue(order);
			}

			FileOutputStream out = new FileOutputStream(outputFile);
			workbook.write(out);
			out.close();
			workbook.close();

			System.out.println("Data written to " + outputFile);

		} catch (FilloException | IOException e) {
			e.printStackTrace();
		}

		int OrdersCount = set.size();
		System.out.println("Unique Order Count: " + OrdersCount);
		return OrdersCount;
	}
}

