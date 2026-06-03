import java.io.*;

public class FileManager {

    public static String readFile(String path)
            throws IOException {

        StringBuilder content =
                new StringBuilder();

        BufferedReader br =
                new BufferedReader(
                        new FileReader(path));

        String line;

        while((line = br.readLine()) != null){

            content.append(line);
            content.append("\n");
        }

        br.close();

        return content.toString();
    }

    public static void writeFile(
            String path,
            String data)
            throws IOException {

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter(path));

        bw.write(data);

        bw.close();
    }
}