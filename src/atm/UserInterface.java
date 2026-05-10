package atm;

import java.util.Scanner;

public class UserInterface {
	private static int status;

	public static void main(String[] args) {
		AtmOperationImpl impl=new AtmOperationImpl();
		Scanner sin=new Scanner(System.in);
		int atmNumber=123456;
		int atmPin=123;
		System.out.println("WELCOME TO ATM MACHINE");
		System.out.println("ENTER ATM NUMBER");
		int atmNum2=sin.nextInt();
		System.out.println("ENTER ATM PIN");
		int atmPin2=sin.nextInt();
		if(atmNumber==atmNum2 && atmPin==atmPin2) {
			while(true) {
			System.out.println(" 1.view Available Balance\n 2.withdrawAmount\n 3.Deposit Amount\n 4.viewminiStatement\n 5.exit");
			System.out.println("enter your choice");
			int ch=sin.nextInt();
			if(ch==1){
				impl.viewBalance();
			}
			else if(ch==2) {
				System.out.println("Enter amount to withdraw");
				double withdrawAmount=sin.nextDouble();
				impl.withdrawAmount(withdrawAmount);
			}
			else if(ch==3) {
				System.out.println("enter amount to deposit");
				double depositAmount=sin.nextDouble();
				impl.depositAmount(depositAmount);
			}
			else if(ch==4) {
				impl.viewMiniStatement();
			}
			else if(ch==5) {
				System.out.println("Colect your ATM card \n Thank you");
				System.exit(status);
			}
		    }
	   }
		else {
			System.out.println("INCORRECT ATM NUMBER OR PIN");
		}
		

	}

}
