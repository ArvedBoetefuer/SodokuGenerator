import java.awt.*;
import java.io.File;

public class Main {
    public static void main(String[] args) throws Exception {


        String desktop = System.getProperty("user.home") + "\\Desktop";

        File desktopDir = new File(desktop, "\\Sudokus");
        desktopDir.mkdir();

        String sudokuDir = desktop + "\\Sudokus";


        for(int i = 1; i < 10; i++){
            SudokuGenerator sudokuGenerator= new SudokuGenerator();
            int[][] sudoku = sudokuGenerator.generate();
            String filePathSolution = sudokuDir + "\\sudokuLoesung" + i + ".pdf";
            String filePath = sudokuDir + "\\sudoku" + i + ".pdf";
            SudokuPDF.createPDF(sudoku, filePathSolution);
            SudokuGenerator.removeNumbers(sudoku, 22); // Schwierigkeitsgrad
            SudokuPDF.createPDF(sudoku, filePath);
        }


    }
}
