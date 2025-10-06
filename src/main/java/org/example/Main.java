package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        for(int i=1; i<11;i++){
            System.out.print(x+" x "+i+" = ");
            int result =  x*i;
            System.out.print(result);
            System.out.println();
        }

    }
}



