package com;

import java.util.Scanner;

public class StudentGradeAnalyzer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
System.out.println("Enter Student Name : ");
String Name = sc.next();
System.out.println("Enter the Marks in Subject1 : ");
int s1 = sc.nextInt();
System.out.println("Enter the Marks in Subject2 : ");
int s2 = sc.nextInt();
System.out.println("Enter the Marks in Subject3 : ");
int s3 = sc.nextInt();
System.out.println("Enter the Marks in Subject4 : ");
int s4 = sc.nextInt();
System.out.println("Enter the Marks in Subject5 : ");
int s5 = sc.nextInt();
int total = s1+s2+s3+s4+s5;
double percentage = total/5.0;
String grade;
if(percentage>=90) {
	grade ="A";
	
}else if(percentage>=80) {
	grade ="B";
}else if(percentage >=70) {
	grade ="C";
}else if(percentage>=60) {
	grade ="D";
}else {
	grade ="F";
}
System.out.println("\n ---------Student Report-----------------");
System.out.println("Name  : "+Name);
System.out.println("Total Marks : "+total);
System.out.println("Percentage : "+percentage);
System.out.println("Grade "+grade);
	}

}
