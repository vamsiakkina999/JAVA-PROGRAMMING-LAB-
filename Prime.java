import java.util.*;
class Prime{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        for(int i=2;i<=x;i++)
        {
            if(prime(i))
            {
                System.out.print(i+" ");
            }
        }
    }
    public static boolean prime(int x)
    {
        for(int i=2;i<=Math.sqrt(x);i++)
        {
            if(x%i==0)
            {
                return false;
            }
        }
        return true;
    }
}