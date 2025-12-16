package com.vision.configuration;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.BuiltinFormats;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.vision.util.ExcelExportUtil;
import com.vision.util.ValidationUtil;

public class ExcelExample {
	public static int CELL_STYLE_DETAILS_DATA_COL = 5;
    public static void main(String[] args) {
        // Create a new workbook
    	
        Workbook workbook = new XSSFWorkbook();
        // Create a sheet in the workbook
        Sheet sheet = workbook.createSheet("Sheet1");
        Map<Integer, XSSFCellStyle> styles = ExcelExportUtil.createStyles(workbook,"");

        DataFormat dataFormat = workbook.createDataFormat();
        Row row = sheet.createRow(0);
        Cell cell = row.createCell(0);
        cell.setCellStyle(styles.get(CELL_STYLE_DETAILS_DATA_COL));
        int unitPrecision = 5;
        String numericValue = "29877500.000";
        // Set the numeric value with 5 precision
        
        StringBuilder pattern = new StringBuilder("#,##0.");
		for (int i = 0; i < unitPrecision; i++) {
			pattern.append("0");
		}
		cell.setCellType(Cell.CELL_TYPE_NUMERIC);
		double val = Double.parseDouble(numericValue.replaceAll(",", ""));
        DecimalFormat formatter = new DecimalFormat(pattern.toString());
        numericValue = formatter.format(val);
        //cell.getCellStyle().setDataFormat(dataFormat.getFormat(numericValue));
        
        cell.setCellValue(numericValue);

        // Save the workbook to a file
        try (FileOutputStream fileOut = new FileOutputStream("D:\\app\\workbook.xlsx")) {
            workbook.write(fileOut);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            
        }
    }
    private static XSSFCellStyle createStyle(Workbook workBook, XSSFColor color, short allign, Font font, 
			String formatString, short borderBottom, XSSFColor borderBottomColor){
		XSSFCellStyle style = (XSSFCellStyle)workBook.createCellStyle();
		style.setFillForegroundColor(color);
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    style.setAlignment(allign);
	    style.setFont(font);
	    if(formatString != null){
	    	style.setDataFormat((short)BuiltinFormats.getBuiltinFormat(formatString));	
	    }
	    if(borderBottom != CellStyle.BORDER_NONE){
	    	style.setBorderBottom(borderBottom);
	    	style.setBorderRight(borderBottom);
	    	style.setBottomBorderColor(borderBottomColor);
	    	style.setRightBorderColor(borderBottomColor);
	    }
	    return style;
	}
    public static Map<Integer, XSSFCellStyle> createStyles(Workbook workBook,String applicationTheme){
        Map<Integer, XSSFCellStyle> styles = new HashMap<Integer, XSSFCellStyle>();
        
		Font fontData  = createFont(workBook, IndexedColors.BLACK.index, Font.BOLDWEIGHT_NORMAL, "Calibri", 10);
		
		/*byte[] greenClr = {(byte) 79, (byte) 98, (byte) 40};*/
	//	byte[] greenClr = {(byte) 3, (byte) 80, (byte) 122};
		byte[] greenClr = {(byte) 0, (byte) 92, (byte) 140};
		XSSFColor greenXClor = new XSSFColor(greenClr);
		byte[] pinkClr = {(byte) 230, (byte) 184, (byte) 183};
		XSSFColor pinkXClor = new XSSFColor(pinkClr);
		XSSFColor whiteClr = new XSSFColor();
	    whiteClr.setIndexed(IndexedColors.WHITE.index);
	    byte[] creemClr = {(byte) 205, (byte) 226, (byte) 236};
		XSSFColor creemXClor = new XSSFColor(creemClr);
		//Dark pink for Summary 
		byte[] darkPinkClr = {(byte) 177, (byte) 19, (byte) 27};
		XSSFColor blackClr = new XSSFColor(darkPinkClr);
		byte[] DgreenClr = {(byte) 54, (byte) 67, (byte) 27};
		XSSFColor DgreenXClor = new XSSFColor(DgreenClr);
		
		byte[] sunoidaPinkClr =  getRGB(applicationTheme); //{(byte) 177, (byte) 24, (byte) 124};
		//byte[] sunoidaPinkClr = {(byte) 177, (byte) 24, (byte) 124};
		XSSFColor sunoidaPinkXClr = new XSSFColor(sunoidaPinkClr);
		//grey color
		byte[] lightGrey = {(byte) 242, (byte) 244, (byte) 242};
		XSSFColor lightGreyXColor = new XSSFColor(lightGrey);
		
		XSSFColor blackcolor = new XSSFColor();
		blackcolor.setIndexed(IndexedColors.BLACK.index);
		XSSFCellStyle csDataAlt1Data =  createStyle(workBook, whiteClr, CellStyle.ALIGN_RIGHT, fontData, null, CellStyle.BORDER_THIN, pinkXClor); //For Data With background		
		
		styles.put(CELL_STYLE_DETAILS_DATA_COL,csDataAlt1Data);
		
        return styles;
	}
    public static byte[] getRGB(final String rgb) {
		byte[] sunoidaClr = null;
		if (!ValidationUtil.isValid(rgb)) {
			sunoidaClr = new byte[] { (byte) 66, (byte) 133, (byte) 244 };
		} else {
			final int[] ret = new int[3];
			for (int i = 0; i < 3; i++) {
				ret[i] = Integer.parseInt(rgb.substring(i * 2, i * 2 + 2), 16);
			}
			sunoidaClr = new byte[] { (byte) ret[0], (byte) ret[1], (byte) ret[2] };
		}
		return sunoidaClr;
	}
    private static Font createFont(Workbook workBook, short colorIdx, short fontWeight, String fontName, int heightInPoints){
		Font font = workBook.createFont();
		font.setColor(colorIdx);
		font.setBoldweight(fontWeight);
		font.setFontName(fontName);
		font.setFontHeightInPoints((short)heightInPoints);
		return font;
	}
}
