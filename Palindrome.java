import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the Number : ");
        int num = sc.nextInt();

        int originalNum = num;
        int rev = 0;

        while(num != 0){
            int lastNum = num % 10;
            rev = rev *10 + lastNum;
            num = num / 10;
        }

        if(originalNum == rev){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
    
}
