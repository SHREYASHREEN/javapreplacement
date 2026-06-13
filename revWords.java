import java.util.Scanner;
class revWords{
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    String str=sc.next();
    String reverse=new StringBuilder(str).reverse().toString();
    System.out.println("reversed string:"+reverse);
    
    }
}