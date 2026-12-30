package ExceptionHandleing;

public class LoginPageException {

	public static void main(String[] args) {
		try {
			String username ="shiv";
			String password ="admin@123";
			System.out.println(username);
			System.out.println(password.length());
		} catch (NullPointerException e) {
			System.out.println("password can not be null");
		}

	}

}
