import java.util.Scanner;
public class Multiple2{
public static void main(String[] args){

	Scanner scanner = new Scanner(System.in);
	System.out.print("Enter an integer: ");
	int All = scanner.nextInt();

 if(All % 6 == 0 && All % 7 == 0){

System.out.println("The number " + All + " is a multiple of six or seven");

}

 

 
 
 else{

	System.out.println("The number " + All + " is not a multiple of six or seven");

}


}


}