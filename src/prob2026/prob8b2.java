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

public class prob8b2 {

	
	public static void main(String[] args) {
		Scanner in;
		try {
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
			/*
			String seed = "abcde";
			long passStart = 60;
			long passLength = 8;
			*/
			
			String seed = "wsgmctdp";
			long passStart = 1568;
			long passLength = 16;
			
			char array[] = new char[(int)(passStart + 5 * passLength)];
			
			int index1 = 0;
			int index2 = seed.length();
			
			for(int i=0; i<seed.length(); i++) {
				array[i] = seed.charAt(i);
			}
			
			int N = 1;
			while(index2 < passStart + passLength) {
				
				char tmp[] = new char[N];
				for(int i=0; i<N; i++) {
					tmp[i] = array[index1 + i];
				}

				for(int i=0; i<N; i++) {
					array[index2 + i] = tmp[N - 1 - i];
				}
				
				index1+=1;
				index2+=N;
				N++;
				
			}
			
			sopl("here");
			for(int i=0; i<passStart; i++) {
				sop(array[i]);
			}
			sopl();

			//Why -1 ???
			//AHA 60th is index 59
			for(int i=0; i<passLength; i++) {
				sop(array[(int)(passStart + i - 1)]);
			}
			sopl();
			sopl();
			sopl();

			passStart += 100000000000000L;
			
			String answer = "";
			
			for(int i=0; i<passLength; i++) {
				
				long curTarget = passStart - 1 + i;
				
				while(curTarget >= array.length / 2) {
					
					
					//seed + ((numStepsUsed + 1) choose 2) < target
					
					//(numStepsUsed + 1)(numStepsUsed) < 2*(target - seed)
					// (numStepsUsed + 1/2)^2 -1/4 < 2*(target - seed)
					// (numStepsUsed + 1/2)^2 -1/4 < 2*(target - seed)
					// (numStepsUsed + 1/2)^2  < 2*target - 2*seed + 1/4
					
					sopl("Cur target: " + curTarget);
					
					double est = Math.sqrt(2 * curTarget - 2 * seed.length() + 0.25) - 0.5;
					
					sopl("Estimate1: " + est);
					
					long numStepsUsed = (long)Math.floor(est);
					sopl("Estimate steps: " + numStepsUsed);
					
					long indexInNextList = curTarget - (seed.length() + (numStepsUsed + 1) * (numStepsUsed) / 2);
					
					sopl("index before rev " + indexInNextList);
					indexInNextList = (numStepsUsed + 1) - 1 - indexInNextList;
					sopl("index after rev " + indexInNextList);
					
					curTarget = numStepsUsed + indexInNextList;
					
				}
				
				char next = array[(int)curTarget];
				sopl("Next char:" + next + " curTarget: " + curTarget);
				sopl();
				answer += next;
			}
			sopl();
			
			sopl("Answer: " + answer);


			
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
