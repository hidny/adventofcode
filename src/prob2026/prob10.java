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

public class prob10 {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("in2026/prob2026in0.txt"));
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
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
			
			cur = getDistances(lines);


			sopl("Answer: " + cur);
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	
	public static long getDistances(ArrayList <String>lines) {
		
		long ret = 1L;
		
		long curTotalDist = 0L;
		
		for(int i=0; i<lines.size(); i++) {
			
			if(lines.get(i).length() == 0 && curTotalDist > 0) {
				ret *= curTotalDist;
				curTotalDist = 0;
				sopl();
				
			}
			for(int j=0; j<lines.get(i).length(); j++) {
				if(lines.get(i).charAt(j) == '@') {
					
					
					long dist = getDistance(lines, i, j);
					
					sopl("Dist: " + dist);
					sopl("Ret: " + ret);
					
					curTotalDist += dist;
				}
			}
		}
		
		if(curTotalDist > 0) {
			ret *= curTotalDist;
		}
		
		return ret;
	}
	
	public static long getDistance(ArrayList <String>lines, int startI, int startJ) {
		
		
		LinkedList<String> queue = new LinkedList<String>();
		HashSet<String> found = new HashSet<String>();
		
		queue.add(startI + "," + startJ +"," + 0);
		found.add(startI + "," + startJ);
		
		while(queue.isEmpty() == false) {
			
			String cur = queue.remove();
			String token[] = cur.split(",");
			int i = pint(token[0]);
			int j = pint(token[1]);
			int dist = pint(token[2]);
			
			for(int i2=i-1; i2<=i+1; i2++) {
				for(int j2=j-1; j2<=j+1; j2++) {
					
					if(i2 == i ^ j2 == j && found.contains(i2 +"," + j2) == false) {
						
						found.add(i2 +"," + j2);
						
						if(lines.get(i2).charAt(j2) != '#') {
							
							queue.add(i2 + "," + j2 +"," + (dist + 1));
						}
						
						if(lines.get(i2).charAt(j2) == 'S') {
							return dist + 1;
						}
					}
				}
			}
			
		}
		
		return -1;
		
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
