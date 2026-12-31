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

public class prob8c {

	//https://flipflop.slome.org/demo
	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("inflipflop2026/prob2026in0.txt"));
			in = new Scanner(new File("inflipflop2026/prob2026in8.txt"));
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
			
			
			
			HashMap<String, Integer> symbolToIndex = new HashMap<String, Integer>();
			
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				
				String tokens[] = line.split(" ");
				
				for(int j=0; j<tokens.length; j++) {
					
					if(symbolToIndex.containsKey(tokens[j]) == false) {

						int curSize = symbolToIndex.size();
						symbolToIndex.put(tokens[j], symbolToIndex.size());
					}
				}
				
				
			}
			
			long cur[] = new long[symbolToIndex.size() * symbolToIndex.size()];
			
			cur[getPairIndex("A", "B", symbolToIndex)] = 1;
			
			for(int gen=0; gen<21; gen++) {
				
				long next[] = new long[cur.length];
				
				//TODO
				for(int i=0; i<lines.size(); i++) {
					
					String tokens[] = lines.get(i).split(" ");
					
					String oldPair1 = tokens[0];
					String oldPair2 = tokens[1];
					
					long oldNum = cur[getPairIndex(oldPair1, oldPair2, symbolToIndex)];
					
					int newIndexFirst = getPairIndex(tokens[0], tokens[2], symbolToIndex);
					
					next[newIndexFirst] += oldNum;

					int newIndexLast = getPairIndex(tokens[tokens.length - 1], tokens[1], symbolToIndex);
					
					next[newIndexLast] += oldNum;
					
					for(int j=2; j<tokens.length - 1; j++) {
						int nextPairIndex =  getPairIndex(tokens[j], tokens[j+1], symbolToIndex);
						next[nextPairIndex] += oldNum;
					}
					
					if(oldPair1.equals(oldPair2) == false) {
						
						long oldNum2 = cur[getPairIndex(oldPair2, oldPair1, symbolToIndex)];
						
						if(oldNum2 == 0) {
							continue;
						}
						//sopl("Go: " + oldPair2 + oldPair1);
						int newIndexFirst2 = getPairIndex(tokens[1], tokens[2], symbolToIndex);
						
						//sopl("rev: " + tokens[1] + tokens[2]);
						next[newIndexFirst2] += oldNum2;

						int newIndexLast2 = getPairIndex(tokens[tokens.length - 1], tokens[0], symbolToIndex);

						//sopl("rev last: " + tokens[tokens.length - 1] + tokens[0]);
						next[newIndexLast2] += oldNum2;
						
						for(int j=2; j<tokens.length - 1; j++) {
							int nextPairIndex =  getPairIndex(tokens[j], tokens[j+1], symbolToIndex);
							next[nextPairIndex] += oldNum2;
						}
					}
				}
				
				long debug = 0L;
				
				for(int i=0; i<cur.length; i++) {
					debug += cur[i];
				}
				sopl(debug);
				sopl("Num animals: " + (debug + 1));
				sopl("----");
				
				cur = next;
			}
			
			
			long answer = 0L;
			
			for(int i=0; i<cur.length; i++) {
				answer += cur[i];
			}
			
			//Fix off by one error because 1st element unpaired.
			answer += 1;

			
			sopl("Answer: " + answer);
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	public static int getPairIndex(String a, String b, HashMap<String, Integer> symbolToIndex) {
		
		int ret = symbolToIndex.get(a) * symbolToIndex.size() + symbolToIndex.get(b);
		
		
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
