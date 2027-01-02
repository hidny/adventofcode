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

public class prob12a {

	//https://flipflop.slome.org/demo
	
	//"generated before hand" (should be before-hand I think).
	
	public static void main(String[] args) {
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

			int numBoards = 0;
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				String tokens[] = line.split(" ");
				if(line.equals("")) {
					numberStage = false;
					continue;
				}
				
				if(numberStage && tokens.length == 25) {
					numBoards++;
				}
			}
			
			int boards[][][] = new int[numBoards][5][5];
			
			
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
						boards[boardIndex][j / 5][j % 5] = pint(tokens[j]);
					}
					
					boardIndex++;
				}
				
			}
			
			if(boardIndex != boards.length) {
				sopl("Doh!" + boardIndex);
			}

			//boolean foundBingo[] = new boolean[boards.length];
			
			boolean boardFound[][][] = new boolean[numBoards][5][5];
			
			for(int i=0; i<numbers.size(); i++) {
				int num = numbers.get(i);
				
				for(int i2=0; i2<boardFound.length; i2++) {
					for(int j=0; j<5; j++) {
						for(int k=0; k<5; k++) {
							if(boards[i2][j][k] == num) {
								boardFound[i2][j][k] = true;
							}
						}
					}
				}
				
				int numBingos = getNumBingos(boardFound);
				
				if(numBingos >= 5) {
					sopl("Answer part 1: " + num);
					break;
				}
				
			}
			
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	public static int getNumBingos(boolean boardFound[][][]) {
		
		int ret = 0;
		
		for(int i=0; i<boardFound.length; i++) {
			ret += getNumBingoboard(boardFound[i]);
		}
		return ret;
	}
	
	public static int getNumBingoboard(boolean boardFound[][]) {
		int ret = 0;
		
		//HORI
		
		for(int i=0; i<boardFound.length; i++) {
			boolean goodSoFar = true;
			
			for(int j=0; j<boardFound[0].length; j++) {
				if(boardFound[i][j] == false) {
					goodSoFar = false;
					break;
				}
			}
			
			if(goodSoFar) {
				ret++;
			}
		}
		
		//VERT
		for(int j=0; j<boardFound[0].length; j++) {
			boolean goodSoFar = true;

			for(int i=0; i<boardFound.length; i++) {
				if(boardFound[i][j] == false) {
					goodSoFar = false;
					break;
				}
			}
			
			if(goodSoFar) {
				ret++;
			}
		}

		//DIAG1
		boolean goodSoFar = true;
		for(int i=0; i<boardFound.length; i++) {
			if(boardFound[i][i] == false) {
				goodSoFar = false;
				break;
			}
		}
		if(goodSoFar) {
			ret++;
		}
		
		
		//DIAG2
		goodSoFar = true;
		for(int i=0; i<boardFound.length; i++) {
			if(boardFound[i][boardFound.length - 1 - i] == false) {
				goodSoFar = false;
				break;
			}
		}
		if(goodSoFar) {
			ret++;
		}
		
		return ret;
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
