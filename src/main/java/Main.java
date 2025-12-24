import java.awt.*;
import java.io.File;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        SudokuGenerator sudokuGenerator= new SudokuGenerator();
        int[][] sudoku = sudokuGenerator.generate();


        String desktop = System.getProperty("user.home") + "\\Desktop";
        String filePathSolution = desktop + "\\sudokuSolution.pdf";
        String filePath = desktop + "\\sudoku.pdf";
        SudokuPDF.createPDF(sudoku, filePathSolution);
        SudokuGenerator.removeNumbers(sudoku, 17); // Schwierigkeitsgrad
        SudokuPDF.createPDF(sudoku, filePath);
        Desktop.getDesktop().open(new File(filePath));
    }
}
