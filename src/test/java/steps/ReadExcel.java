package steps;


import io.cucumber.java.sl.Ce;
import org.apache.poi.ss.formula.atp.Switch;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ReadExcel {
    public static void main(String[] args) throws IOException {
        FileInputStream file = new FileInputStream("/Users/sowjanya/Downloads/Read Excel.xlsx");
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheetAt(0);
        int rows = sheet.getPhysicalNumberOfRows();
        System.out.println(sheet.getPhysicalNumberOfRows());
        System.out.println(sheet.getRow(0).getCell(0) + " " +  sheet.getRow(0).getCell(1));
        for (int i = 1 ; i < rows ; i++) {
            Row row = sheet.getRow(i);
            if(row != null) {
                int cells = row.getLastCellNum();
                for (int j = 0 ; j < cells ; j++) {
                    Cell cell = sheet.getRow(i).getCell(j);
                    switch (cell.getCellType()) {
                        case STRING :
                            System.out.print(cell.getStringCellValue() + " ");
                            break;
                        case NUMERIC:
                            System.out.println(cell.getNumericCellValue()+ " ");
                            break;
                        case BOOLEAN:
                            System.out.println(cell.getBooleanCellValue()+ " ");
                            break;
                        case BLANK:
                            System.out.println("Blank valuwe"+ " ");
                            break;
                        default:
                            System.out.println("Cell[" + i + "," + j + "] = [UNKNOWN TYPE]");
                            break;
                    }
                    //System.out.print(sheet.getRow(i).getCell(j) + " ");
                }
                System.out.println();
            }
        }
       // FileOutputStream fileOutputStream = new FileOutputStream("/Users/sowjanya/Downloads/Read Excel.xlsx");
//        String st1 = "testwr1";
//        String str2 = "sdkfns";
//        Workbook workbook1 = new XSSFWorkbook();
//        Sheet sheet1 = workbook1.createSheet();
//        String[][] data = {
//                {"ID", "Name", "Role"},
//                {"1", "Sowjanya", "Quality Engineer"},
//                {"2", "John", "Developer"},
//                {"3", "Alice", "Tester"}
//        };
//        for (int i = 0 ; i < data.length ; i++) {
//            Row row = sheet1.createRow(i);
//            for (int j = 0 ; j < data[i].length; j++) {
//                Cell cell1 =  row.createCell(j);
//                cell1.setCellValue(data[i][j]);
//            }
//            try{
//                FileOutputStream f = new FileOutputStream("/Users/sowjanya/Downloads/Read Excel1.xlsx");
//                workbook1.write(f);
//
//            } catch (FileNotFoundException e) {
//                throw new RuntimeException(e);
//            }
//        }
        readExcel();
        writeExcel();
        workbook.close();;
        file.close();

    }

    public static void readExcel() {
        try (FileInputStream file = new FileInputStream("/Users/sowjanya/Downloads/Read Excel.xlsx")) {
            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet =  workbook.getSheetAt(0);
            int rows = sheet.getPhysicalNumberOfRows();
            for (int i = 0 ; i < rows ; i++) {
                Row row = sheet.getRow(i) ;
                while (row != null) {
                    int column = row.getLastCellNum();
                    for (int j = 0 ; j < column ; j++) {
                        Cell cell = row.getCell(j);
                        switch (cell.getCellType()) {
                            case STRING :
                                System.out.println(cell.getStringCellValue());
                                break;
                            case NUMERIC:
                                System.out.println(cell.getNumericCellValue());
                                break;
                            case BOOLEAN:
                                System.out.println(cell.getBooleanCellValue());
                                break;
                            case BLANK:
                                System.out.println("Blank value");
                                break;
                            default:
                                System.out.println("Invalid cell type");
                                break;
                        }
                        //System.out.println(row.getCell(j));
                    }

                }
                //int columns = sheet.getRow(i).getLastCellNum();
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static void writeExcel() throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet();
        String[][] data = {
                {"ID", "NAme"},
                {"1", "Sowjanya"},
                {"2", "Shashika"}
        };
        for (int i = 0 ; i < data.length ; i++) {
            Row row = sheet.createRow(i);
            for (int j = 0 ; j < data[i].length ; j++) {
                Cell cell = row.createCell(j);
                cell.setCellValue(data[i][j]);
            }
        }
        FileOutputStream f = new FileOutputStream("/Users/sowjanya/Downloads/Read Excel1.xlsx");
        workbook.write(f);
        workbook.close();
        f.close();
    }
}
