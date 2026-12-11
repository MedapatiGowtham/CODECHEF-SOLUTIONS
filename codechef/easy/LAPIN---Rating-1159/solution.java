import java.util.Scanner;
import java.util.Arrays;
class Codechef {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int t = scanner.nextInt();
        scanner.nextLine();
        while (t-- > 0) {
            String s = scanner.nextLine();
            int n = s.length();
            String firstHalf = s.substring(0, n / 2);
            String secondHalf = s.substring((n + 1) / 2);
            char[] arr1 = firstHalf.toCharArray();
            char[] arr2 = secondHalf.toCharArray();
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            if (Arrays.equals(arr1, arr2)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        scanner.close();
    }
}