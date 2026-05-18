package exceptionHandlinggg;

//-------------------------------------------------------------------------------------------------------------------------------------------------

// USER DEFINED EXCEPTION 

class InvalidAgeException extends Exception{
	 InvalidAgeException (String message){
		 super(message);
	 }
 }
	 
//---------------------------------------------------------------------------------------------------------------------------------------------------
	 
	 
public class Age_User_Exception {

	public static void main(String[] args) {
		try {
			checkAge(17);
		}
		catch(InvalidAgeException a) {
			System.out.println(a.getMessage());
		}

	}
	  
	public static void checkAge(int age) throws InvalidAgeException{
		if(age<18) {
			throw new InvalidAgeException("Age not valid "); //explicit elimination of an exception
		}
		else {
			System.out.println("Eligible");
		}
	}

}
