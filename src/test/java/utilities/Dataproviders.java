package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class Dataproviders {

    @DataProvider(name = "LoginData")
    public static Object[][] getLoginData() throws IOException {
        String filePath = "./testdata/userdata.xlsx";
        String sheetName = "Sheet1";

        ExcelUtility.setExcelFile(filePath, sheetName);

        int rowCount = ExcelUtility.getRowCount();
        int colCount = ExcelUtility.getCellCount(0);

        Object[][] data = new Object[rowCount - 1][colCount]; // Skip header row

        for (int i = 1; i < rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = ExcelUtility.getCellData(i, j);
            }
        }

        ExcelUtility.closeWorkbook();
        return data;
    }
}
