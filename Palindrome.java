import java.util.*;
 class Palindrome 
{
    public static void main(String[] args)
    { 
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a number");
    int num=sc.nextInt();
    int n=num;
    int rev=0;
    while(n>0)
    {
        int i=n%10;
        rev=rev*10+i;
        n=n/10;
    }
    if(num==rev)
        System.out.println("palindrome number");
    else
        System.out.println("not palindrome number");

    }
    
}
    


    

