import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class SwapUsingBuilt{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList al = new ArrayList();

        System.out.println("Enter n : ");
        int n = sc.nextInt();


        System.out.println("Enter the number: ");
        for(int i = 0; i< n; i++){
            int num = sc.nextInt();
            al.add(num);
}


System.out.println("Before Swapping: " + al);

Collections.swap(al,0,2);
System.out.println("After swapping : " + al);
    
}
}
