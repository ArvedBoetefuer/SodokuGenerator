import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main {
    public static void main(String[] args) throws Exception {
        int[] parsedInput = readTwoInts();
        String desktop = System.getProperty("user.home") + "\\Desktop";

        File desktopDir = new File(desktop, "\\Sudokus");
        desktopDir.mkdir();

        String sudokuDir = desktop + "\\Sudokus";



        int cluesCount = parsedInput[0];
        int sudokuCount = parsedInput[1];;

        for(int i = 1; i < sudokuCount+1; i++){
            SudokuGenerator sudokuGenerator= new SudokuGenerator();
            int[][] sudoku = sudokuGenerator.generate();
            String filePathSolution = sudokuDir + "\\sudokuLoesung" + i + ".pdf";
            String filePath = sudokuDir + "\\sudoku" + i + ".pdf";
            SudokuPDF.createPDF(sudoku, filePathSolution);
            SudokuGenerator.removeNumbers(sudoku, cluesCount); // Schwierigkeitsgrad
            SudokuPDF.createPDF(sudoku, filePath);
        }
        javax.swing.JOptionPane.showMessageDialog(
                null,
                "Das Sudoku wurde auf dem Desktop erstellt.",
                "Fertig",
                javax.swing.JOptionPane.INFORMATION_MESSAGE
        );



    }
    public static int[] readTwoInts() {
        int a = Integer.parseInt(JOptionPane.showInputDialog("Anzahl Zahlen:"));
        int b = Integer.parseInt(JOptionPane.showInputDialog("Anzahl Sudokus:"));
        return new int[] { a, b };
    }

}
