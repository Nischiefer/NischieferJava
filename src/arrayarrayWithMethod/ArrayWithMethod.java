package arrayarrayWithMethod;

import java.util.Arrays;


public class ArrayWithMethod {

	
	/*
	 * #Array as Arguments
	 * 
	 * 	return_type method_name(data_type[] array){
	 * 
	 *  	}
	 *  
	 *  	#Array as return type
	 *  		data_type[] method_name(){
	 *  			return array;
	 *  			}
	 */
	public static void main(String[] args) {
		
		int[] data = {3,2,4,5,6,7,8};
		sum(data);
		
		int[] onums = getOddNumsFrom1to100();
		System.out.println(Arrays.toString(onums));
		
		
	}
	
	//array as arguments
	static void sum(int[] values) {
		int s= 0;
		for(int x: values) {
			s+=x;
			
		}
		System.out.println("Total: "+ s);
	}
	
	//array as a return type
	
	static int[] getOddNumsFrom1to100() {
		
		int[] odds = new int[50];
		int j=0;
		
		for(int i =1 ; i<=100;i++) {
			if (i%2!=0) {
				odds[j]=i;
				j++;
			}
		}
		return odds;
	}
}
