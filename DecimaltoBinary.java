package programs;

import java.lang.reflect.Array;
import java.util.Scanner;

public class DecimaltoBinary {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
	
		int dec=sc.nextInt();
         String bin="";
		do
		{
			int r=dec/2;
			bin=r+bin;
			dec=dec%2;
			
		}
		while(dec!=0);
			System.out.println(bin);
		}
	}
	


