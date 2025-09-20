import java.util.Scanner;
public class armstrong
{
    public static void main(String args[])
    {
        int temp,sum=0,x,y,count=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        x=sc.nextInt();
        y=x;
        while(x>0)
        {
            x=x/10;
            count++;
        }
        x=y;
        while(x>0)
        {
            temp=x%10;
            x=x/10;
            sum=sum+(int)Math.pow(temp,count);
        }
        if(y==sum)
        {
            System.out.println("it is a armstrong num");
        }
        else
        {
            System.out.println("it is not a armstrong");
        }
    }
}