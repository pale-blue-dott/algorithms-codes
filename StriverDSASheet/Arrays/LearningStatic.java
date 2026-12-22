class AccountWithSyncUsingJava{
	private static Account account = new Account();

	public int getHashCode(){
		return account.hashCode();
	}


}

class Account{
	private int accountId=108;
	private String accountHolder="Ramesh Sharma";

}

class LearningStatic{
	public static void main(String[] args){
		AccountWithSyncUsingJava accountSync =  new AccountWithSyncUsingJava();
		AccountWithSyncUsingJava accountSync1 = new AccountWithSyncUsingJava();

		System.out.println(accountSync.getHashCode());
		System.out.println(accountSync1.getHashCode());


	}
}