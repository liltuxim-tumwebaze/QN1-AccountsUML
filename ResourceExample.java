import java.io.*;

public class ResourceExample {
    public static void main(String[] args) {
        // Original leaky version (commented)
        /*
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader("data.txt"));
            String line = br.readLine();
            System.out.println(line);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (br != null) {
                try { br.close(); } catch (IOException e) { e.printStackTrace(); }
            }
        }
        */

        // Fixed with try-with-resources
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line = br.readLine();
            System.out.println(line);
        } catch (IOException e) {
            e.printStackTrace();
        }
        // br is automatically closed
    }
}
