package beginner;
import java.util.Scanner;
public class Palindrome {
    

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string");
        String str = sc.nextLine();
        String rev = "";
        for(int i=str.length()-1;i>=0;i--){
            rev = rev + str.charAt(i);
        }
        if(str.equals(rev)){
            System.out.println("palindrome");
        }else{
            System.out.println("not a palindrome");

        }
        System.out.println("enter the number");
        int n = sc.nextInt();
        int revnum = 0;
        int temp = n;
        while(n>0){
            int digit = n%10;
            revnum = revnum*10 + digit;
            n = n/10;
        }
        if(temp == revnum){
            System.out.println("it is a palindrome");
        }else{
            System.out.println("it is not a palindrome");
        }
        sc.close();
        }
    }

