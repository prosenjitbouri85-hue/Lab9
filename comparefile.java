import java.io.*;

public class comparefile {

    public static void main(String[] args) {

        // Specify file names here
        String file1 = "file1.bin";
        String file2 = "file2.bin";

        try {
            FileInputStream fis1 = new FileInputStream(file1);
            FileInputStream fis2 = new FileInputStream(file2);

            int byte1, byte2;
            int position = 1;   // Byte position counter
            boolean areEqual = true;

            while (true) {
                byte1 = fis1.read();
                byte2 = fis2.read();

                if (byte1 != byte2) {
                    areEqual = false;
                    break;
                }

                if (byte1 == -1 && byte2 == -1) {
                    break;
                }

                position++;
            }

            fis1.close();
            fis2.close();

            if (areEqual) {
                System.out.println("Two files are equal");
            } else {
                System.out.println("Two files are not equal: byte position at which two files differ is " + position);
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
