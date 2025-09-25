package programs;

import java.util.Scanner;

public class DecimaltoOctal {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int dec=sc.nextInt();
	    String bin="";
	 System.out.println("enter the decimal number");
	 do
	 {
	 int r=dec%8;
	 bin=r+bin;
	 dec=dec/8;
	 }
	while(dec!=0);
	 System.out.println(bin);
	}

}


