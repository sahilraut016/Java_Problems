package Basic_Probleams;

import java.math.BigDecimal;
import java.util.Scanner;

public class Circle_Area_and_Perimeter {
	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		BigDecimal radius  = sc.nextBigDecimal();
		 
		BigDecimal area = radius.multiply(radius).multiply(new BigDecimal(Math.PI));
		BigDecimal perimeter =  radius.multiply(new BigDecimal(2)).multiply(new BigDecimal(Math.PI));
		System.out.println("Area Of Circle: "+area);
		System.out.println("Perimeter Of Circle: "+perimeter);
		sc.close();
	}


}
