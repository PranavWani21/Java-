package labPractice;

import java.util.Scanner;

public class Menu {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int ch=0;
		while(ch!=5) {
			System.out.println("1.");
			System.out.println("2.");
			System.out.println("3.");
			System.out.println("4.");
			System.out.println("5.Exit");
			System.out.print("enter choice");
			ch=sc.nextInt();
			switch(ch) {
				case 1:
					break;
				case 2:
					break;
				case 3:
					break;
				case 4:
					break;
				case 5:
					break;
				default:
					System.out.println("invalid choice");
		}
	}
		sc.close();
		System.out.println("Thank you");
}
}