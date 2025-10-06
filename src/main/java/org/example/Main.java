package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("================================");
        for(int i=0;i<3;i++){
            String s1=sc.next();
            int x=sc.nextInt();
            int padding = 15 - s1.length();
            System.out.println(padding);
            String pad = " ";
            //Complete this line
            System.out.printf(s1);

            for(int j = 0;j<padding;j++ ){
                System.out.print(pad);
            }

            if(x<100){
                String s2 = "0"+x;
                System.out.print(s2);
            }
            else{
                System.out.print(x);
            }
            System.out.println();
        }
        System.out.println("================================");

    }
}



