package Basic_Probleams;

import java.math.BigDecimal;
import java.util.Scanner;

public class Multiplication_Table {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BigDecimal a =  sc.nextBigDecimal();
		for(BigDecimal i = BigDecimal.ONE ; i.compareTo(BigDecimal.TEN)<=0;i= i.add(BigDecimal.ONE)) {
			System.out.println(a+"*"+i+"="+a.multiply(i));
		}
		System.out.println("Multiplication Table of "+a);
		sc.close();

	}

}
