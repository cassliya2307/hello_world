import java.util.Scanner;
public class BMI{

public static void main(String[] args){


Scanner scanner = new Scanner(System.in);
System.out.print("Enter weight in kilogram: ");
double weight = scanner.nextDouble();

System.out.print("Enter height in meters: ");
double height = scanner.nextDouble();

		double BMI = (weight / Math.pow(height , 2) * 703);
	System.out.print("Your body mass index is: " + BMI);







}



}