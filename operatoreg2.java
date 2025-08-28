import java.util.Scanner;
class eg1{
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
        int num1 =scan.nextInt();
        int num2 =scan.nextInt();
        if(num1==num2)
        {
            System.out.println("Two number is equal");
        }
        else
        {
            System.out.println("Two number is not equal");
        }
    }
}