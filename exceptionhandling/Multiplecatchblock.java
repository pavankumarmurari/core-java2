package exceptionhandling;

public class Multiplecatchblock {
	public static void main(String[] args) {
		try {
			System.out.println(10/0);
			int arr[]= {10,20,30,40};
			System.out.println(arr[5]);
		}
		catch(ArithmeticException e) {
			System.out.println("Arithmetic Exception");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		catch(Exception e) {
			System.out.println("General Error");
		}
	}
}
