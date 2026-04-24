import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

import static java.lang.System.out;
import static java.nio.file.StandardOpenOption.CREATE;


public class FileScan
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec = "";
        boolean openChooser = false;

        ArrayList<String> lines = new ArrayList<>();
        int totalWords = 0;
        int totalCharacters = 0;
        File filePath;
        int totalLines = 0;
        if (args.length > 0) {
            filePath = new File(args[0]);
            out.println("Opening file: " + filePath.getName());
        } else {
            filePath = openChooser();
        }
        if (filePath != null) {
            try {
                Scanner in = new Scanner(filePath);
                while (in.hasNextLine()) {
                    String line = in.nextLine();
                    lines.add(line);
                    String[] words = line.split("\\s+");
                    totalCharacters += line.length();
                    totalLines++;
                    System.out.printf("\n%s ", line);
                    int length = words.length;
                    totalWords += length;
                }
                out.println();
                out.println();
                out.println("The total amount of lines in this file is: " + totalLines);
                out.println("The total amount of words in this file is: " + totalWords);
                out.println("The total amount of characters (including spaces) in this file is: " + totalCharacters);
                out.println();
//
                in.close(); // must close the file to seal it and flush buffer
                System.out.println("\n\nData file read!");
                out.println(lines);
                int line = 0;
            } catch (FileNotFoundException e) {
                System.out.println("File not found!!!");
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }
    public static File openChooser(){
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            selectedFile = chooser.getSelectedFile();
            return selectedFile;
        } else {
            System.out.println("Failed to choose a file to process");
            System.out.println("Run the program again!");
            System.exit(0);
            return null;
        }
    }

}

