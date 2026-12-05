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
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class prob5a {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("in2026/prob2026in5.txt"));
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
			
			String options[] = null;
			for(int i=0; i<lines.size(); i++) {
				
				sopl(line);
				line = lines.get(i);
				
				
				options = line.split(" ");
			}
			
			int DEPTH = 3;
			HashSet<String> ret = getAllOptions(options, DEPTH);
			
			
			Object array[] = ret.toArray();
			
			cur = 0;
			for(int i=0; i<array.length; i++) {
				sopl(array[i]);
				
				cur += pint((String)array[i]);
			}
			
			


			sopl("Answer: " + cur);
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}

	public static HashSet <String> getAllOptions(String options[], int maxDepth) {
		
		HashSet <String> ret = new HashSet <String>();
		String curNum = "0";
		
		for(int i=0; i<options.length; i++) {
			System.out.println(options[i]);
		}
		
		return getAllOptions(options, 0, ret, curNum, maxDepth, new ArrayList<String>());
	}
	
	public static HashSet <String> getAllOptions(String options[], int depth, HashSet <String> curAnswer, String curNum, int maxDepth, ArrayList<String> optionsUsed) {
		
		if(depth == maxDepth) {
			
			if(curAnswer.contains(curNum) == false) {
				System.out.println("Found: " + curNum);
				System.out.println("Path: ");
				for(int i=0; i<optionsUsed.size(); i++) {
					sopl(optionsUsed.get(i));
				}
			}
			curAnswer.add(curNum);
			return curAnswer;
		}
		
		
		
		for(int i=0; i<options.length; i++) {
			
			String newNum = curNum;
			//System.out.println("CurNum: " + curNum);
			
			if(options[i].charAt(1) >= '0' && options[i].charAt(1) <= '9' && options[i].length() == 3) {
				
				int newNumTemp = 10 * pint(curNum) + (int)(options[i].charAt(1) - '0');
				
				newNum = newNumTemp + "";
				
			} else if(options[i].charAt(1) == '*') {
				
				int mult = pint(options[i].substring(2, options[i].length() -1));
				
				int newNumTemp = pint(curNum) * mult;
				newNum = newNumTemp +"";
				
			} else if(options[i].charAt(1) == '/') {

				int div = pint(options[i].substring(2, options[i].length() -1));
				
				int newNumTemp = pint(curNum) / div;
				newNum = newNumTemp +"";
				
			} else if(options[i].charAt(2) == '-') {
				char start = options[i].charAt(1);
				char end = options[i].charAt(4);
				
				newNum = curNum.replace(start, end);
					
				sopl("Replace");
				sopl(curNum);
				sopl(newNum);
			} else if(options[i].charAt(1) == 'o') {
				int tmpCurNum = pint(curNum);
				
				newNum = "";
				while(tmpCurNum > 0) {
					newNum =  (tmpCurNum%8) + newNum;
					tmpCurNum /= 8;
				}
				
			} else if(options[i].charAt(1) == 'b') {
				
				if(curNum.length() > 1) {
					newNum = curNum.substring(0, curNum.length() - 1);
				} else {
					newNum = "0";
				}
			} else {
				sopl("Fail");
				exit(1);
			}
			
			if(newNum.length() == 0) {
				newNum = "0";
			}
			optionsUsed.add(options[i]);
			getAllOptions(options, depth + 1, curAnswer, newNum, maxDepth, optionsUsed);
			optionsUsed.remove(optionsUsed.size() - 1);
		}
		
		
		
		return curAnswer;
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
