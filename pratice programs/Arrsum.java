import java.util.Scanner;
class Arrsum
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum=0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }
        System.out.println("OUTPUT:");
        for (int i = 0; i < n; i++) 
        {
            sum=sum+arr[i];
        }
        System.out.println("Sum of entered numbers: " + sum);
    }
}
