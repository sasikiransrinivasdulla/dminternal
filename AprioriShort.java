import java.util.*;

public class AprioriShort {

    public static Map<Set<String>, Integer> findL1(List<Set<String>> trans, int minSup) {
        Map<String, Integer> count = new HashMap<>();
        for (Set<String> t : trans)
            for (String item : t)
                count.put(item, count.getOrDefault(item, 0) + 1);

        Map<Set<String>, Integer> L1 = new HashMap<>();
        for (Map.Entry<String, Integer> e : count.entrySet())
            if (e.getValue() >= minSup)
                L1.put(new HashSet<>(Arrays.asList(e.getKey())), e.getValue());
        return L1;
    }

    public static Set<Set<String>> aprioriGen(Set<Set<String>> prev) {
        Set<Set<String>> cand = new HashSet<>();
        List<Set<String>> list = new ArrayList<>(prev);
        for (int i = 0; i < list.size(); i++)
            for (int j = i + 1; j < list.size(); j++) {
                Set<String> c = new HashSet<>(list.get(i));
                c.addAll(list.get(j));
                if (c.size() == list.get(i).size() + 1)
                    cand.add(c);
            }
        return cand;
    }

    public static Map<Set<String>, Integer> getFreq(Set<Set<String>> cand,
                                                    List<Set<String>> trans,
                                                    int minSup) {
        Map<Set<String>, Integer> freq = new HashMap<>();
        for (Set<String> c : cand) {
            int count = 0;
            for (Set<String> t : trans)
                if (t.containsAll(c)) count++;
            if (count >= minSup)
                freq.put(c, count);
        }
        return freq;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of transactions: ");
        int n = sc.nextInt();
        sc.nextLine();

        List<Set<String>> trans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter items for T" + (i + 1) + ": ");
            trans.add(new HashSet<>(Arrays.asList(sc.nextLine().split(" "))));
        }

        System.out.print("Enter minimum support count: ");
        int minSup = sc.nextInt();

        Map<Set<String>, Integer> L = findL1(trans, minSup);
        System.out.println("Frequent 1-itemsets: " + L);

        int k = 2;
        while (!L.isEmpty()) {
            Set<Set<String>> cand = aprioriGen(L.keySet());
            L = getFreq(cand, trans, minSup);
            if (!L.isEmpty())
                System.out.println("Frequent " + k++ + "-itemsets: " + L);
        }
    }
}
