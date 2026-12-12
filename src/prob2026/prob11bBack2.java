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

public class prob11bBack2 {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
			in = new Scanner(new File("in2026/prob2026in11.txt"));
			
			String line = "";

		
			ArrayList <String>lines = new ArrayList<String>();
			
			
			
			while(in.hasNextLine()) {
				line = in.nextLine();
				lines.add(line);
				
			}
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);

				sopl("line:");
				sopl(line);
				
				
			}
			
			
			long debug = 0;

			ArrayList <String> prevAnswers = new ArrayList<String>();
			prevAnswers.add("2026,2026");
			
			for(int i=lines.size()-1; i>=0; i--) {

				//TODO: store ranges of answers!
				
				sopl();
				sopl();
				sopl();
				sopl(lines.get(i));
				
				if(lines.get(i).equals("acc = acc + -2 if acc > 502")) {
					sopl("Debug");
				}
				String tokens[] = lines.get(i).split(" ");
				
				boolean go = false;
				
				sopl("Get new answers:");

				ArrayList <String> newAnswers = new ArrayList<String>();
				
				for(int j=0; j<prevAnswers.size(); j++) {
					
					
					long answerAfterOperationMin = plong(prevAnswers.get(j).split(",")[0]);
					
					long retMin[] = getInputGivenAnswer(tokens, answerAfterOperationMin);
					

					long answerAfterOperationMax = plong(prevAnswers.get(j).split(",")[1]);
					long retMax[] = getInputGivenAnswer(tokens, answerAfterOperationMax);
					
					
					for(int index=0; index<4; index+=2) {
						
						if(retMin[index] == 1 && retMax[index] == 1) {
							newAnswers.add(retMin[index + 1] + "," + retMax[index + 1]);
						}
						

						if(retMin[index] == 1 ^ retMax[index] == 1) {
							
							
							//binary search:
							//Somewhere along the way, the range goes from relevant to irrelevant (or vice-versa)
							long min = answerAfterOperationMin;
							long max = answerAfterOperationMax;
							long mid = min + (max - min) / 2;
							
							//target 1 1 (1 0) 0 0 0   
							//or 0 0 0 0 (0 1) 1 1 1 1
							do {
							
								if(getInputGivenAnswer(tokens, mid)[index] == retMin[index]
										&& getInputGivenAnswer(tokens, mid + 1)[index] == retMax[index]
										) {
									break;
								} else if(getInputGivenAnswer(tokens, mid)[index] == retMin[index]) {
									
									min = mid;
								} else if(getInputGivenAnswer(tokens, mid + 1)[index] == retMax[index]) {
									max = mid;
								} else {
									sopl("DOH binary!");
									exit(1);
								}
								
								mid = min + (max - min) / 2;
							
							} while(true);
							

							if(retMin[index] == getInputGivenAnswer(tokens, mid)[index] && getInputGivenAnswer(tokens, mid+1)[index] == retMax[index] && retMin[index] != retMax[index]) {
								//good/
							} else {
								sopl("Error binary search!");
								exit(1);
							}
								
							if(retMin[index] == 1) {

								//TODO: copy/paste code. Put in function:
								long newMin = Math.min(retMin[index + 1],  getInputGivenAnswer(tokens, mid)[index+1]);
								long newMax = Math.max(retMin[index + 1],  getInputGivenAnswer(tokens, mid)[index+1]);
								newAnswers.add(newMin + "," + newMax);
							} else {

								long newMin = Math.min(getInputGivenAnswer(tokens, mid + 1)[index+1],  retMax[index + 1]);
								long newMax = Math.max(getInputGivenAnswer(tokens, mid + 1)[index+1],  retMax[index + 1]);
								newAnswers.add(newMin + "," + newMax);
								//End copy/paste code. Put in function
							}
						}
					}
					
					

				}
				
				sopl("Done: Get new answers");
				
				
				sopl("Sort: (Should I bother making it faster by using quick sort?)");
				//Sort:
				for(int i2=0; i2<newAnswers.size(); i2++) {
					
					String token1[] = newAnswers.get(i2).split(",");
					long min1 = plong(token1[0]);
							
					for(int j2=i2+1; j2<newAnswers.size(); j2++) {
						String token2[] = newAnswers.get(j2).split(",");
						long min2 = plong(token2[0]);
						
						if(min1 > min2) {
							String tmp = newAnswers.get(i2);
							newAnswers.set(i2, newAnswers.get(j2));
							newAnswers.set(j2, tmp);
							//sopl("swap");
							
							min1 = min2;
						}
						
					}
				}
				sopl("Done sorting");

				
				sopl("Merge:");
				
				//TODO MERGE
				ArrayList <String> merged = new ArrayList<String>();
				
				for(int i2=0; i2<newAnswers.size(); ) {
					
					String token1[] = newAnswers.get(i2).split(",");
					long min1 = plong(token1[0]);
					long max1 = plong(token1[1]);
					
					int lastMergeIndex = i2;
					long curMax = max1;
					
					for(int j2=i2+1; j2<newAnswers.size(); j2++) {
						String token2[] = newAnswers.get(j2).split(",");
						long min2 = plong(token2[0]);
						long max2 = plong(token2[1]);
						
						if(curMax + 1 >= min2) {
							lastMergeIndex = j2;
							curMax = Math.max(curMax, max2);
							sopl("Merge");
						} else {
							break;
						}
						
					}
					
					long newMin = Math.min(min1,  curMax);
					long newMax = Math.max(min1,  curMax);
					
					merged.add(newMin + "," + newMax);
					
					i2 = lastMergeIndex+1;
					
				}

				sopl("Done Merging");
				
				prevAnswers = merged;
				
				sopl();
				sopl("Test");
				for(int k=0; k<prevAnswers.size(); k++) {
					sopl(prevAnswers.get(k));
				}
				debug++;
				//TODO: remove this and fix the issue!
				//prevAnswers = newAnswers;
				
			}
			
			
			long answer = 0L;
			
			for(int i=0; i<prevAnswers.size(); i++) {
				String curRange[] = prevAnswers.get(i).split(",");
				
				long curMin = plong(curRange[0]);
				long curMax = plong(curRange[1]);
				
				answer += curMax - curMin + 1;
			}

			sopl("Answer for part 2: " + answer);
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	

	
	public static long[] getInputGivenAnswer(String tokens[], long input) {
		
		long ret[] = new long[4];
		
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
		
		
		long answerBeforeOperation = (input - numAdd) / multFactorAcc;
		
		if(input != multFactorAcc * answerBeforeOperation + numAdd) {
			sopl("Doh!");
			exit(1);
		}
		
		
		if(conditionIsMet(tokens, answerBeforeOperation)) {
			ret[0] = 1;
			ret[1] = answerBeforeOperation;
		}
		
		if( ! conditionIsMet(tokens, input)) {
			ret[2] = 1;
			ret[3] = input;
		}
		
		return ret;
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
