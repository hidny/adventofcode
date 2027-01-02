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

public class prob12b {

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
			
			int boards[][][][] = new int[numBoards2D/5][5][5][5];
			
			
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
			
			boolean boardFound[][][][] = new boolean[numBoards2D/5][5][5][5];
			
			for(int i=0; i<numbers.size(); i++) {
				int num = numbers.get(i);
				
				sopl("Next Number: " + num);
				
				for(int i2=0; i2<boardFound.length; i2++) {
					for(int j=0; j<5; j++) {
						for(int k=0; k<5; k++) {
							for(int m=0; m<5; m++)
							if(boards[i2][j][k][m] == num) {
								boardFound[i2][j][k][m] = true;
							}
						}
					}
				}
				
				int numBingos = getNumBingos(boardFound);
				
				if(numBingos >= 5) {
					sopl("Answer part 2: " + num + " (when i = " + i + ")");
					break;
				}
				
			}
			
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	public static int getNumBingos(boolean boardFound[][][][]) {
		
		int ret = 0;
		
		
		
		
		for(int i=0; i<boardFound.length; i++) {
			sopl("--------");
			sopl("--------");
			sopl("--------");
			sopl("--------");
			debugLines = 0;
			ret += getNumBingoboard(boardFound[i]);
			sopl("Num lines found: " + debugLines);
			//exit(1);
		}
		return ret;
	}
	
	public static int debugLines = 0;
	
	public static int getNumBingoboard(boolean boardFound[][][]) {
		int ret = 0;
		
		for(int i=0; i<5; i++) {
			for(int j=0; j<5; j++) {
				for(int k=0; k<5; k++) {
						
						//simple line:
						ret += isBingoLine(boardFound, i, j, k, i + 4, j, k);
						ret += isBingoLine(boardFound, i, j, k, i, j + 4, k);
						ret += isBingoLine(boardFound, i, j, k, i, j, k + 4);

						//2d diag
						ret += isBingoLine(boardFound, i, j, k, i + 4, j + 4, k);
						ret += isBingoLine(boardFound, i, j, k, i + 4, j, k + 4);
						ret += isBingoLine(boardFound, i, j, k, i, j + 4, k + 4);
						
						//2d backwards diag
						ret += isBingoLine(boardFound, i, j, k, i + 4, j - 4, k);
						ret += isBingoLine(boardFound, i, j, k, i + 4, j, k - 4);
						ret += isBingoLine(boardFound, i, j, k, i, j + 4, k - 4);
						
						//go through the center:
						ret += isBingoLine(boardFound, i, j, k, i + 4, j + 4, k + 4);
						ret += isBingoLine(boardFound, i, j, k, i + 4, j + 4, k - 4);
						ret += isBingoLine(boardFound, i, j, k, i + 4, j - 4, k + 4);
						ret += isBingoLine(boardFound, i, j, k, i + 4, j - 4, k - 4);
						
				}
			}
		}
		return ret;
	}

	public static int isBingoLine(boolean boardFound[][][], int i, int j, int k, int i2, int j2, int k2) {
		return isBingoLine(boardFound, i, j, k, i2, j2, k2, false);
	}
	
	public static int isBingoLine(boolean boardFound[][][], int i, int j, int k, int i2, int j2, int k2, boolean debug) {
		
		if(
				(i2 == 0 || i2 == 4 || i == i2)
				&& (j2 == 0 || j2 == 4 || j == j2)
				&& (k2 == 0 || k2 == 4 || k == k2)) {

			//sopl("Try line:");
			debugLines++;
			
			if(debug) {
				sopl("Bingo found:");
			}
			
			boolean goodSoFar = true;
			
			for(int m=0; m<5; m++) {
	
				int curi;
				int curj;
				int curk;
				
				if(i == i2) {
					curi = i;
					
				} else {
					//Do diag:
					if( i > 0) {
						curi = 4 - m;
					} else {
						curi = m;
					}
				}
				
				if(j == j2) {
					curj = j;
					
				} else {
					//Do diag:
					
					if( j > 0) {
						curj = 4 - m;
					} else {
						curj = m;
					}
				}
				
				if(k == k2) {
					curk = k;
					
				} else {
					//Do diag:
					
					if( k > 0) {
						curk = 4 - m;
					} else {
						curk = m;
					}
				}
				
				if(debug) {
					sopl(curi + "," + curj + "," + curk);
				}
				
				if( ! boardFound[curi][curj][curk]) {
					goodSoFar = false;
				}
			}
			
			if(goodSoFar) {
				sopl("BOOM!");
				if(debug == false) {
					isBingoLine(boardFound, i, j, k, i2, j2, k2, true);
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
