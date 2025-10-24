import java.io.*;
import java.util.*;

public class RandomDataset {
    static String[] FN = {"John","Jane","David","Emma","James","Olivia"};
    static String[] LN = {"Smith","Brown","Jones","Miller","Davis"};
    static String[] LOC = {"New York","Chicago","Houston","Phoenix"};

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of records: ");
        int n = sc.nextInt(); sc.nextLine();
        System.out.print("Enter file name: ");
        String file = sc.nextLine();
        sc.close();

        Random r = new Random();
        Set<String> used = new HashSet<>();
        FileWriter w = new FileWriter(file);
        w.write("First,Last,Mobile,ID,Email,Age,Location\n");

        for (int i = 0; i < n; i++) {
            String first = FN[r.nextInt(FN.length)];
            String last = LN[r.nextInt(LN.length)];
            String name = first + last;
            if (used.contains(name)) { i--; continue; }
            used.add(name);

            String mob = "9" + String.format("%09d", r.nextInt(1_000_000_000));
            String id = "ID" + String.format("%05d", r.nextInt(1_00000));
            String email = (first + "." + last + "@ex.com").toLowerCase();
            int age = 18 + r.nextInt(63);
            String loc = LOC[r.nextInt(LOC.length)];

            w.write(String.join(",", first, last, mob, id, email, String.valueOf(age), loc) + "\n");
        }
        w.close();
        System.out.println("✅ " + n + " unique records saved to " + file);
    }
}
