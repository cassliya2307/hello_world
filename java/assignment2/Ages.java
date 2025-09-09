import java.util.Scanner;
public class Ages{

public static void main(String[] args){

		Scanner scanner = new Scanner(System.in);

	System.out.print("Enter first name: ");
	String name1 = scanner.next();

	System.out.print("Enter second name: ");
	String name2 = scanner.next();

	System.out.print("Enter third name: ");
	String name3 = scanner.next();

	System.out.print("Enter age one: ");
	int age1 = scanner.nextInt();

	System.out.print("Enter age two: ");
	int age2 = scanner.nextInt();

	System.out.print("Enter age three: ");
	int age3 = scanner.nextInt();

	
if(age1>=age2 && age1>=age3){

System.out.printf("The oldest is %s ", name1);


}

if(age2>=age1 && age2>=age3){

System.out.printf("The oldest is %s ", name2);


}

if(age3>=age1 && age3>=age2){

System.out.printf("The oldest is %s ", name3);


}




if(age1<=age2 && age1<=age3){

System.out.printf("The youngest is %s ", name1);


}

if(age2<=age1 && age2<=age3){

System.out.printf("The youngest is %s ", name2);


}

if(age3<=age1 && age3<=age2){

System.out.printf("The youngest is %s ", name3);


}









}

}