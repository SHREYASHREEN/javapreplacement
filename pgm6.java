import java.util.Scanner;
import java.io.*;
class pgm6{
    public static void main(String args[]){
         var sc=new Scanner(System.in);
        int age=0;
        do{
            if(age==0)
                System.out.println("Enter ur age:");
            else if(age<18)
                System.out.println("invalid driver");
            age=sc.nextInt();
        }while(age>18&&age<60);
                System.out.println("can drive");
             sc.close();
        }
    }
