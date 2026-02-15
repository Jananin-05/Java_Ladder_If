import java.lang.*;
import java.util.Scanner;

class Login{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your Username:");
		String uname=scan.next();
				
		if(uname.equals("Janani")){
			System.out.println("Enter Your password");
			String pw=scan.next();
			if(pw.equals("4545")){
				System.out.println("Login Success");
			}
			else{
				System.out.println("Wrong Password");
			}
		}
		else{
			System.out.println("Invalid Username");
		}

	}
}