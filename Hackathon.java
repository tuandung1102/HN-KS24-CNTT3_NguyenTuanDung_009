import java.util.*;

public class Hackathon {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        //Cau 1 Phan 1= CÂU 1
        String s1 = sc.nextLine();
        StringBuilder result1 = new StringBuilder();
        int i = 0;

        while (i < s1.length()) {
            if (s1.charAt(i) == ' ') {
                result1.append(' ');
                i++;
            } else {
                int start = i;
                while (i < s1.length() && s1.charAt(i) != ' ') i++;
                String word = s1.substring(start, i);
                result1.append(new StringBuilder(word).reverse());
            }
        }
        System.out.println(result1);

        //Phần 2
        String s2 = sc.nextLine().toLowerCase();
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char c : s2.toCharArray()) {
            if (c != ' ') {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
        }

        char maxChar = 0;
        int maxCount = 0;

        for (Map.Entry<Character, Integer> e : map.entrySet()) {
            if (e.getValue() > maxCount) {
                maxCount = e.getValue();
                maxChar = e.getKey();
            }
        }

        System.out.println(maxChar + " : " + maxCount);

        //Cau 2 Phan 1
        
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];

        for (i = 0; i < n1; i++) arr1[i] = sc.nextInt();

        int pos = 0;
        for (i = 0; i < n1; i++) {
            if (arr1[i] > 0) {
                int temp = arr1[i];
                int j = i;
                while (j > pos) {
                    arr1[j] = arr1[j - 1];
                    j--;
                }
                arr1[pos++] = temp;
            }
        }

        for (i = 0; i < n1; i++) System.out.print(arr1[i] + " ");
        System.out.println();

        //Phan 2
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];

        for (i = 0; i < n2; i++) arr2[i] = sc.nextInt();
        int x = sc.nextInt();

        int newSize = 0;
        for (i = 0; i < n2; i++) {
            if (arr2[i] != x) {
                arr2[newSize++] = arr2[i];
            }
        }

        if (newSize == 0) {
            System.out.println("Mang rong");
        } else {
            for (i = 0; i < newSize; i++) {
                System.out.print(arr2[i] + " ");
            }
            System.out.println();
        }

        //Cau 3
        int n = sc.nextInt();
        int[] A = new int[n];
        for (i = 0; i < n; i++) A[i] = sc.nextInt();

        int m = sc.nextInt();
        int[] B = new int[m];
        for (i = 0; i < m; i++) B[i] = sc.nextInt();

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int val : A) set.add(val);
        for (int val : B) set.add(val);

        for (int val : set) {
            System.out.print(val + " ");
        }
    }
}