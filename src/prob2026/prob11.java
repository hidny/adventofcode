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

public class prob11 {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("in2026/prob2026in11.txt"));
			in = new Scanner(new File("in2026/prob2026in0.txt"));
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
			
			HashMap<String, String> vars = new HashMap<String, String>();
			
			long acc = 31011504552022L;
			
			sopl();
			sopl();
			sopl();
			sopl();
			sopl();
			for(int pc=0; pc<lines.size(); pc++) {
				
				sopl(lines.get(pc));
				String tokens[] = lines.get(pc).split(" ");
				
				boolean go = false;
				
				if(tokens.length == 9) {
					
					boolean gt = true;
					
					if(tokens[7].equals("<")) {
						gt = false;
					}
					
					if(tokens[6].equals("acc")) {
						
						if(gt && acc > plong(tokens[8])) {
							go = true;
						} else if(!gt && acc < plong(tokens[8])) {
							go = true;
						}
					} else {
						
						if(gt && plong(tokens[6]) > acc) {
							go = true;
						} else if(!gt && plong(tokens[6]) < acc) {
							go = true;
						}
					}
					
				}
				
				if(go || tokens.length == 5) {
					
					long sum = 0;
					
					if(tokens[2].equals("acc")) {
						sum = acc;
					} else {
						sum = plong(tokens[2]);
					}
					
					long multFactor = 1;
					
					if(tokens[3].equals("-")) {
						multFactor = -1;
					}
					

					if(tokens[4].equals("acc")) {
						sum += multFactor * acc;
					} else {
						sum += multFactor*plong(tokens[4]);
					}
					
					acc = sum;
				} else {
					sopl("skip");
				}
				
				sopl(acc);
				sopl();
				
			}

			sopl("Answer: " + acc);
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
