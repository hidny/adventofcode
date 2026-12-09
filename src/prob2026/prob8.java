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

public class prob8 {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
			in = new Scanner(new File("in2026/prob2026in8.txt"));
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
			
			/*String seed = "abcde";
			int passStart = 60;
			int passLength = 8;
			*/
			String seed = "wsgmctdp";
			int passStart = 1568;
			int passLength = 16;
			
			char array[] = new char[passStart + 5 * passLength];
			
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
				
				sopl("here3");
				for(int i=0; i<passStart; i++) {
					sop(array[i]);
				}
				sopl();

				for(int i=0; i<passLength; i++) {
					sop(array[passStart + i]);
				}
				sopl();

				sopl(index1);
				sopl(index2);
			}
			
			sopl("here");
			for(int i=0; i<passStart; i++) {
				sop(array[i]);
			}
			sopl();

			//Why -1 ???
			for(int i=0; i<passLength; i++) {
				sop(array[passStart + i - 1]);
			}
			sopl();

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
