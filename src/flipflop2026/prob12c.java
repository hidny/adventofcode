package flipflop2026;
import java.io.File;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import number.IsNumber;
import utils.Mapping;
import utils.Sort;

public class prob12c {

	//https://flipflop.slome.org/demo
	
	//"generated before hand" (should be before-hand I think).
	
	public static void main(String[] args) {
		sopl("Start");
		Scanner in;
		try {
			//in = new Scanner(new File("inflipflop2026/prob2026in0.txt"));
			in = new Scanner(new File("inflipflop2026/prob2026in12.txt"));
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
			int table342[] = new int[LIMIT];
			
			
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

			int digits[] = new int[10];
			
			ArrayList<Integer> numbers = new ArrayList<Integer>();
			
			boolean numberStage = true;

			int numBoards2D = 0;
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				String tokens[] = line.split(" ");
				if(line.equals("")) {
					numberStage = false;
					continue;
				}
				
				if(numberStage && tokens.length == 25) {
					numBoards2D++;
				}
			}
			
			int boards[][][][] = new int[5][5][5][5];
			
			
			numberStage = true;
			
			int boardIndex= 0;
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				String tokens[] = line.split(" ");
				if(line.equals("")) {
					numberStage = false;
					continue;
				}
				
				if(numberStage) {
				
					for(int j=0; j<tokens.length; j++) {
						numbers.add(pint(tokens[j]));
					}
				} else {
					
					if(tokens.length != 25) {
						sopl("Doh!");
						exit(1);
					}
					
					for(int j=0; j<tokens.length; j++) {
						boards[boardIndex / 5][boardIndex % 5][j / 5][j % 5] = pint(tokens[j]);
					}
					
					boardIndex++;
				}
				
			}
			
			if(boardIndex != boards.length) {
				sopl("Doh!" + boardIndex);
			}

			//boolean foundBingo[] = new boolean[boards.length];
			
			boolean boardFound[][][][] = new boolean[5][5][5][5];
			
			for(int numIndex=0; numIndex<numbers.size(); numIndex++) {
				int num = numbers.get(numIndex);
				
				sopl("Next Number: " + num);
				
				for(int i=0; i<boardFound.length; i++) {
					for(int j=0; j<5; j++) {
						for(int k=0; k<5; k++) {
							for(int m=0; m<5; m++)
							if(boards[i][j][k][m] == num) {
								boardFound[i][j][k][m] = true;
							}
						}
					}
				}
				
				int numBingos = getNumBingoboard(boardFound);
				
				if(numBingos >= 5) {
					sopl("Answer part 2: " + num + " (when numIndex = " + numIndex + ")");
					break;
				}
				
			}
			
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	
	public static int debugLines = 0;
	
	public static int getNumBingoboard(boolean boardFound[][][][]) {
		int ret = 0;
		
		//This is hilariously sloppy code that I should clean up, but I'm too lazy.
		
		for(int i=0; i<5; i++) {
			for(int j=0; j<5; j++) {
				for(int k=0; k<5; k++) {
					for(int m=0; m<5; m++) {
						
						//simple line:
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j, k, m);
						ret += isBingoLine(boardFound, i, j, k, m, i, j + 4, k, m);
						ret += isBingoLine(boardFound, i, j, k, m, i, j, k + 4, m);
						ret += isBingoLine(boardFound, i, j, k, m, i, j, k, m + 4);

						//2d diag
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j + 4, k, m);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j, k + 4, m);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j, k, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i, j + 4, k + 4, m);
						ret += isBingoLine(boardFound, i, j, k, m, i, j + 4, k, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i, j, k + 4, m + 4);
						

						//2d backwards diag
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j - 4, k, m);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j, k - 4, m);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j, k, m - 4);
						ret += isBingoLine(boardFound, i, j, k, m, i, j + 4, k - 4, m);
						ret += isBingoLine(boardFound, i, j, k, m, i, j + 4, k, m - 4);
						ret += isBingoLine(boardFound, i, j, k, m, i, j, k + 4, m - 4);

						//3rd diag... (3 axis going diag, and 1 not)
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j + 4, k + 4, m);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j + 4, k - 4, m);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j - 4, k + 4, m);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j - 4, k - 4, m);

						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j + 4, k, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j + 4, k, m - 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j - 4, k, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j - 4, k, m - 4);
						
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j, k + 4, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j, k + 4, m - 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j, k - 4, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j, k - 4, m - 4);
						
						ret += isBingoLine(boardFound, i, j, k, m, i, j + 4, k + 4, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i, j + 4, k + 4, m - 4);
						ret += isBingoLine(boardFound, i, j, k, m, i, j + 4, k - 4, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i, j + 4, k - 4, m - 4);


						//4th diag...
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j + 4, k + 4, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j + 4, k + 4, m - 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j + 4, k - 4, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j + 4, k - 4, m - 4);

						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j - 4, k + 4, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j - 4, k + 4, m - 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j - 4, k - 4, m + 4);
						ret += isBingoLine(boardFound, i, j, k, m, i + 4, j - 4, k - 4, m - 4);
						
						
					}
				}
			}
		}
		return ret;
	}

	public static int isBingoLine(boolean boardFound[][][][], int i, int j, int k, int m, int i2, int j2, int k2, int m2) {
		return isBingoLine(boardFound, i, j, k, m, i2, j2, k2, m2, false);
	}
	
	public static int isBingoLine(boolean boardFound[][][][], int i1, int j1, int k1, int m1, int i2, int j2, int k2, int m2, boolean debug) {
		
		if(
				(i2 == 0 || i2 == 4 || i1 == i2)
				&& (j2 == 0 || j2 == 4 || j1 == j2)
				&& (k2 == 0 || k2 == 4 || k1 == k2)
				&& (m2 == 0 || m2 == 4 || m1 == m2)) {

			//sopl("Try line:");
			debugLines++;
			
			if(debug) {
				sopl("Bingo found:");
			}
			
			boolean goodSoFar = true;
			
			for(int b=0; b<5; b++) {
	
				int curi;
				int curj;
				int curk;
				int curm;
				
				if(i1 == i2) {
					curi = i1;
					
				} else {
					//Do diag:
					if( i1 > 0) {
						curi = 4 - b;
					} else {
						curi = b;
					}
				}
				
				if(j1 == j2) {
					curj = j1;
					
				} else {
					//Do diag:
					
					if( j1 > 0) {
						curj = 4 - b;
					} else {
						curj = b;
					}
				}
				
				if(k1 == k2) {
					curk = k1;
					
				} else {
					//Do diag:
					
					if( k1 > 0) {
						curk = 4 - b;
					} else {
						curk = b;
					}
				}
				
				if(m1 == m2) {
					curm = m1;
					
				} else {
					//Do diag:
					
					if( m1 > 0) {
						curm = 4 - b;
					} else {
						curm = b;
					}
				}
				
				if(debug) {
					sopl(curi + "," + curj + "," + curk);
				}
				
				if( ! boardFound[curi][curj][curk][curm]) {
					goodSoFar = false;
				}
			}
			
			if(goodSoFar) {
				sopl("BOOM!");
				if(debug == false) {
					isBingoLine(boardFound, i1, j1, k1, m1, i2, j2, k2, m2, true);
				}
				return 1;
			} else {
				return 0;
			}
		} else {
			return 0;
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
