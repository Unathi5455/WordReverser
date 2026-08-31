package com.mypersonal.projects;

import java.util.Scanner;


public class Main {
    public static void main(String[] args){

        System.out.println("---------------------WELCOME TO THE WORD REVERSER PROGRAM------------------------------");
        Scanner sc = new Scanner(System.in);
        System.out.println("Do you want to reverse a Word or an Number? :");
        String answer= sc .nextLine();

        if(answer.isBlank()){
            throw new IllegalArgumentException("You did not type anything, Bye!");
        } else if (answer.equalsIgnoreCase("YES")){
            Scanner rw = new Scanner(System.in);
            System.out.println("Please enter the word you'd like to reverse");
                String word = rw.nextLine();

            StringBuilder sb = new StringBuilder(word);
            sb.reverse();

            System.out.println("Your word reversed is: " + sb);
            }
        else{
            System.exit(0);
        }

        }
        }



