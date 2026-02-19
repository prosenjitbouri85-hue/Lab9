import java.io.*;
import java.util.Scanner;

public class characterfile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the file name: ");
        String filename = sc.nextLine();

        int characters = 0;
        int words = 0;
        int lines = 0;

        try {
            FileReader fr = new FileReader(filename);
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {
                lines++;                         // Count lines
                characters += line.length();     // Count characters

                String[] wordList = line.trim().split("\\s+");

                if (!line.trim().isEmpty()) {
                    words += wordList.length;    // Count words
                }
            }

            br.close();
            fr.close();

            System.out.println("No. of characters - " + characters);
            System.out.println("No. of lines - " + lines);
            System.out.println("No. of words - " + words);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
