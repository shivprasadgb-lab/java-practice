package ExceptionHandleing;

public class AccountCreation { 
	public static void main (String[] args) {
	try {
		System.out.println("account creation started. Please Enter valid details of user.");
		int accno=12345;
		String accname="";
		if (accname == null || accname.isEmpty()) {
			throw new Exception("Account name is missing");
		}
		System.out.println("account created with name & account number : "+ accno +" " + accname );
	} catch(Exception e) {
		System.out.println("account creation failed :" + e.getMessage());
	} finally {
		System.out.println("Application closed please re-login");
	}	
}}