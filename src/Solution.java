import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        Set<Integer> set = new LinkedHashSet<>(); // preserves insertion order

        for (int i = 0; i < n; i++) {
            set.add(scanner.nextInt());
        }

        boolean first = true;
        for (int num : set) {
            if (!first) {
                System.out.print(" ");
            }
            System.out.print(num);
            first = false;
        }

        scanner.close();
    }
}
