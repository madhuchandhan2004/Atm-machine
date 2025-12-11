package Atm;
import java.util.Scanner;


public interface UserInterface  {
	
	public static void main(String[] args) {
		OperationImplentation impl = new OperationImplentation();
		Scanner sc = new Scanner(System.in);
		int atmnumber=123456;
		int atmpin = 1234;
		System.out.println("WELCOME TH ATM MACHINE");
		System.out.println("ENTER THE ATM NUMBER");
		int atmnum2 = sc.nextInt();
		System.out.println("ENTER THE ATM PIN");
		int atmpin2 = sc.nextInt();
		if(atmnumber == atmnum2 && atmpin == atmpin2){
			while(true) {
			System.out.println(" 1.viewBalance\n 2.withdrawAmount\n 3.DepositAmount\n 4.viewMinistatement\n 5.Exit");
			System.out.println("ENTER YOUR CHOICE:");
			int ch = sc.nextInt();
			if(ch == 1)
				impl.viewBalance();
			else if(ch == 2) {
				System.out.println("Enter the amount to withdraw");
				double withdrawAmount = sc.nextInt();
				impl.withdrawAmount(withdrawAmount);
			}
			else if(ch == 3) {
				System.out.println("Enter the amount to deposit");
				double depositAmount = sc.nextDouble();
				impl.depositAmount(depositAmount);
				
			}else if(ch == 4) {
				impl.viewMiniStatement();
			}else if(ch == 5) {
				System.out.println("Collect your ATM card\n Thank you");
				System.exit(0);
                break;
            
			}
			}
			
			
		}else {
			System.out.println("INCORRECT ATM NUMBER OR PIN NUMBER");
		}
		
		sc.close();
	}
	

}
