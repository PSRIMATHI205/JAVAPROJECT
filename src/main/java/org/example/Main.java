package org.example;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static <Employee> void main(String[] args) throws SQLException {
        int choice=0;
        do{
            System.out.println("1:insert");
            System.out.println("2:display");
            System.out.println("3:update");
            System.out.println("4:delete");
            System.out.println("0:exit");
            System.out.println("enter your option:");
            Scanner scan =new Scanner(System.in);
            choice=scan.nextInt();
            EmployeeDAO sd=new EmployeeDAO();


            switch(choice){
                case 1:
                    int d= scan.nextInt();
                    String e= scan.next();
                    String f= scan.next();
                    int g=scan.nextInt();
                    String h=scan.next();
                    org.example.Employee emp=new org.example.Employee(d,e,f,g,h);
                    sd.insert(emp);
                    break;
                case 2:
                    sd.display();
                    break;
                case 3:
                    System.out.println("Enter the id");
                    int a=scan.nextInt();
                    System.out.println("enter the name");
                    String b=scan.next();
                    sd.update(a,b);
                    break;
                case 4:
                    System.out.println("Enter the id");
                    int c=scan.nextInt();
                   sd.delete(c);
                    break;
                default:
                    System.out.println("incorrection option");
                    break;
            }
        }
        while(choice!=0);
    }
}