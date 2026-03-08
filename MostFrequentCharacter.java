import java.util.*;

class MostFrequentCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();       
        sc.nextLine();              
        String s = sc.nextLine();

        int[] freq = new int[26];   

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            freq[c - 'a']++;        
        }

        int maxFreq = 0;
        char result = 'a';

        for (int i = 0; i < 26; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
                result = (char)(i + 'a');  
            }
        }

        System.out.println(result);
    }
}