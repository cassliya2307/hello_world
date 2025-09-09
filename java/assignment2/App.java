import java.util.Scanner;
public class App{

public static void main(String[] args){


	Scanner scanner = new Scanner(System.in);

	System.out.print("Enter your name: ");
	String name = scanner.nextLine();


	System.out.print("Enter your age: ");
	int age = scanner.nextInt();

	System.out.print("How are you feeling (happy,sad,excited,tired): ");
	String mood = scanner.next();


	System.out.print("Pick a number from 1 to 10: ");
	int guess = scanner.nextInt();

	System.out.print("Do you want a suggestion for the day (yes/no): ");
	String suggest = scanner.next();
	
	System.out.println("Hello " + name);

	

	if(age<13){
		System.out.println("You're a young explorer!");

}

	else if(age>=13 && age<=19){
		System.out.println("Teen life is fun,enjoy it!");

}

	else if(age>=20 && age<=59){
		System.out.println("Adulting can be challenging stay strong!");

}


	else if(age>=60){
		System.out.println("Wisdom looks good on you!");

}






	if(mood.equals("happy")){
		System.out.println("Go out and play a sport you like!");

}

	else if(mood.equals("excited")){
	System.out.println("Share your excitement by helping someone!");

}

	else if(mood.equals("sad")){
System.out.println("Take a short walk outside and get some fresh air");

}


	else if(mood.equals("tired")){
		System.out.println("Have a short nap or rest to recharge");

}


	if(guess == 7){
		System.out.println("Congratulations you're correct!");

}

	else{
		System.out.println("Try again next time");


}


	



	if(suggest.equals("yes") && mood.equals("happy")){

		System.out.print("Go out and play a sport you like!"
);
		


}
     

	else if(suggest.equals("no")){
		System.out.print("Okay,that's fine");
		

}


	



}

}