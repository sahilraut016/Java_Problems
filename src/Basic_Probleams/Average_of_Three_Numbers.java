package Basic_Probleams;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Average_of_Three_Numbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("How many numbers you want to average?");
		int n = sc.nextInt();
		BigDecimal result = new BigDecimal(0);
		for(int i = 0;i<n;i++) {
			BigDecimal a = sc.nextBigDecimal();
			result = result.add(a);
			}
		System.out.println("Average of "+n+" numbers is "+result.divide(new BigDecimal(n),2,RoundingMode.HALF_UP));
		sc.close();

	}

}
