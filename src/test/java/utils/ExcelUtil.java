package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtil {

    public static List<String> getProducts() {

        List<String> products = new ArrayList<>();

        try {

            FileInputStream fis =
                    new FileInputStream("testdata/SearchData.xlsx");

            Workbook workbook = new XSSFWorkbook(fis);

            Sheet sheet = workbook.getSheetAt(0);

            for(int i=1; i<=sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                products.add(
                        row.getCell(0).getStringCellValue()
                );
            }

            workbook.close();

        }
        catch(Exception e){

            e.printStackTrace();
        }

        return products;
    }
}