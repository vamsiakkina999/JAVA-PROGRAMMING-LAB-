import java.util.*;

public class PermutationOfString{

    static void permute(String s, int l, int r, ArrayList<String> list) {
        if (l == r) {
            list.add(s);
            return;
        }

        for (int i = l; i <= r; i++) {
            s = swap(s, l, i);
            permute(s, l + 1, r, list);
            s = swap(s, l, i);
        }
    }

    static String swap(String a, int i, int j) {
        char[] ch = a.toCharArray();
        char temp = ch[i];
        ch[i] = ch[j];
        ch[j] = temp;
        return new String(ch);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        ArrayList<String> list = new ArrayList<>();

        permute(s, 0, s.length() - 1, list);

        Collections.sort(list);

        for (String str : list) {
            System.out.println(str);
        }
    }
}