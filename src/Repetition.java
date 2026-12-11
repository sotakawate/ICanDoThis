import java.util.Random;
public class Repetition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Use a random number generator, pick three digits from 0-9.
//		Repeatedly pick 3-digit numbers until you have the same number as the original 3.
//		Count how many repetitions you needed to do and print out the result.
		Random rnd=new Random();
		int num1 = rnd.nextInt(10);
		int num2 = rnd.nextInt(10);
		int num3 = rnd.nextInt(10);
		String nums1=""+num1+num2+num3;
		String nums2="";
		int x=0;
		while (!nums1.equals(nums2)) {
			int num4 = rnd.nextInt(10);
			int num5 = rnd.nextInt(10);
			int num6 = rnd.nextInt(10);
			nums2=""+num4+num5+num6;
			x++;
		}
		System.out.println(x);



	}

}
