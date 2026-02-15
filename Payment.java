import java.lang.*;
import java.util.Scanner;

class Payment{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Payment:");
		int pay=scan.nextInt();
		
		if(pay==500){
			System.out.println("Payment Success");
			System.out.println("Receipt Generated");
			System.out.println("Your order is Confirmed");
			
		}
		else{
			System.out.println("Payment Failed");
		}

	}
}