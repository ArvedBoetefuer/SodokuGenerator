mvn clean package

jpackage `
  --input target `
  --main-jar sudoku-pdf-1.0-SNAPSHOT.jar `
  --name SudokuApp `
  --type msi `
  --app-version 1.0.0 `
  --win-menu `
  --win-shortcut `
  --icon src/main/resources/icons/sudoku_icon.ico
