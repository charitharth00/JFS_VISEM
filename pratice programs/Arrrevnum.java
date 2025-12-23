import java.util.Scanner;
class Arrrevnum 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }
        System.out.println("Reversed numbers:");
        for (int i = 0; i < n; i++) 
        {
            int num = arr[i];
            int rev = 0;

            while (num != 0) 
            {
                int digit = num % 10;
                rev = rev * 10 + digit;
                num = num / 10;
            }

            System.out.println(rev);
        }
    }
}
