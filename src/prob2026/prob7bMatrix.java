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
			in = new Scanner(new File("in2026/prob2026in0.txt"));
			//in = new Scanner(new File("in2026/prob2026in7.txt"));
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

			int most = 0;
			int most2 = 0;
			int most3 = 0;
			long cur = 0L;
			ArrayList ints = new ArrayList<Integer>();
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
				varToIndex.put((String)array[i] + ",x", 2*i);
				varToIndex.put((String)array[i] + ",y", 2*i + 1);
				
				sopl((String)array[i] + " -> " + 2*i);
			}
			
			// + 1 for the answer column...
			Fraction matrix[][] = new Fraction[2 * lines.size()][2 * array.length + 1];
			
			for(int i=0; i<matrix.length; i++) {
				for(int j=0; j<matrix[0].length; j++) {
					matrix[i][j] = Fraction.ZERO;
				}
			}
			
			
			int LAST_COLUMN = matrix[0].length - 1;
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				String tokens[] = line.split(" ");

				String lhs = tokens[0];
				listVars.add(lhs);
				
				if(line.contains("is at")) {
					
					int dx = pint(tokens[3].split(",")[0]);
					int dy = pint(tokens[3].split(",")[1]);
					
					matrix[2*i][varToIndex.get(lhs + ",x")] = Fraction.ONE;
					matrix[2*i][LAST_COLUMN] = new Fraction(dx, 1);
					

					matrix[2*i+1][varToIndex.get(lhs + ",y")] = Fraction.ONE;
					matrix[2*i+1][LAST_COLUMN] = new Fraction(dy, 1);
					
				} else if(line.contains(" from ")) {
					
					int dx = pint(tokens[2].split(",")[0]);
					int dy = pint(tokens[2].split(",")[1]);
					
					
					String rhs = tokens[tokens.length -1];
					listVars.add(rhs);
					
					matrix[2*i][varToIndex.get(lhs + ",x")] = Fraction.ONE;
					matrix[2*i][varToIndex.get(rhs + ",x")] = new Fraction(-1, 1);
					matrix[2*i][LAST_COLUMN] = new Fraction(dx, 1);
					

					matrix[2*i+1][varToIndex.get(lhs + ",y")] = Fraction.ONE;
					matrix[2*i+1][varToIndex.get(rhs + ",y")] = new Fraction(-1, 1);
					matrix[2*i+1][LAST_COLUMN] = new Fraction(dy, 1);
					
				} else if(line.contains("is between")) {
					
					String X = tokens[3];
					String Y = tokens[5];
					
					matrix[2*i][varToIndex.get(lhs + ",x")] = new Fraction(-2, 1);
					matrix[2*i][varToIndex.get(X + ",x")] = Fraction.ONE;
					matrix[2*i][varToIndex.get(Y + ",x")] = Fraction.ONE;
					matrix[2*i][LAST_COLUMN] = Fraction.ZERO;
					

					matrix[2*i+1][varToIndex.get(lhs + ",y")] = new Fraction(-2, 1);
					matrix[2*i+1][varToIndex.get(X + ",y")] = Fraction.ONE;
					matrix[2*i+1][varToIndex.get(Y + ",y")] = Fraction.ONE;
					matrix[2*i+1][LAST_COLUMN] = Fraction.ZERO;
				}
			}

			sopl();

			sopl();
			sopl("Start solve!");
			if(matrix.length < 100) {
				for(int i=0; i<matrix.length; i++) {
					for(int j=0; j<matrix[0].length; j++) {
						sop(matrix[i][j] + "    ");
					}
					sopl();
				}
			}
			//Fraction solved[] = Matrix.solveMatrixSlow(matrix);
			
			Fraction solved[][] = Matrix.getRowEchelonForm(matrix);
			solved = Matrix.getReducedRowEchelonForm(solved);
			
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
			
			String answer = "";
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
					if(relevantJ % 2 == 0) {
						sopl(array[relevantJ/2] + ".x -> " + Fraction.divide( solved[i][LAST_COLUMN], solved[i][relevantJ]));
						
					} else {
						sopl(array[relevantJ/2] + ".y -> " + Fraction.divide( solved[i][LAST_COLUMN], solved[i][relevantJ]));
						
						
					}
					

					if(array[relevantJ/2].equals("X")) {
						answer += Fraction.divide( solved[i][LAST_COLUMN], solved[i][relevantJ]) + ",";
					}
				}
			}
			
			sopl("Answer: " + answer);
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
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
