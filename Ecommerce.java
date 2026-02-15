import java.lang.*;
import java.util.Scanner;

class Ecommerce{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Product Count:");
		int product=scan.nextInt();
		int price;
		
		if(product>0 && product<=100){

			System.out.println("Product is in Stock");
			System.out.println("Price of the product is Rs.1000");
			int amnt=product*1000;
			System.out.println("Total Amount of the "+ product + " product is "+amnt);
			
			System.out.println("Pay your Bill:");
			price=scan.nextInt();

			if(amnt==price){
				System.out.println("Your order is Confirmed!");
			}
			else{
				System.out.println("Pay your bill to confirm order")	
			}
		}
		else{
			System.out.println("Out of Stock");
		}

	}
}