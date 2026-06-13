import java.io.*;
import java.util.Scanner;
class square{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=2;i<=n;i++){
    
                do{
                    int num=i*i;
                    i++;
                    System.out.println("square of even numbers are:"+num);
                }while(i%2==0);
           }
   }
}