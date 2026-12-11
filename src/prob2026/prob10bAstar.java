package prob2026;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import aStar.AstarAlgo;
import aStar.AstarNode;
import number.IsNumber;
import utils.Mapping;
import utils.Sort;

public class prob10bAstar {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			File f = new File("in2026/prob2026in10.txt");
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
			in = new Scanner(f);
			int numTimes = 0;
			 
			int count = 0;
			boolean part2 = false;
			String line = "";

			
			Hashtable<Long, Integer> trail = new Hashtable<Long, Integer>();
			
			ArrayList <String>lines = new ArrayList<String>();
			
			
		
			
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
			sopl("File name: " + f.getName());
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	
	public static long getDistances(ArrayList <String>lines) {
		
		long ret = 1L;
		
		String locations = "";
		
		for(int i=0; i<lines.size(); i++) {
			
			if(lines.get(i).length() == 0 && locations.length() > 0) {
				long tmp = getDistanceBroadcast(lines, locations);
				
				sopl(tmp);
				
				ret *= tmp;
				sopl();
				
				locations = "";
				
			}
			
			for(int j=0; j<lines.get(i).length(); j++) {
				if(lines.get(i).charAt(j) == '@') {
					
					
					locations += i + "," + j + ",";
					
				}
			}
		}
		
		if(locations.length() > 0) {
			long tmp = getDistanceBroadcast(lines, locations);
			
			sopl(tmp);
			
			ret *= tmp;
			sopl();
		}
		
		return ret;
	}

	public static long getDistanceBroadcast(ArrayList <String>lines, String locations) {
		
		sopl("?????");
		for(int i=1; true; i++) {
			sopl("getDistanceBroadcast with target: " + i);
			long temp = getDistanceBroadcast(lines, locations, i);
			if(temp >= 0) {
				
				sopl("Answer for subprob: " + temp);
				return temp;
			}
		}
		
	}
	
	
	public static long getDistanceBroadcast(ArrayList <String>lines, String locations, int target) {
		
		prob10bAstarNode start = new prob10bAstarNode();
		start.location = locations;
		prob10bAstarNode.lines = lines;
		
		ArrayList <AstarNode> result = AstarAlgo.astar(start, null);
		
		return result.size() - 1;
		
	}
	//RRRR DLLL LDDD DRRU URRD D

	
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
