import java.util.Arrays;
import java.util.Scanner;

public class ArraysPractice {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		// TODO Auto-generated method stub
//		Ask the user for a size. Create an array of doubles.
		System.out.println("Size?");
		int size=in.nextInt();
		double[] nums =new double[size];
		double all=0;
//		Loop through and read in values for the elements of the array
		for(int x=0;x<size;x++) {
			nums[x]=in.nextDouble();
			all=all+nums[x];
		}
		Arrays.sort(nums);
		double ave=all/size;
//		Print out the max, the min, the average from the array.
		System.out.println("Max="+nums[size-1]+" Min="+nums[0]+" Average="+ave);
//		Sort the array.
//		Print out the elements in sorted order.
		for(int y=0;y<size;y++) {
			System.out.println(nums[y]);
		}

	}

}
