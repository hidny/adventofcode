package utilsPE;

public class Matrix {
	
	//TODO: copy it back to project euler
	//You fixed a bug in it
	//Or... nah
	
	//START OF MATRIX FUNCTIONS:
			public static Fraction[] solveMatrixSlow(Fraction matrix[][]) {
				Fraction result[][] = hardCopyMatrix(matrix);
				//result = getRowEchelonForm(result);
				result = getReducedRowEchelonForm(result);
				
				Fraction answer[] = new Fraction[result.length];
				
				for(int i=0; i<answer.length; i++) {
					answer[i] = result[i][result[0].length - 1];
				}
				
				return answer;
			}
			
			private static Fraction[][] hardCopyMatrix(Fraction matrix[][]) {
				Fraction copy[][] = new Fraction[matrix.length][matrix[0].length];
				for(int i=0; i<matrix.length; i++) {
					for(int j=0; j<matrix[0].length; j++) {
						copy[i][j] = matrix[i][j];
					}
				}
				
				return copy;
			}
			
			public static Fraction[][] getReducedRowEchelonForm(Fraction matrix[][]) {
				Fraction result[][] = hardCopyMatrix(matrix);
				
				
				OUTER_LOOP:
				for(int i=0, curPivotColIndex = 0; i<result.length  && curPivotColIndex<result[0].length; i++, curPivotColIndex++) {
					
					if(result.length > 500 && i % 50 == 0) {
						System.out.println("Matrix solver running and slow...");
						System.out.println("In getRowEchelonForm and up to row: " + i + " out of " + result.length);
						System.out.println("");
					}
					
					boolean foundPivot = false;
					while(foundPivot == false) {
						
						//Make sure the pivot? is non zero...
						if(result[i][curPivotColIndex].compareTo(Fraction.ZERO) == 0) {
							
							for(int i2=i+1; i2<result.length; i2++) {
								
								if(result[i2][curPivotColIndex].compareTo(Fraction.ZERO) != 0) {
									foundPivot = true;
									swapRows(result, i, i2);
									break;
								}
							}
						} else {
							foundPivot = true;
						}
						
						if(foundPivot == false) {
							
							curPivotColIndex++;
							
							if(curPivotColIndex >= result[0].length) {
								System.out.println("BREAK OUTER");
								break OUTER_LOOP;
							}
						}
					}
					
					
					Fraction pivot = result[i][curPivotColIndex];
					
					if(pivot.compareTo(Fraction.ZERO) != 0) {
						result[i] = multiplyRow(result[i], Fraction.divide(Fraction.ONE, pivot));
					
						for(int i2=0; i2<result.length; i2++) {
							if(i == i2) {
								continue;
							}
							result[i2] = addRows(result[i2], multiplyRow(result[i], Fraction.mult(new Fraction(-1, 1), result[i2][curPivotColIndex])));
						}
					} else {
						System.out.println("ERROR: no pivot found!");
						System.exit(1);
					}
				}
				
				return result;
			}
			
			
			private static Fraction[] multiplyRow(Fraction matrix[], Fraction mult) {
				Fraction ret[] = new Fraction[matrix.length];
				
				for(int i=0; i<ret.length; i++) {
					ret[i] = Fraction.mult(matrix[i], mult);
				}
				return ret;
			}

			private static Fraction[] addRows(Fraction row1[], Fraction row2[]) {
				Fraction ret[] = new Fraction[row1.length];
				for(int i=0; i<row1.length; i++) {
					ret[i] = Fraction.plus(row1[i], row2[i]);
				}
				return ret;
			}
			
			private static void swapRows(Fraction matrix[][], int i, int j) {
				Fraction tempRow[];
				tempRow = matrix[i];
				matrix[i] = matrix[j];
				matrix[j] = tempRow;
			}
			
			public static void printMatrix(Fraction matrix[][]) {
				for(int i=0; i<matrix.length; i++) {
					for(int j=0; j<matrix[0].length; j++) {
						System.out.print(matrix[i][j] + "   ");
					}
					System.out.println();
				}
			}
			//END OF MATRIX FUNCTIONS
}
