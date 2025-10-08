package Chapter3;

import java.util.Scanner;

public class Arrays {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number of Integers to store in the Numbers Array");
		int size=sc.nextInt();
		int x[]= new int[size];
		for(int i=0;i<size;i++) {
			System.out.println("Enter the Value For Integer "+(i+1)+": ");
			x[i]=sc.nextInt();
		}
		System.out.println("The Entered Numbers into the array are: ");
		for(int j=0;j<size;j++) {
			System.out.print(x[j]+" ");
		}
		
		int min=x[size-1];
		int max=x[size-1];
		for(int i=size-2;i>=0;i--) {
			if(x[i]<min) {
				min=x[i];
			} else {
				continue;
			}
		}
		for(int i=size-2;i>=0;i--) {
			if(x[i]>max) {
				max=x[i];
			} else {
				continue;
			}
		}
		System.out.println(" \n The Minimum Value in the Array is "+min);
		System.out.println(" The Maximum value in the array is "+ max);
		sc.close();
	}

}
