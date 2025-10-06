package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        if (t > 500){
            return;
        }
        loop1: for(int i=0;i<t;i++){
            int a = sc.nextInt();

            int b = sc.nextInt();
            if(a > 50 || b > 50){
                break loop1;
            }
            int n = sc.nextInt();
            if(n>15) break loop1;
            int sumResult = 0;
            for (int j=0; j < n; j++){
                if (j ==0){
                    sumResult =  a+(int)(Math.pow(2.0,(double)j))*b;
                } else {
                    sumResult = sumResult + (int)(Math.pow(2.0,(double)j))*b;

                }
                System.out.print(sumResult);



                System.out.print(" ");

            }
        }
        return;

    }
}



