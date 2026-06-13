import java.util.Scanner;
class diff2{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            if(i%4!=0)
            System.out.println("the series are:"+i*i);
        }
    }
}


