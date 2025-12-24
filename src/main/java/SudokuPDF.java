import com.itextpdf.kernel.pdf.*;
import com.itextpdf.kernel.geom.*;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;

import java.io.File;

public class SudokuPDF {

    public static void createPDF(int[][] grid, String filename) throws Exception {
        PdfWriter writer = new PdfWriter(new File(filename));
        PdfDocument pdf = new PdfDocument(writer);
        PageSize pageSize = PageSize.A4;
        PdfPage page = pdf.addNewPage(pageSize);
        PdfCanvas canvas = new PdfCanvas(page);

        float cellSize = 40;
        float startX = 100;
        float startY = 700;

        // Gitter zeichnen
        for (int i = 0; i <= 9; i++) {
            canvas.setLineWidth(i % 3 == 0 ? 2 : 1);
            canvas.moveTo(startX, startY - i * cellSize);
            canvas.lineTo(startX + 9 * cellSize, startY - i * cellSize);
            canvas.stroke();

            canvas.moveTo(startX + i * cellSize, startY);
            canvas.lineTo(startX + i * cellSize, startY - 9 * cellSize);
            canvas.stroke();
        }

        // Zahlen eintragen
        canvas.beginText();
        canvas.setFontAndSize(
                com.itextpdf.kernel.font.PdfFontFactory.createFont(), 16);

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (grid[r][c] != 0) {

                    float x = startX + c * cellSize + 14;
                    float y = startY - r * cellSize - 28;

                    canvas.beginText();
                    canvas.setTextMatrix(x, y); // ABSOLUTE Position ✅
                    canvas.showText(String.valueOf(grid[r][c]));
                    canvas.endText();
                }
            }
        }
        canvas.endText();

        pdf.close();
    }
}
