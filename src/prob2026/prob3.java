package prob2026;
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

public class prob3 {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
			in = new Scanner(new File("in2026/prob2026in3.txt"));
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
				
				sopl(line);
			}

			int most = 0;
			int most2 = 0;
			int most3 = 0;
			long cur = 0L;
			ArrayList ints = new ArrayList<Integer>();
			for(int i=0; i<lines.size(); i++) {
				for(int j=0; j<lines.get(0).length(); j++) {
					
					for(int i2=i+1; i2<lines.size(); i2++) {
						
						for(int j2=j; j2<lines.get(0).length(); j2++) {
						
							//pos
							int down = i2 - i;
							//
							int side = j2 - j;
							
							
							int next1I = i + Math.abs(side);
							int next1J = j - down;
							
							int next2I = i2 + Math.abs(side);
							int next2J = j2 - down;
							/*if(lines.get(i).charAt(j) == '#'
									&& lines.get(i2).charAt(j2) == '#') {
								sopl(i + ", " + j);
								sopl(i2 + ", " + j2);
								sopl(next1I + ", " + next1J);
								sopl(next2I + ", " + next2J);
								sopl("-------");
							}*/
							
							if(next1I < lines.size() && next2I < lines.size() && next1J < lines.get(0).length() && next2J  < lines.get(0).length()
									
									&& next1J >=0 && next2J >= 0) {
								
								if(lines.get(i).charAt(j) == '#'
										&& lines.get(i2).charAt(j2) == '#'
										&& lines.get(next1I).charAt(next1J) == '#'
										&& lines.get(next2I).charAt(next2J) == '#') {
											cur++;
									

											sopl(i + ", " + j);
											sopl(i2 + ", " + j2);
											sopl(next1I + ", " + next1J);
											sopl(next2I + ", " + next2J);
											sopl("-------");
								}
							}
								
							
						}
					}	
				}
				
				
			}
			
			


			sopl("Answer: " + cur);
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
