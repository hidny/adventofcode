package flipflop2026;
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

public class prob8 {

	//https://flipflop.slome.org/demo
	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("inflipflop2026/prob2026in8.txt"));
			//in = new Scanner(new File("inflipflop2026/prob2026in8.txt"));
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
			ArrayList ints = new ArrayList<Integer>();

			int digits[] = new int[10];
			
			ArrayList<String> rules = new ArrayList<String>();
			
			HashSet<String> startHash = new HashSet<String>();
			
			ArrayList<String> symbols = new ArrayList<String>();
			
			HashMap<String, Integer> symbolToIndex = new HashMap<String, Integer>();
			
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				
				String tokens[] = line.split(" ");
				
				if(startHash.contains(tokens[0]) == false) {
					
					symbolToIndex.put(tokens[0], symbols.size());
					startHash.add(tokens[0]);
					
					rules.add(line);
					
					symbols.add(tokens[0]);
				}
				
			}
			
			int cur[] = new int[symbols.size()];
			
			cur[symbolToIndex.get("A")] = 1;
			cur[symbolToIndex.get("B")] = 1;
			
			
			for(int gen=0; gen<7; gen++) {
				
				int next[] = new int[symbols.size()];
				
				//TODO
				for(int i=0; i<rules.size(); i++) {
					
					String tokens[] = rules.get(i).split(" ");
					
					String start = tokens[0];
					
					long oldNum = cur[symbolToIndex.get(start)];
					
					for(int j=1; j<tokens.length; j++) {
						next[symbolToIndex.get(tokens[j])] += oldNum;
					}
					
					
				}
				
				cur = next;
			}
			
			
			long answer = 0L;
			
			for(int i=0; i<cur.length; i++) {
				answer += cur[i];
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
