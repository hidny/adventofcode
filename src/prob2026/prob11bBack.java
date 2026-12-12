package prob2026;
import java.io.File;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import number.IsNumber;
import utils.Mapping;
import utils.Sort;

public class prob11bBack {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
			in = new Scanner(new File("in2026/prob2026in11.txt"));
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
			
			long curAnswersLong[] = new long[1];
			curAnswersLong[0] = 2026L;
			
			//TODO: hashset...
			//curAnswers.add(2026L);
			
			long answer = 0;
			long cur = 0;
			
			for(int i=lines.size()-1; i>=0; i--) {

				//TODO: store ranges of answers!
				HashSet <Long> curAnswers = new HashSet <Long>();
				
				
				sopl(lines.get(i));
				String tokens[] = lines.get(i).split(" ");
				
				boolean go = false;
				
				for(int j=0; j<curAnswersLong.length; j++) {
					
					long answerAfterOperation = curAnswersLong[j];
					
					
					long numAdd = 0;
					long multFactorAcc = 1;
					
					if(tokens[2].equals("acc")) {
						multFactorAcc = 1;
					} else {
						numAdd = plong(tokens[2]);
					}
					
					long multFactor = 1;
					
					if(tokens[3].equals("-")) {
						multFactor = -1;
					}
					

					if(tokens[4].equals("acc")) {
						multFactorAcc = multFactor;
						
					} else {
						numAdd = multFactor*plong(tokens[4]);
					}
					
					
					long answerBeforeOperation = (answerAfterOperation - numAdd) / multFactorAcc;
					
					if(answerAfterOperation != multFactorAcc * answerBeforeOperation + numAdd) {
						sopl("Doh!");
						exit(1);
					}
					
					
					if(conditionIsMet(tokens, answerBeforeOperation)) {
						curAnswers.add(answerBeforeOperation);
					}
					
					if( ! conditionIsMet(tokens, answerAfterOperation)) {
						curAnswers.add(answerAfterOperation);
					}
					
					
				}
				
				curAnswersLong = new long[curAnswers.size()];
				
				Iterator<Long> answerIt = curAnswers.iterator();
				
				int index = 0;
				while(answerIt.hasNext()) {
					curAnswersLong[index] = answerIt.next();
					
					//sopl(curAnswersLong[index]);
					
					index++;
				}
				
				curAnswersLong = Sort.sort(curAnswersLong);
				
				for(int j=0; j<curAnswersLong.length; j++) {
					sopl(curAnswersLong[j]);
				}
				
				sopl();
				sopl();
				sopl("Current number of answers: " + curAnswersLong.length);
				sopl();
				
				if(curAnswersLong.length > 2000) {
					exit(0);
				}
				
				if(index != curAnswersLong.length) {
					sopl("Doh length");
					exit(1);
				}
				
			}

			
			sopl("answer: " + curAnswersLong.length);
			
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}

	public static boolean conditionIsMet(String tokens[], long input) {

		if(tokens.length < 9) {
			return true;
		}
		
		boolean ret = false;
		
		if(tokens.length == 9) {
			
			boolean gt = true;
			
			if(tokens[7].equals("<")) {
				gt = false;
			}
			
			if(tokens[6].equals("acc")) {
				
				if(gt && input > plong(tokens[8])) {
					ret = true;
				} else if(!gt && input < plong(tokens[8])) {
					ret = true;
				}
			} else {
				
				if(gt && plong(tokens[6]) > input) {
					ret = true;
				} else if(!gt && plong(tokens[6]) < input) {
					ret = true;
				}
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
