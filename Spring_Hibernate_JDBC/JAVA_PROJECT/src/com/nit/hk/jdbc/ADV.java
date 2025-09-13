package com.nit.hk.jdbc;

import java.util.Scanner;

public class ADV {
	public static int numOfExercises(int e,int[] arr) {
		int n = arr.length;
		int count=0;
		int i=0;
		int sum=0;
		
		while(sum>e&&i<n) {
			int j=1;
			sum+=arr[i];
			count++;
			if(sum<e&&j<2) {
				sum+=arr[i];
				count++;
				j++;
			}
			i++;
		}
		if(e-sum==0||e-sum<0) {
			return count;
		}
		
		return -1;
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter energy:");
		int e = sc.nextInt();
		System.out.println("enter array size:");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("enter elements in the array:");
		for(int i=0;i<n;i++) {
			System.out.println("enter the element-"+i+":");
			arr[i]=sc.nextInt();
		}
		
		System.out.println(numOfExercises(e,arr));
		
	
	}
}
 