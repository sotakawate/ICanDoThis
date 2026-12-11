import java.util.Scanner;

public class Operators {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		// TODO Auto-generated method stub
//		Have the user enter a number, like 22
		int num=in.nextInt();
		int num2=num;
//		Subtract one from it,  22 – 1 = 21
		num2=num2-1;
//		Multiply it with three. (21 x 3 = 63)
		num2=num2*3;
//		Add 12 to this number. (63 + 12 = 75)
		num2=num2+12;
//		Divide it with three. (75 / 3 = 25)
		num2=num2/3;
//		Now add 5 to the above number. (25 + 5 – 30)
		num2=num2+5;
//		Subtract the original number from the sum. (30 – 22 = 8)
		int num3=num2-num;
//		Print out the solution. It should be 8 no matter what they started with!
		System.out.println(num3);
	}

}
