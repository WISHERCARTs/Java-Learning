//Name: Wish Nakthong
//ID: 6787074
//Section: 2


import java.util.ArrayList; import java.util.List;

public class Bank {
	//1.variable
	private ArrayList<BankAccount> accounts;
	//2.constructor
	public Bank(){
		accounts = new ArrayList<BankAccount>();
	}
	//3.methods
	//add an account to this bank
	public void addAccount(BankAccount a){
		accounts.add(a);
	}
	//gets the sum of the balances of all accounts in this bank
	public double getTotalBalance(){
		
		//**************** YOUR CODE HERE****************
		double totalbalance = 0;
        for (BankAccount account: accounts){
            totalbalance += account.getBalance(); // ดึงยอดเงินของแต่ละบัญชีแล้วบวกกัน
        }
		return totalbalance; //Return totalbalance ข้อมูลประเภท double 
		//*********************************************
	}
	//counts the number of bank account whose balance is at least given value.
	public int countBalanceAtLeast(double atLeast){
		
		//**************** YOUR CODE HERE****************
		int counts = 0; // ตัวแปรเก็บจำนวนบัญชีที่มีเงินมากกว่าหรือเท่ากับ atLeast
		
//		for (Type variable : collection) {
//		    // คำสั่งที่ต้องการดำเนินการกับค่าใน collection
//		}
		for (BankAccount account : accounts) { // วนลูปผ่านบัญชีทั้งหมด 
			if (account.getBalance() >= atLeast) { 	// เช็คว่า balance มากกว่าหรือเท่ากับ atLeast
				counts++; // เพิ่มจำนวนถ้าพบว่า balance >= atLeast
			}
		}
		return counts;
		//*********************************************
	}
	
	//finds a bank account with a given number
	public BankAccount find(int accountNumber){ 
		
		//**************** YOUR CODE HERE****************
		for (BankAccount account : accounts) { //ใช้ for-each loop วนลูปผ่าน accounts (ซึ่งเป็น ArrayList<BankAccount>)
			if (account.getAccountNumber() == accountNumber ) { // เช็คว่าหมายเลขบัญชีตรงกัน ใช้ == เพื่อเปรียบเทียบหมายเลขบัญชี (เพราะเป็น int)
				return account;
			}
		}
		return null;
		//*********************************************
	}
	
	//gets the bank account with the largest balance.
	public BankAccount getMax(){
		
		//**************** YOUR CODE HERE****************
		if (accounts.isEmpty()) { // accounts เป็น ArrayList<BankAccount> ที่เก็บรายการบัญชีธนาคาร
			return null; //เมธอด .isEmpty() return ค่าเป็น true ถ้าไม่มี acc
		}

		BankAccount maxAccount = accounts.get(0);  // ตั้งค่าบัญชีแรกเป็นบัญชีที่มีเงินมากที่สุดเริ่มต้น

		for (BankAccount account : accounts) {
			if (account.getBalance() > maxAccount.getBalance()){ // เช็คว่า balance มากกว่าปัจจุบันไหม
				maxAccount = account; // update บัญชีที่มีเงินมากที่สุด
			}
		}

		return maxAccount; // คืนค่าบัญชีที่มียอดเงินสูงสุด

		//*********************************************
	}
	
	
	//gets the bank account with the minimum balance.
	public BankAccount getMin(){
		
		//**************** YOUR CODE HERE****************
		if (accounts.isEmpty()) {
			return null;
		}

		BankAccount minAccount = accounts.get(0);

		for (BankAccount account : accounts) {
			if (account.getBalance() < minAccount.getBalance()) {
				minAccount = account;
			}
		}
		return minAccount;
		
		//*********************************************
	}
	
}