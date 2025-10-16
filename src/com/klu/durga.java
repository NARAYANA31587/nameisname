package com.klu;

import java.util.Scanner;

public class durga {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int r,sum=0,m;
		m=n;
		while(n>0) {
			r=n%10;
			n=n/10;
			sum=sum+r;
		}
		System.out.println(sum);
		if(sum==n) {
			System.out.println("Perfect number");
		}else {
			System.out.println("Not perfect");
		}

	}

}
