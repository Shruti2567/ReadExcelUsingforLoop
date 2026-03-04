package com.wd.uploadExcel.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import com.wd.uploadExcel.dto.Account;

public class ExcelUploadService {

    private static final String EXCEL_TYPE =
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";

    private static final String SHEET_NAME = "account";

    /**
     * Validate if uploaded file is Excel format
     */
    public static boolean hasExcelFormat(MultipartFile file) {
        return EXCEL_TYPE.equals(file.getContentType());
    }

    /**
     * Convert Excel data into List<Account>
     */
    public static List<Account> getAccountDataFromExcel(InputStream inputStream) {

        List<Account> accounts = new ArrayList<>();

        try (XSSFWorkbook workbook = new XSSFWorkbook(inputStream)) {

            XSSFSheet sheet = workbook.getSheet(SHEET_NAME);

            if (sheet == null) {
                throw new RuntimeException("Sheet 'account' not found in Excel file");
            }

            int rowIndex = 0;

            for (Row row : sheet) {

                // Skip header row
                if (rowIndex == 0) {
                    rowIndex++;
                    continue;
                }

                Account account = new Account();
                Iterator<Cell> cellIterator = row.iterator();
                int cellIndex = 0;

                while (cellIterator.hasNext()) {

                    Cell cell = cellIterator.next();

                    switch (cellIndex) {

                        case 0:
                            if (cell.getCellType() == CellType.NUMERIC) {
                                account.setAccountId((int) cell.getNumericCellValue());
                            }
                            break;

                        case 1:
                            account.setAccountName(getCellValueAsString(cell));
                            break;

                        case 2:
                            account.setAccountStatus(getCellValueAsString(cell));
                            break;

                        case 3:
                            if (cell.getCellType() == CellType.NUMERIC) {
                                account.setServiceTime((int) cell.getNumericCellValue());
                            }
                            break;

                        case 4:
                            if (cell.getCellType() == CellType.NUMERIC) {
                                account.setMinServiceTime((int) cell.getNumericCellValue());
                            }
                            break;

                        case 5:
                            if (cell.getCellType() == CellType.NUMERIC) {
                                account.setVisitFrequency((int) cell.getNumericCellValue());
                            }
                            break;

                        default:
                            break;
                    }

                    cellIndex++;
                }

                accounts.add(account);
            }

        } catch (IOException e) {
            throw new RuntimeException("Error reading Excel file: " + e.getMessage());
        }

        return accounts;
    }

    /**
     * Convert Cell value safely to String
     */
    private static String getCellValueAsString(Cell cell) {

        if (cell == null) return "";

        switch (cell.getCellType()) {

            case STRING:
                return cell.getStringCellValue();

            case NUMERIC:
                return String.valueOf(cell.getNumericCellValue());

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            default:
                return "";
        }
    }
    
    
    public static void readExcel(InputStream inputStream) {
    	 try {
			XSSFWorkbook workbook = new XSSFWorkbook(inputStream) ;
			
			XSSFSheet sheet = workbook.getSheetAt(0) ;
			
			//using for loop
			int rows=sheet.getLastRowNum() ;
			int cols=sheet.getRow(1).getLastCellNum() ;
			for(int r=0 ; r<=rows ;r++) {
				XSSFRow row =sheet.getRow(r) ;
				for(int c=0; c<cols;c++ ) {
					XSSFCell cell =row.getCell(c) ;
					 switch(cell.getCellType()) {
					 case NUMERIC : System.out.println(cell.getNumericCellValue()); break;
					 case STRING : System.out.println(cell.getStringCellValue()); break ;
					 case BOOLEAN : System.out.println(cell.getBooleanCellValue()); break ;
					default:
						break; 
					 }
				}
				System.out.println();
			}
			workbook.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
    }
    
    public  void giveColorToExcelSheet() {
    	XSSFWorkbook workbook = new XSSFWorkbook() ;
    	
    	XSSFSheet sheet = workbook.createSheet("Sheet1") ;
    	
    	XSSFRow row=sheet.createRow(1) ;
    	//Appling setting backgroun color
    	XSSFCellStyle cellStyle= workbook.createCellStyle() ;
    	cellStyle.setFillBackgroundColor(IndexedColors.GREEN.getIndex());
    	cellStyle.setFillPattern(FillPatternType.BIG_SPOTS);
    	
    	
    	XSSFCell cell=row.createCell(1) ;
    		
    	cell.setCellValue("Welcome");
    	cell.setCellStyle(cellStyle);
    	
    	//setting foreground color
    	cellStyle= workbook.createCellStyle() ;
    	cellStyle.setFillForegroundColor(IndexedColors.RED.getIndex());
    	cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
    	
    	cell=row.createCell(2) ;
    	cell.setCellValue("Geocoordiantes");
    	cell.setCellStyle(cellStyle);
    	
    	try {
			FileOutputStream fileOutputStream= new FileOutputStream("D:\\Project workspace\\demo.xlsx") ;
			workbook.write(fileOutputStream);
			workbook.close();
			fileOutputStream.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
    }

}
