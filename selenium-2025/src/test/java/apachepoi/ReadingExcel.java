package apachepoi;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcel {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		String projectpath=System.getProperty("user.dir");
		String excelFilePath=projectpath+"\\excel\\testdata1.xlsx";
		
		FileInputStream fl=new FileInputStream(excelFilePath);
		XSSFWorkbook wk = new XSSFWorkbook();
		XSSFSheet sheet = wk.getSheet("Sheet1");
		//int rowcnt=sheet.getPhysicalNumberOfRows();
		String celldata =sheet.getRow(0).getCell(0).getStringCellValue();	
		System.out.println(celldata);
			
	}

}
