
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.io.*;

public class LogAnalyzer {
    public static void main(String[] args) throws IOException {
        Path[] files = {
            Paths.get("log1.txt"),
            Paths.get("log2.txt")
        };

        String keyword = "ERROR";
        int totalLines = 0;
        int matchingLines = 0;

        Files.write(files[0],
            ("INFO Started\nERROR Failed\nINFO Closed\n").getBytes());
        Files.write(files[1],
            ("ERROR Missing file\nINFO Completed\n").getBytes());

        for (Path file : files) {
            int fileLines = 0;

            BufferedReader br = Files.newBufferedReader(file);
            String line;

            while ((line = br.readLine()) != null) {
                totalLines++;
                fileLines++;

                if (line.contains(keyword)) {
                    matchingLines++;
                }
            }
            br.close();

            BasicFileAttributes attr =
                Files.readAttributes(file, BasicFileAttributes.class);

            System.out.println("File: " + file.getFileName());
            System.out.println("Lines: " + fileLines);
            System.out.println("Size: " + attr.size() + " bytes");
        }

        System.out.println("Total lines: " + totalLines);
        System.out.println("Lines containing " + keyword + ": " + matchingLines);
    }
}
