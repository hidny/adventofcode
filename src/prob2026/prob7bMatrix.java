package prob2026;
import java.io.File;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import number.IsNumber;
import utils.Mapping;
import utils.Sort;
import utilsPE.Fraction;
import utilsPE.Matrix;

public class prob7bMatrix {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
			in = new Scanner(new File("in2026/prob2026in7.txt"));
			int numTimes = 0;
			 
			int count = 0;
			boolean part2 = false;
			String line = "";

			LinkedList queue = new LinkedList();
			Stack stack = new Stack();
			HashSet set = new HashSet();
			
			
			Hashtable<Long, Integer> trail = new Hashtable<Long, Integer>();
			
			ArrayList <String>lines = new ArrayList<String>();
			
			
			int LIMIT = 20000;
			boolean table342[][] = new boolean[LIMIT][LIMIT];
			
			
			//dir: 0 up
			//1 right
			//2 down
			//3 left
			
			while(in.hasNextLine()) {
				line = in.nextLine();
				lines.add(line);
				
			}

			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);

				sopl("line:");
				sopl(line);
				
				
			}
			
			HashSet<String> listVars = new HashSet<String>();
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				String tokens[] = line.split(" ");

				String lhs = tokens[0];
				listVars.add(lhs);
				
				if(line.contains("is at")) {
					//pass
					
				} else if(line.contains(" from ")) {
					String rhs = tokens[tokens.length -1];
					listVars.add(rhs);
					
				} else if(line.contains("is between")) {
					
					sopl(line);
					String X = tokens[3];
					String Y = tokens[5];

					listVars.add(X);
					listVars.add(Y);
				}
			}
			
			Object array[] = listVars.toArray();
			
			HashMap<String, Integer> varToIndex = new HashMap<String, Integer>();
			
			for(int i=0; i<array.length; i++) {
				varToIndex.put((String)array[i], i);
				
				//sopl((String)array[i] + " -> " + i);
			}
			
			// + 1 for the answer column...
			Fraction matrixX[][] = new Fraction[lines.size()][array.length + 1];
			Fraction matrixY[][] = new Fraction[lines.size()][array.length + 1];
			
			for(int i=0; i<matrixX.length; i++) {
				for(int j=0; j<matrixX[0].length; j++) {
					matrixX[i][j] = Fraction.ZERO;
					matrixY[i][j] = Fraction.ZERO;
				}
			}
			
			
			int LAST_COLUMN = matrixX[0].length - 1;
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				String tokens[] = line.split(" ");

				String lhs = tokens[0];
				listVars.add(lhs);
				
				if(line.contains("is at")) {
					
					int dx = pint(tokens[3].split(",")[0]);
					
					matrixX[i][varToIndex.get(lhs)] = Fraction.ONE;
					matrixX[i][LAST_COLUMN] = new Fraction(dx, 1);
					

					int dy = pint(tokens[3].split(",")[1]);
					matrixY[i][varToIndex.get(lhs)] = Fraction.ONE;
					matrixY[i][LAST_COLUMN] = new Fraction(dy, 1);
					
				} else if(line.contains(" from ")) {
					
					int dx = pint(tokens[2].split(",")[0]);
					int dy = pint(tokens[2].split(",")[1]);
					
					
					String rhs = tokens[tokens.length -1];
					listVars.add(rhs);
					
					matrixX[i][varToIndex.get(lhs)] = Fraction.ONE;
					matrixX[i][varToIndex.get(rhs)] = new Fraction(-1, 1);
					matrixX[i][LAST_COLUMN] = new Fraction(dx, 1);
					

					matrixY[i][varToIndex.get(lhs)] = Fraction.ONE;
					matrixY[i][varToIndex.get(rhs)] = new Fraction(-1, 1);
					matrixY[i][LAST_COLUMN] = new Fraction(dy, 1);
					
				} else if(line.contains("is between")) {
					
					String X = tokens[3];
					String Y = tokens[5];
					
					matrixX[i][varToIndex.get(lhs)] = new Fraction(-2, 1);
					matrixX[i][varToIndex.get(X)] = Fraction.ONE;
					matrixX[i][varToIndex.get(Y)] = Fraction.ONE;
					matrixX[i][LAST_COLUMN] = Fraction.ZERO;
					

					matrixY[i][varToIndex.get(lhs)] = new Fraction(-2, 1);
					matrixY[i][varToIndex.get(X)] = Fraction.ONE;
					matrixY[i][varToIndex.get(Y)] = Fraction.ONE;
					matrixY[i][LAST_COLUMN] = Fraction.ZERO;
				}
			}

			sopl();

			sopl();
			sopl("Start solve!");
			if(matrixX.length < 100) {
				for(int i=0; i<matrixX.length; i++) {
					for(int j=0; j<matrixX[0].length; j++) {
						sop(matrixX[i][j] + "    ");
					}
					sopl();
				}
			}
			//Fraction solved[] = Matrix.solveMatrixSlow(matrix);
			
			//TOOD: solve X:
			
			double answerX = solveMatrix(matrixX, "X", array);
			double answerY = solveMatrix(matrixY, "X", array);
			
			sopl("Answer: " + answerX + ","+ answerY);
			
			int answerXI = (int)answerX;
			int answerYI = (int)answerY;
			sopl("Answer without \".0\" at end: " + answerXI + ","+ answerYI);
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	public static double solveMatrix(Fraction matrix[][], String labelTarget, Object array[]) {
		
		int LAST_COLUMN = matrix[0].length - 1;
		
		Fraction solved[][] = Matrix.getReducedRowEchelonForm(matrix);
		//solved = Matrix.getReducedRowEchelonForm(solved);
		
		sopl("Row reduced:");

		if(matrix.length < 100) {
			for(int i=0; i<solved.length; i++) {
				for(int j=0; j<solved[0].length; j++) {
					sop(solved[i][j] + "    ");
				}
				sopl();
			}
			
			for(int i=0; i<array.length; i++) {
				sopl(i + " -> " + array[i]);
			}
			sopl();
		}
		
		double answer = 0.0;
		
		sopl(array.length + " vs " + solved.length);
		
		for(int i=0; i<solved.length; i++) {

			int relevantJ = -1;
			int numFound = 0;
			
			for(int j=0; j<solved[0].length - 1; j++) {
				if(solved[i][j].compareTo(Fraction.ZERO) != 0) {
					relevantJ = j;
					numFound++;
				}
			}
			
			if(numFound == 1) {
				sopl(array[relevantJ] + " -> " + Fraction.divide( solved[i][LAST_COLUMN], solved[i][relevantJ]));
					
				

				if(array[relevantJ].equals(labelTarget)) {
					answer = Fraction.divide( solved[i][LAST_COLUMN], solved[i][relevantJ]).getDecimalFormat();
				}
			}
		}
		
		
		return answer;
		
	}

	public static void sop(Object a) {
		System.out.print(a.toString());
	}
	public static void sopl(Object a) {
		System.out.println(a.toString());
	}

	public static void sopl() {
		System.out.println();
	}
	
	public static int pint(String s) {
		if (IsNumber.isNumber(s)) {
			return Integer.parseInt(s);
		} else {
			sop("Error: (" + s + ") is not a number");
			return -1;
		}
	}
	

	public static long plong(String s) {
		if (IsNumber.isLong(s)) {
			return Long.parseLong(s);
		} else {
			sop("Error: (" + s + ") is not a number");
			return -1;
		}
	}
	
	public static void exit() {
		exit(0);
	}
	public static void exit(int code) {
		sop("Exit with code " + code);
		
		System.exit(code);
	}
	
	public static int[][] getIntTable(ArrayList<String> lines) {
		int grid[][] = new int[lines.size()][lines.get(0).length()];
		
		for(int i=0; i<lines.size(); i++) {
			
			for(int j=0; j<grid[0].length; j++) {
				if(lines.get(i).charAt(j) == '.') {
					grid[i][j] = -1;
				} else {
					grid[i][j] = (int)(lines.get(i).charAt(j) - '0');
				}
			}
		}
		
		return grid;
	}
	

	public static char[][] getCharTable(ArrayList<String> lines) {
		char grid[][] = new char[lines.size()][lines.get(0).length()];
		
		for(int i=0; i<lines.size(); i++) {
			
			for(int j=0; j<grid[0].length; j++) {
				grid[i][j] = lines.get(i).charAt(j);

			}
		}
		
		return grid;
	}

}
