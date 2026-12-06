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

public class prob6b {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
			in = new Scanner(new File("in2026/prob2026in6.txt"));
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
			

			boolean connections[][] = new boolean[3000][3000];
			

			HashSet<Integer> numOptions = new HashSet<Integer>();
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);

				sopl("line:");
				sopl(line);
				
				String tokens[] = line.split("-");
				String tokens2[] = tokens[1].split(",");
				
				int lhs = pint(tokens[0]);
				
				
				for(int j=0; j<tokens2.length; j++) {
					int tmp = pint(tokens2[j]);
					
					connections[lhs][tmp] = true;
					connections[tmp][lhs] = true;
					
					numOptions.add(lhs);
					numOptions.add(tmp);
				}
				
			}
			
			sopl("Num options: " + numOptions.size());
			//1641 = 41^2

			HashSet<Integer> numOptionsPutInGrid = new HashSet<Integer>();
			//get corners
			
			int cornerStartIndex = -1;
			for(int i=0; i<connections.length; i++) {
				int neigh = 0;
				for(int j=0; j<connections[0].length; j++) {
					if(connections[i][j]) {
						neigh++;
					}
				}
				
				if(neigh == 2) {
					sopl("Found corner for i=" + i);
					cornerStartIndex = i;
				}
			}
			
			int size = (int)Math.sqrt(numOptions.size());
			
			int answerGrid[][] = new int[size][size];
			
			
			int curIndex = cornerStartIndex;
			int curIndexBelowLeft = -1;

			answerGrid[0][0] = cornerStartIndex;

			for(int curI=0; curI<answerGrid.length; curI++) {
				
				curIndexBelowLeft = -1;
				
				for(int curJ=0; curJ<answerGrid[0].length; curJ++) {

					answerGrid[curI][curJ] = curIndex;
					numOptionsPutInGrid.add(curIndex);
					
					sopl("Cur index:" + curIndex);
					
					

					int neighboursNotFound[] = getNeighboursCurNotInGrid(connections, curIndex, numOptionsPutInGrid);
					
					
					int next = -1;
					
					if(curJ ==0 && curI == 0) {
						
						if(neighboursNotFound.length > 2) {
							sopl("DOH neighboursNotFound.length != 2!");
							exit(1);
						}
						
						//1st entry set orientation randomnly:
						
						//For part 2, I flipped it on purpose!
						next = neighboursNotFound[1];
						curIndexBelowLeft = neighboursNotFound[0];
					
					} else if(curI == answerGrid.length - 1 && curJ == answerGrid.length - 1) {
						//Done!
						continue;
						
					} else if(curI == answerGrid.length - 1) {
						
						//Last line is easy:
						int neighboursNotFoundLeft[] = getNeighboursCurNotInGrid(connections, answerGrid[curI][curJ], numOptionsPutInGrid);
						
						next = neighboursNotFoundLeft[0];
						
						if(neighboursNotFoundLeft.length > 1) {
							sopl("Doh!");
							exit(1);
						}
					
					} else if(curJ + 1  >= answerGrid[0].length) {

						//Just get to the next line:
						
						if(neighboursNotFound.length != 1) {
							sopl("doh! Just get to the next line");
							exit(1);
						}
						
						int neighboursNotFound2[] = getNeighboursCurNotInGrid(connections, answerGrid[curI][0], numOptionsPutInGrid);
						
						next = neighboursNotFound2[0];
						
						if(neighboursNotFound2.length != 1) {
							sopl("oops!");
							exit(1);
						}
						
					} else if( curI > 0 && curJ == 0) {
						
						//Left-edge case:

						if(neighboursNotFound.length > 2) {
							sopl("DOH neighboursNotFound.length != 2! (3)");
							exit(1);
						}
						
						int neighboursFoundRight[] = getNeighboursCurNotInGrid(connections, answerGrid[curI-1][curJ+1], numOptionsPutInGrid);
						
						for(int i=0; i<neighboursNotFound.length; i++) {
							
							boolean isNextMaybe = false;
							for(int j=0; j<neighboursFoundRight.length; j++) {
								if(neighboursNotFound[i] == neighboursFoundRight[j]) {
									isNextMaybe = true;
									break;
								}
							}
							
							if(isNextMaybe) {
								next = neighboursNotFound[i];
								if(i == 0) {
									curIndexBelowLeft = neighboursNotFound[1];
									
									
								} else {
									curIndexBelowLeft = neighboursNotFound[0];
								}
								
							}
						}
						

						if(curIndexBelowLeft == -1) {
							sopl("DOH! curIndexBelowLeft == -1 (2)");
							exit(1);
						}
							
					} else if(curJ > 0) {
						
						//Normal case;

						if(neighboursNotFound.length > 2) {
							sopl("DOH neighboursNotFound.length != 2! (2)");
							exit(1);
						}
						
						int neighboursNotFoundLeft[] = getNeighboursCurNotInGrid(connections, curIndexBelowLeft, numOptionsPutInGrid);
						
						for(int i=0; i<neighboursNotFound.length; i++) {
							
							boolean isNextMaybe = true;
							for(int j=0; j<neighboursNotFoundLeft.length; j++) {
								if(neighboursNotFound[i] == neighboursNotFoundLeft[j]) {
									isNextMaybe = false;
									break;
								}
							}
							
							if(isNextMaybe) {
								next = neighboursNotFound[i];
								if(i == 0) {
									curIndexBelowLeft = neighboursNotFound[1];
								} else {
									curIndexBelowLeft = neighboursNotFound[0];
								}
								
							}
						}
						
						if(curIndexBelowLeft == -1) {
							sopl("DOH! curIndexBelowLeft == -1");
							exit(1);
						}
						
					
					}
					
					sopl("Next: " + next);
					curIndex = next;
					
				}
			}
			
			
			
			sopl("Answer: " + answerGrid[answerGrid.length/2][answerGrid.length/2]);
			
			/*
			 * The light with ID 1 goes at coordinates 47,30.
			The light with ID 2 goes at coordinates 29,59.
			The light with ID 3 goes at coordinates 56,35.

			 */
			
			//8 symmetries...
			
			//I got lucky! I just had to switch orientation of i and j...
			
			int coord1[] = getCoordGrid(answerGrid, 1);
			int coord2[] = getCoordGrid(answerGrid, 2);
			int coord3[] = getCoordGrid(answerGrid, 3);
			
			int distI = coord3[0] - coord1[0];
			int distJ = coord3[1] - coord1[1];
			
			sopl(distI + ", " + distJ);
			

			int coordT[] = getCoordGrid(answerGrid, 2026);

			sopl(coordT[0] + ", " + coordT[1]);
			
			sopl(coord1[0] + ", " + coord1[1]);
			
			int iDiff = 20;
			int jDiff = 26;
			
			int ansI = coordT[0] + iDiff;
			int ansJ = coordT[1] + jDiff;
			
			int orig1 = coord1[0] + iDiff;
			int orig2 = coord1[1] + jDiff;

			sopl(orig1 + ", " + orig2);
			
			sopl(ansI + "," + ansJ);
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}

	public static int[] getCoordGrid(int grid[][], int target) {
		
		int ret[] = new int[2];
		
		for(int i=0; i<grid.length; i++) {
			for(int j=0; j<grid[0].length; j++) {
				if(grid[i][j] == target) {
					return new int[] {i, j};
				}
			}
		}
		return null;
	}

	public static int[] getNeighboursCurNotInGrid(boolean connections[][], int i, HashSet<Integer> numOptionsFound) {
		int neigh = 0;
		for(int j=0; j<connections[0].length; j++) {
			if(connections[i][j] && numOptionsFound.contains(j) == false) {
				neigh++;
			}
		}
		
		int ret [] = new int[neigh];
		
		int index =0;
		
		for(int j=0; j<connections[0].length; j++) {
			if(connections[i][j] && numOptionsFound.contains(j) == false) {
				ret[index] = j;
				index++;
			}
		}
		
		return ret;
	}
	
	public static int[] getNeighbours(boolean connections[][], int i) {
		int neigh = 0;
		for(int j=0; j<connections[0].length; j++) {
			if(connections[i][j]) {
				neigh++;
			}
		}
		
		int ret [] = new int[neigh];
		
		int index =0;
		
		for(int j=0; j<connections[0].length; j++) {
			if(connections[i][j]) {
				ret[index] = j;
				index++;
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
