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

public class prob7c {

	//https://flipflop.slome.org/demo
	
	public static void main(String[] args) {
		Scanner in;
		try {
			
			
			in = new Scanner(new File("inflipflop2026/prob2026in7.txt"));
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
			
			String dirs = lines.get(0);
			
			ArrayList<String> coords = new ArrayList<String>();
			
			int maxCoord = -1;
			
			for(int i=2; i<lines.size(); i++) {
				
				coords.add(lines.get(i));
				
				String tokens[] = lines.get(i).split(",");
				int ci = pint(tokens[0]);
				int cj = pint(tokens[1]);
				
				if(Math.max(ci,  cj) > maxCoord) {
					maxCoord = Math.max(ci,  cj);
				}
			}
			
			int table[][];
			
			if(maxCoord < 10) {
				table = new int[10][10];
			} else {
				table = new int[30][30];
			}
			
			LinkedList<String> prevCoords = new LinkedList<String>();

			int curX = 0;
			int curY = 0;
			
			String curCoord = curX + ", " + curY;
			prevCoords.add(curCoord);
			
			int sushiIndex = 0;
			int eatItself = 0;
			
			for(int i=0; i<dirs.length() ; i++) {
				
				char dir = dirs.charAt(i);
				
				if(dir == '^') {
					curY++;
				} else if(dir == '>') {
					curX++;
				} else if(dir == 'v') {
					curY--;
				} else if(dir == '<') {
					curX--;
				} else {
					exit(1);
				}
				
				
				
				int cx = -1;
				int cy = -1;

				if(2 + sushiIndex < lines.size()) {

					String tokens[] = lines.get(2 + sushiIndex).split(",");
					
					cx = pint(tokens[0]);
					cy = pint(tokens[1]);
				}
				sopl(curX + ", " + curY + " vs " + cx + ", " + cy);
				
				
				if(cx == curX && cy == curY) {
					cur++;
					sushiIndex++;
				} else {
					prevCoords.remove();
					
				}
				
				curCoord = curX + ", " + curY;
				
				if(prevCoords.contains(curCoord)) {
					eatItself++;
					
					while(prevCoords.contains(curCoord)) {
						prevCoords.remove();
					}
					//Weird technicality:
					prevCoords.remove();

				}
				prevCoords.add(curCoord);
				
				
				for(int i2=0; i2<table.length; i2++) {
					for(int j2=0; j2<table[0].length; j2++) {
						curCoord = j2 + ", " + (table.length - 1 - i2);
						
						if(prevCoords.contains(curCoord)) {
							if(i2 == (table.length - 1 - curY) && j2 == curX) {
								sop("S");
							} else {
								sop("#");
							}
						} else {
							cx = -1;
							cy = -1;

							if(2 + sushiIndex < lines.size()) {

								String tokens[] = lines.get(2 + sushiIndex).split(",");
								
								cx = pint(tokens[0]);
								cy = pint(tokens[1]);
							}
							
							
							if(i2 == (table.length - 1 - cy) && j2 == cx) {
								sop("@");
							} else {
								sop(".");
							}
						}
						
						
					}
					sopl();
				}
				sopl();
				sopl();
			}
			
			for(int i=0; i<table.length; i++) {
				for(int j=0; j<table[0].length; j++) {
					curCoord = j + ", " + (table.length - 1 - i);
					
					if(prevCoords.contains(curCoord)) {
						sop("#");
					} else {
						sop(".");
					}
					
				}
				sopl();
			}
			sopl();

			sopl(prevCoords.size());
			sopl("Answer: " + ((prevCoords.size()) * eatItself));
			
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
