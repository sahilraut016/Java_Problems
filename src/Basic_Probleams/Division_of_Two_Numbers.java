package Basic_Probleams;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Division_of_Two_Numbers {

	public static void main(String[] args) {
	try {
		Scanner sc = new Scanner(System.in);
		BigDecimal a =  sc.nextBigDecimal();
		BigDecimal b = sc.nextBigDecimal();
		BigDecimal c = a.divide(b,2,RoundingMode.HALF_UP);
		System.out.println("Dividation of 2 Numbers:- "+c);
		sc.close();
		
	} catch (Exception e) {
		System.out.println("Error MSG: -"+ e);
	}

	}

}
