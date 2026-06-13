import java.io.*;
import java.util.Scanner;
class odd{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i;
       
        for(i=0;i<=n;i++){
            if(i%2!=0){
                System.out.println("odd numbders are:"+i);
            }
        }
    }
}