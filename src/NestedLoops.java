import java.util.Arrays;
import java.util.Scanner;

public class NestedLoops {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		// TODO Auto-generated method stub
//		Read in 2 numbers
		int num1=in.nextInt();
		int num2=in.nextInt();
		int nums[]= {num1, num2};
		Arrays.sort(nums);
//		Create a multiplication table based on those.
//		Example: 2,6
//		x	2	3	4	5	6
//		2	4	6	8	10	12
//		3	6	9	12	15	18
//		4	8	12	16	20	24
//		5	10	15	20	25	30
//		6	12	18	24	30	36
		int o=0;
System.out.print("x");
	for(int x=1;x<=(nums[1]-nums[0]+2);x++) {
		for(int y=0;y<=(nums[1]-nums[0]);y++) {
			int n=(nums[0]+y)*x;
			System.out.print("\t"+n);
		}System.out.print("\r");
		int m=nums[0]+o;
		System.out.print(m);
		o++;
	}
	}

}
