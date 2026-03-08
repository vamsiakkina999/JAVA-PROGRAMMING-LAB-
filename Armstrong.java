import java.util.*;
class Armstrong{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nod=0,t=n,k=n,s=0,r;
        while(t>0)
        {
            nod++;
            t=t/10;
        }
        while(k>0)
        {
            r=k%10;
            s=s+(int)Math.pow(r,nod);
            k=k/10;
        }
        if(s==n)
        {
            System.out.println("YES");
        }
        else
        {
            System.out.println("NO");
        }
        
    }
}