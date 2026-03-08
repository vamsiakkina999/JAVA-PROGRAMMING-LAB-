import java.util.*;
class Anagrams{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String c=sc.next();
        String d=sc.next();
        if(c.length()!=d.length())
        {
            System.out.println("false");
            return;
        }
        int a[]=new int[26];
        int b[]=new int[26];
        for(int i=0;i<c.length();i++)
        {
            a[c.charAt(i)-'a']++;
            b[d.charAt(i)-'a']++;
        }
        int flag=0;
        for(int i=0;i<26;i++)
        {
            if(a[i]!=b[i])
            {
                flag=1;
                break;
            }
        }
        if(flag==0)
        {
            System.out.println("true");
        }
        else
        {
            System.out.println("false");
        }
    }
}