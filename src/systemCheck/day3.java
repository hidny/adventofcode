package systemCheck;
import java.io.File;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import number.IsNumber;
import utils.Mapping;
import utils.Sort;

public class day3 {

	//https://flipflop.slome.org/demo
	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("insystemCheck2026/prob2026in3.txt"));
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
				//sopl(line);
				
			}

			int most = 0;
			int most2 = 0;
			int most3 = 0;
			ArrayList ints = new ArrayList<Integer>();

			int digits[] = new int[10];
			
			Hashtable <String, ArrayList<String>> logs = new Hashtable<String, ArrayList<String>>();
			
			int startIndex = -1;
			int numLocations = -1;
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				
				if(line.startsWith("#S")) {
					startIndex = 0;
				}
				
				if(line.equals("")) {
					numLocations = i;
				}
			}
			
			
			
			long ret = getNumPaths(lines, startIndex, numLocations);
			
			System.out.println("Answer part 1: " + ret);
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	public static long getNumPaths(ArrayList <String>lines, int startIndex, int NumLocations) {
		
		boolean used[] = new boolean[NumLocations];
		
		used[startIndex] = true;
		
		return getNumPaths(lines, startIndex, NumLocations, used);
	}
	public static long getNumPaths(ArrayList <String>lines, int curIndex, int NumLocations, boolean used[]) {
		
		int curI = pint(lines.get(curIndex).split(" ")[2].split("Y")[1]);
		int curJ = pint(lines.get(curIndex).split(" ")[1].split("X")[1]);
		
		
		if(curIndex == NumLocations-1) {
			return 1L;
		}
		
		long ret = 0;
		
		for(int i=0; i<used.length; i++) {
			if(used[i] == true) {
				continue;
			}
			
			int nextI = pint(lines.get(i).split(" ")[2].split("Y")[1]);
			int nextJ = pint(lines.get(i).split(" ")[1].split("X")[1]);
			
			//500
			if(Math.abs(curI - nextI) + Math.abs(curJ - nextJ) <= 5) {
				used[i] = true;
				
				
				ret += getNumPaths(lines, i, NumLocations, used);
				used[i] = false;
			}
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
