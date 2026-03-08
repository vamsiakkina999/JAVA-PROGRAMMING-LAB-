import java.util.*;
class SumFibonacci{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int s=0;
        int n1=0,n2=1,n3=n1+n2;
        while(n3<=n)
        {
            if(n3%2==0)
            {
                s=s+n3;
            }
            n1=n2;
            n2=n3;
            n3=n1+n2;
        }
        System.out.println(s);
    }
}