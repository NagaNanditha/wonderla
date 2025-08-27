package generic_Utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	
		public String readDataFromExcelFileInString(String sheetname,int rownum,int cellno ) throws EncryptedDocumentException, IOException {
			
				FileInputStream fis=new FileInputStream("./src/test/resources/PaymentDetails.xlsx");
				Workbook workbook = WorkbookFactory.create(fis);
				String data=workbook.getSheet(sheetname).getRow(rownum).getCell(cellno).getStringCellValue();
				return data;
		
		}

        public double readDataFromExcelFileInNumber(String sheetname,int rownum,int cellno ) throws EncryptedDocumentException, IOException {
		
			FileInputStream fis=new FileInputStream("./src/test/resources/PaymentDetails.xlsx");
			Workbook workbook = WorkbookFactory.create(fis);
			double data=workbook.getSheet(sheetname).getRow(rownum).getCell(cellno).getNumericCellValue();
			return data;
	
	    }
        
        public long readDataFromExcelFileForPhoneNo(String sheetname,int rownum,int cellno ) throws EncryptedDocumentException, IOException {
    		
			FileInputStream fis=new FileInputStream("./src/test/resources/PaymentDetails.xlsx");
			Workbook workbook = WorkbookFactory.create(fis);
			long data=(long) workbook.getSheet(sheetname).getRow(rownum).getCell(cellno).getNumericCellValue();
			return data;
	
	    }

}
