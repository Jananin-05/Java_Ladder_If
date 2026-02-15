import java.lang.*;
import java.util.Scanner;

class License{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your Age:");
		int age=scan.nextInt();
		
		if(age>=18){
			System.out.println("Enter your vision test result:");
			String eye=scan.next();

			if(eye.equals("Pass")){
				System.out.println("License Approved");
			}
			else{
				System.out.println("Your rejected due to poor vision");
			}
		}
		else{
			System.out.println("You are under 18, So You are Rejected");
		}

	}
}