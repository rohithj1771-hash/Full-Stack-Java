package Rohith;

import java.util.Scanner;

public class value {
    public static void main(String[] args) {
        stock sc = new stock();
        Scanner n = new Scanner (System.in);
        System.out.println("Enter the number of biscut you want to buy");
        int j=n.nextInt();
        if(j<sc.biscut){
            System.out.println("Approved");
        }
        else{
            System.out.println("rejected");
        }
        
        }

    }