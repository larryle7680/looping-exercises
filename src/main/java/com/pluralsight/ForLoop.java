package com.pluralsight;

public class ForLoop {

    public static void main(String[] args)throws InterruptedException {

        //for loop to count down
        for(int i = 10; i > 0; i--){ //I start at 10, keeps going if i is greater than 0, i will keep minusing
            System.out.println(i);
            Thread.sleep(1000);
        }
        System.out.println("Launch!");
    }
}
