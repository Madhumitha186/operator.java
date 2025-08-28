import java.util.Scanner;
class demo{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        int n1 = scan.nextInt();
        int n2 = scan.nextInt();
          
        String result =n1>n2?"Yes":"No" ;
        System.out.print(result);
    }
}