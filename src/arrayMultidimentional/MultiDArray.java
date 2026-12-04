package arrayMultidimentional;

public class MultiDArray {

	/*
	 *#syntax : 
	 *	data_type[][] array_name = new data_type[rows][columns];
	 */
	
	public static void main(String[] args) {
		int mat[][] = new int[2][2];
		
		//write data
		
		for( int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				mat[i][j] = 400;
			}
		}
		
		
		/*  
		 *   C0 C1
		 * R0[][]
		 * R1[][]
		 */
		//read data
		
		for(int i = 0;i<2;i++) {
			for (int j=0;j<2;j++) {
				System.out.print(mat[i][j]+ " ");
			}
			System.out.println();
		}
	}
	
}
