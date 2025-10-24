import java.util.*;
public class KMeansShort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of data points: ");
        int n = sc.nextInt();
        System.out.print("Enter number of clusters (k): ");
        int k = sc.nextInt();
        double[][] points = new double[n][2];
        System.out.println("Enter data points (x y):");
        for (int i = 0; i < n; i++) {
            points[i][0] = sc.nextDouble();
            points[i][1] = sc.nextDouble();
        }
        double[][] centers = Arrays.copyOf(points, k);
        int[] cluster = new int[n];
        boolean changed;
        do {
            changed = false;
            // Assign points to nearest cluster
            for (int i = 0; i < n; i++) {
                double minDist = Double.MAX_VALUE;
                int nearest = 0;
                for (int j = 0; j < k; j++) {
                    double dist = Math.pow(points[i][0] - centers[j][0], 2)
                                + Math.pow(points[i][1] - centers[j][1], 2);
                    if (dist < minDist) { 
                        minDist = dist; 
                        nearest = j; 
                    }
                }
                if (cluster[i] != nearest) {
                    cluster[i] = nearest; 
                    changed = true;
                }
            }
            // Update cluster centers
            double[][] newCenters = new double[k][2];
            int[] count = new int[k];
            for (int i = 0; i < n; i++) {
                newCenters[cluster[i]][0] += points[i][0];
                newCenters[cluster[i]][1] += points[i][1];
                count[cluster[i]]++;
            }
            for (int j = 0; j < k; j++)
                if (count[j] != 0) {
                    newCenters[j][0] /= count[j];
                    newCenters[j][1] /= count[j];
                }
            centers = newCenters;
        } while (changed);

        System.out.println("\nFinal Cluster Centers:");
        for (int j = 0; j < k; j++)
            System.out.printf("Cluster %d: (%.2f, %.2f)%n", j + 1,
                    centers[j][0], centers[j][1]);

        System.out.println("\nCluster Assignments:");
        for (int i = 0; i < n; i++)
            System.out.printf("(%.1f, %.1f) → Cluster %d%n",
                    points[i][0], points[i][1], cluster[i] + 1);
        sc.close();
    }
}
