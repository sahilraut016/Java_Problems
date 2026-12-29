package Basic_Probleams;

import java.math.BigDecimal;
import java.util.Scanner;

public class Sum_of_Two_Numbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BigDecimal a =  sc.nextBigDecimal();
		BigDecimal b = sc.nextBigDecimal();
		BigDecimal c = a.add(b);
		System.out.println("Addition of 2 Numbers:- "+c);
		sc.close();
		
	}

}
