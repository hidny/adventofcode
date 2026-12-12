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

public class prob11b {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("in2026/prob2026in0.txt"));
			//in = new Scanner(new File("in2026/prob2026in11.txt"));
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
			ArrayList ints = new ArrayList<Integer>();
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);

				sopl("line:");
				sopl(line);
				
				
			}
			
			HashMap<String, String> vars = new HashMap<String, String>();
			
			long answer = 0;
			long cur = 0;
			
			long ret[] = algo(lines,  cur);

			long prevRet2 = -1;
			
			long debug = 0;
			
			while(ret[2] != SENTINAL) {
				

				if(ret[0] == 2026) {
					answer += ret[2] - prevRet2;
					
					//for(long i=prevRet2; i<ret[2]; i++) {
					//	sopl("Answer: " + i);
					//}
				}

				prevRet2 = ret[2];
				
				//sopl(ret[2]);
				ret = algo(lines,  ret[2]);
				
				if(ret[2] == prevRet2) {
					ret[2]++;
				} else if(ret[2] == -1) {
					break;
				}
				
				//Random break:
				if(ret[2] > Math.pow(2, 50)) {
					break;
				}
				
				debug++;
				if(debug % 100000 == 0) {
					sopl(ret[2]);
				}
			}
			
			cur = -1L;
			ret = algo(lines,  cur);

			
			sopl("Answer: " + answer);

			for(int i=424; i<438; i++) {

				ret = algo(lines,  i);
				
				sopl("i = " + i + ": " + ret[0] + ", " + ret[1] + ", " + ret[2]);
			}
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	public static int SENTINAL = -1;
	
	public static long[] algo(ArrayList<String> lines, long input) {
		
		long acc = input;
		
		long ret[] = new long[3];
		
		
		boolean foundDiff = false;
		
		long bestDiff = 1;
		
		/*sopl();
		sopl();
		sopl();
		sopl();
		sopl();*/
		for(int pc=0; pc<lines.size(); pc++) {
			
			//sopl(lines.get(pc));
			String tokens[] = lines.get(pc).split(" ");
			
			boolean go = false;
			
			boolean accIsNegated = false;
			
			if(tokens.length == 9) {
				
				boolean gt = true;
				boolean flipEquation = false;
				
				//Make it in the form:
				// acc < num
				// or acc > num
				int numIndex = 8;
				
				if(tokens[8].equals("acc")) {
					numIndex = 6;
				}
				
				if(tokens[7].equals("<")) {
					gt = false;
				}
				boolean flipedGT = gt ^ flipEquation;
				
				if(flipedGT && acc > plong(tokens[numIndex]) ) {
					go = true;
				} else if(!flipedGT && acc < plong(tokens[numIndex])) {
					go = true;
				}
				
				long tmpDiff = Math.abs(acc - plong(tokens[numIndex]));
				
				if(foundDiff == false || bestDiff > tmpDiff) {
					foundDiff = true;
					bestDiff = tmpDiff;
					
					
					
					if(bestDiff == 0) {
						bestDiff = 1;
					}
					if(bestDiff == 1) {
						if(input == 5730556) {
							sopl("debug");
						}
						//sopl(lines.get(pc) + " .... acc = " + acc);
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
					if(multFactor == -1) {
						accIsNegated = !accIsNegated;
					}
				} else {
					sum += multFactor*plong(tokens[4]);
				}
				
				acc = sum;
			} else {
				//sopl("skip");
			}
			
			//sopl(acc);
			//sopl();
			
		}
		
		if(foundDiff == false) {
			sopl("???");
		}
		//sopl("best Diff: " + bestDiff + "   " + input);
		//sopl();
		//sopl();
		
		//Plan:
		//output, prev trigger, next trigger
		ret[0] = acc;
		ret[1] = input - bestDiff;
		ret[2] = input + bestDiff;
		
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
