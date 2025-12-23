import java.util.Scanner;
class ReverseMultipleNumbers 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many numbers you want to reverse: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) 
        {
            System.out.print("Enter number " + i + ": ");
            int num = sc.nextInt();
            int rev = 0;
            int temp = num;
            while (temp != 0) 
            {
                rev = rev * 10 + temp % 10;
                temp = temp / 10;
            }
            System.out.println("Reversed number = " + rev);
        }
    }
}
