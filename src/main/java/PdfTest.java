import com.itextpdf.kernel.pdf.*;

public class PdfTest {
    public static void test(String[] args) throws Exception {
        PdfWriter writer = new PdfWriter("test.pdf");
        PdfDocument pdf = new PdfDocument(writer);
        pdf.addNewPage();
        pdf.close();
        System.out.println("PDF erstellt!");
    }
}
