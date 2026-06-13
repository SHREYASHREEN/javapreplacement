import java.io.*;
import java.util.Scanner;
class diff{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=1;
        int increment=1;
        while(num<=n){
            System.out.println("numbers are:"+num);
            num+=increment++;
        }
    }
}