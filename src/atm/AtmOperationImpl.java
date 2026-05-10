package atm;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AtmOperationImpl implements AtmInterface {
	Atm atm=new Atm();
	Map<Double,String> ministmt=new HashMap<>();
	

	@Override
	public void viewBalance() {
		System.out.println("AvailableBalance: "+atm.getBalance());
		
	}

	@Override
	public void withdrawAmount(double withdrawAmount) {
		if(withdrawAmount%500==0) { //enter in terms of 500
			if(withdrawAmount<=atm.getBalance()) {
				System.out.println("Collect the cash"+withdrawAmount);
				atm.setBalance(atm.getBalance()-withdrawAmount);
				ministmt.put(withdrawAmount, "Amount withdraw");
				viewBalance();
			}
			else {
				System.out.println("Insufficient Balance");
			}
		}
		else {
			System.out.println("enter the amount in terms of 500");
		}
		
	}

	@Override
	public void depositAmount(double depositAmount) {
		System.out.println("depositedAmount is : "+depositAmount);
		atm.setBalance(atm.getBalance()+depositAmount);
		ministmt.put(depositAmount, "Deposited Successfully");
		viewBalance();
		
		
	}

	@Override
	public void viewMiniStatement() { //to see the transactions
		Set<Double> set=ministmt.keySet();
		//iterating map
		for(double d:set) {
			System.out.println(d+"="+ministmt.get(d));
		}
	
		
	}
	

}
