import java.io.*;
import java.util.*;

public class PolyOneCase {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("input.json"));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line.trim());
            }
            br.close();
            String json = sb.toString();
            int n = extractInt(json, "\"n\":", ",");
            int k = extractInt(json, "\"k\":", "}");
            String base1 = extractBetween(json, "\"base\":", ",", 1);
            String val1  = extractBetween(json, "\"value\":", "}", 1);

            String base2 = extractBetween(json, "\"base\":", ",", 2);
            String val2  = extractBetween(json, "\"value\":", "}", 2);

            int x1 = 1;
            int y1 = Integer.parseInt(val1.replaceAll("\"", "").trim(), Integer.parseInt(base1.trim()));
            int x2 = 2;
            int y2 = Integer.parseInt(val2.replaceAll("\"", "").trim(), Integer.parseInt(base2.trim()));

            System.out.println("Decoded Points:");
            System.out.println("(" + x1 + "," + y1 + ")");
            System.out.println("(" + x2 + "," + y2 + ")");

            int a = (y2 - y1) / (x2 - x1);
            int C = y1 - a * x1;

            System.out.println("Secret C = " + C);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private static int extractInt(String text, String startKey, String endKey) {
        int s = text.indexOf(startKey) + startKey.length();
        int e = text.indexOf(endKey, s);
        return Integer.parseInt(text.substring(s, e).replaceAll("[^0-9]", ""));
    }
    private static String extractBetween(String text, String startKey, String endKey, int occurrence) {
        int s = -1;
        int e = -1;
        int count = 0;
        int idx = 0;
        while (count < occurrence) {
            s = text.indexOf(startKey, idx);
            e = text.indexOf(endKey, s + startKey.length());
            count++;
            idx = e + 1;
        }
        return text.substring(s + startKey.length(), e).replaceAll("[:,{}]", "").trim();
    }
}
