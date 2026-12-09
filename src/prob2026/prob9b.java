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

public class prob9b {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("in2026/prob2026in0.txt"));
			//in = new Scanner(new File("in2026/prob2026in9.txt"));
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
			
			char map[][] = new char[lines.size()][lines.get(0).length()];
			for(int i=0; i<map.length; i++) {
				for(int j=0; j<map[0].length; j++) {
					map[i][j] = lines.get(i).charAt(j);
				}
			}
			
			sopl();
			sopl();
			for(int i=0; i<map.length; i++) {
				for(int j=0; j<map[0].length; j++) {
					sop(map[i][j]);
				}
				sopl();
			}

			sopl();
			sopl();
			
			findInBetweenPipe(map);

			sopl();
			sopl();
			for(int i=0; i<map.length; i++) {
				for(int j=0; j<map[0].length; j++) {
					sop(map[i][j]);
				}
				sopl();
			}

			sopl();
			sopl();
			cur = getAnswerScore(map);
			
			
			deduceClosedBasedOnPipeDist(map);

			sopl();
			sopl("After deduction:");
			for(int i=0; i<map.length; i++) {
				for(int j=0; j<map[0].length; j++) {
					sop(map[i][j]);
				}
				sopl();
			}

			sopl();
			sopl();
			cur = getAnswerScore(map);


			sopl("Answer: " + cur);
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	public static void findInBetweenPipe(char map[][]) {
		
		boolean progress = true;
		
		while(progress) {
			progress = false;
			for(int i=0; i<map.length; i++) {
				for(int j=0; j<map[0].length; j++) {
					
					if(map[i][j] != '.') {
						continue;
					}
					
					char above = '0';
					char below = '0';
					char left = '0';
					char right = '0';
					
					if(i > 0) {
						above = map[i-1][j];
					}
					if(i < map.length -1 ) {
						below = map[i+1][j];
					}
					if(j > 0) {
						left = map[i][j-1];
					}
					if(j < map[0].length - 1) {
						right = map[i][j+1];
					}
					
					/*
					 * if(c == '|') {
						base = 2;
					} else if(c == '-') {
						base = 3;
					} else if(c == 'F') {
						base = 5;
					} else if(c == '7') {
						base = 7;
					} else if(c == 'L') {
						base = 11;
					} else if(c == 'J') {
					 */
					
					boolean noProgess = false;
					
					if(traceDown(above) && traceUp(below)) {
						map[i][j] = '|';
					
					} else if(traceRight(left) && traceLeft(right)) {
						map[i][j] = '-';
					
					} else if(traceUp(below) && traceLeft(right)) {
						map[i][j] = 'F';
						
					} else if(traceUp(below) && traceRight(left)) {
						map[i][j] = '7';
						
					} else if(traceDown(above) && traceLeft(right)) {
						map[i][j] = 'L';
						
					} else if(traceDown(above) && traceRight(left)) {
						map[i][j] = 'J';
					
					} else if(blockLeft(left) && blockRight(right)) {
						map[i][j] = '|';
						
					} else if(blockAbove(above) && blockBelow(below)) {
						map[i][j] = '-';
						
					} else if(blockAbove(above) && blockLeft(left)) {
						map[i][j] = 'F';
						
					} else if(blockAbove(above) && blockRight(right)) {
						map[i][j] = '7';
						
					} else if(blockBelow(below) && blockLeft(left)) {
						map[i][j] = 'L';
						
					} else if(blockBelow(below) && blockRight(right)) {
						map[i][j] = 'J';
						
					} else {
						noProgess = true;
					}
					
					if( ! noProgess) {
						progress = true;
					}
				}
			}
		}
		
	}
	
	public static void deduceClosedBasedOnPipeDist(char map[][]) {
		
		boolean progress = true;
		int debug = 0;
		
		while(true) {
			
			if(progress == false) {
				debug++;
			}
			
			progress = false;
		
			
			if(debug > 3) {
				break;
			}
			
			for(int i=0; i<map.length; i++) {
				for(int j=0; j<map[0].length; j++) {
					
					if(map[i][j] != '.') {
						continue;
					}
					
					char above = '0';
					char below = '0';
					char left = '0';
					char right = '0';
					
					if(i > 0) {
						above = map[i-1][j];
					}
					if(i < map.length -1 ) {
						below = map[i+1][j];
					}
					if(j > 0) {
						left = map[i][j-1];
					}
					if(j < map[0].length - 1) {
						right = map[i][j+1];
					}
					
					if(above =='.' && map[i][j] == '.') {
						int tmpDist = getPipeDist(map, i, j, i-1, j);
						
						//TODO: check if tmpDist is big enough...
						if(tmpDist != -1) {
							

							boolean noProgess = false;
							
							//Block Above = true
							if(/*blockAbove(above) && */blockBelow(below)) {
								map[i][j] = '-';
								
							} else if(/*blockAbove(above) && */blockLeft(left)) {
								map[i][j] = 'F';
								
							} else if(/*blockAbove(above) && */blockRight(right)) {
								map[i][j] = '7';
								
							} else {

								noProgess = true;
							}

							if( ! noProgess) {
								sopl("Progess 1!");
								findInBetweenPipe(map);
								progress = true;
							}
						}
					}
					
					if(left == '.' && map[i][j] == '.') {
						int tmpDist = getPipeDist(map, i, j, i, j-1);
						
						//TODO: check if tmpDist is big enough...
						if(tmpDist != -1) {

							boolean noProgess = false;
							
							
							//Block LEFT = true
							
							
							if(/*blockLeft(left) && */blockRight(right)) {
								map[i][j] = '|';
								
							} else if(blockAbove(above)/* && blockLeft(left)*/) {
								map[i][j] = 'F';
							
							} else if(blockBelow(below)/* && blockLeft(left)*/) {
								map[i][j] = 'L';
								
							} else {

								noProgess = true;
							}

							if( ! noProgess) {

								sopl("Progess 2!");
								findInBetweenPipe(map);
								progress = true;
							}
							
						}
					}
					
					if(below =='.' && map[i][j] == '.') {
						int tmpDist = getPipeDist(map, i, j, i+1, j);
						
						//TODO: check if tmpDist is big enough...
						if(tmpDist != -1) {
							

							boolean noProgess = false;
							
							//Block Below = true
							
							if(blockAbove(above)/* && blockBelow(below)*/) {
								map[i][j] = '-';
								
							} else if(/*blockBelow(below) && */blockLeft(left)) {
								map[i][j] = 'L';
								
							} else if(/*blockBelow(below) && */blockRight(right)) {
								map[i][j] = 'J';
								
							} else {

								noProgess = true;
							}

							if( ! noProgess) {
								sopl("Progess 3!");
								findInBetweenPipe(map);
								progress = true;
							}
						}
					}
					
					if(right == '.' && map[i][j] == '.') {
						int tmpDist = getPipeDist(map, i, j, i, j+1);
						
						//TODO: check if tmpDist is big enough...
						if(tmpDist != -1) {

							boolean noProgess = false;
							
							//Block RIGHT = true TODO
							

							if(blockLeft(left)/* && blockRight(right)*/) {
								map[i][j] = '|';
								
							} else if(blockAbove(above)/* && blockRight(right)*/) {
								map[i][j] = '7';
								
							} else if(blockBelow(below)/* && blockRight(right)*/) {
								map[i][j] = 'J';
								
							} else {

								noProgess = true;
							}

							if( ! noProgess) {

								sopl("Progess 4!");
								findInBetweenPipe(map);
								progress = true;
							}
							
						}
					}
					
				}
			}
		}
			
	}
	
	public static int getPipeDist(char map[][], int i, int j, int i2, int j2) {
		
		if(map[i][j] != '.' || map[i2][j2] != '.') {
			sopl("Doh!");
			exit(1);
		}
		
		char above = '0';
		char below = '0';
		char left = '0';
		char right = '0';
		
		if(i > 0) {
			above = map[i-1][j];
		}
		if(i < map.length -1 ) {
			below = map[i+1][j];
		}
		if(j > 0) {
			left = map[i][j-1];
		}
		if(j < map[0].length - 1) {
			right = map[i][j+1];
		}
		
		if(i == 2 && j== 0 && i2 == 2 && j2 == 1) {
			if(map[1][0] == '|' && map[1][1] == '|') {
				sopl("Debug!!!");
			}
		}
		if(traceDown(above)) {
			int ret[] = getEndsOfPipe(map, i - 1, j, UP);
			if(ret[0] == i2 && ret[1] == j2) {
				return ret[2];
			}
		}
		

		if(traceUp(below)) {
			int ret[] = getEndsOfPipe(map, i + 1, j, DOWN);
			if(ret[0] == i2 && ret[1] == j2) {
				return ret[2];
			}
		}
		

		if(traceRight(left)) {
			int ret[] = getEndsOfPipe(map, i, j - 1, LEFT);
			if(ret[0] == i2 && ret[1] == j2) {
				return ret[2];
			}
		}

		if(traceLeft(right)) {
			int ret[] = getEndsOfPipe(map, i, j + 1, RIGHT);
			if(ret[0] == i2 && ret[1] == j2) {
				return ret[2];
			}
		}
		
		return -1;
		
	}
	
	public static int UP = 0;
	public static int RIGHT = 1;
	public static int DOWN = 2;
	public static int LEFT = 3;

	private static int[] getEndsOfPipe(char map[][], int i, int j, int prevDir) {
		sopl("End of pipe algo");
		return getEndsOfPipe(map, i, j, prevDir, 0);
	}
	
	private static int[] getEndsOfPipe(char map[][], int i, int j, int prevDir, int lengthPipe) {
		
		// TODO: what if the pipe is long enough to create the loop?
		// TODO: add check for that in 3rd entry...
		
		if(map[i][j] == '.') {
			return new int[] {i, j, lengthPipe};
		}
		
		
		int ret[] = null;
		
		if(traceDown(map[i][j]) && prevDir != UP) {
			ret = getEndsOfPipe(map, i + 1, j, DOWN, lengthPipe + 1);
			
		}
		

		if(traceUp(map[i][j]) && prevDir != DOWN) {
			ret = getEndsOfPipe(map, i - 1, j, UP, lengthPipe + 1);
			
		}
		

		if(traceRight(map[i][j]) && prevDir != LEFT) {
			ret = getEndsOfPipe(map, i, j + 1, RIGHT, lengthPipe + 1);
			
		}
		

		if(traceLeft(map[i][j]) && prevDir != RIGHT) {
			ret = getEndsOfPipe(map, i, j - 1, LEFT, lengthPipe + 1);
			
		}
		if(ret == null) {
			sopl("Doh");
			exit(1);
		}
		
		return ret;
	}
	
	public static void makeClosedLoop(char map[][]) {
		
		
	}
	
	public static boolean isBlock(char c) {
		return c == '#' || c == '0';
	}
	public static boolean traceDown(char c) {
		return c == '7'
				|| c == 'F'
				|| c == '|';
	}
	public static boolean traceUp(char c) {
		return c == 'L'
				|| c == 'J'
				|| c == '|';
	}
	public static boolean blockAbove(char c) {
		return isBlock(c) || c == 'J' || c == 'L' || c == '-';
	}
	public static boolean blockBelow(char c) {
		return isBlock(c) || c == 'F' || c == '7' || c == '-';
	}
	

	
	public static boolean traceLeft(char c) {
		return c == '7'
				|| c == 'J'
				|| c == '-';
	}
	public static boolean traceRight(char c) {
		return c == 'L'
				|| c == 'F'
				|| c == '-';
	}
	public static boolean blockLeft(char c) {
		return isBlock(c) || c == 'J' || c == '7' || c == '|';
	}
	public static boolean blockRight(char c) {
		return isBlock(c) || c == 'F' || c == 'L' || c == '|';
	}
	

	public static long getAnswerScore(char map[][]) {
		long cur = 0L;
		
		for(int i=0; i<map.length; i++) {
			for(int j=0; j<map[0].length; j++) {
				
				long base = 0L;
				
				char c = map[i][j];
				
				if(c == '|') {
					base = 2;
				} else if(c == '-') {
					base = 3;
				} else if(c == 'F') {
					base = 5;
				} else if(c == '7') {
					base = 7;
				} else if(c == 'L') {
					base = 11;
				} else if(c == 'J') {
					base = 13;
				} else if(c == '.'){
					base = 0;
				} else if(c == '#'){
					base = 0;
				} else {
					sopl("oops");
					sopl("C: " + c);
					exit(1);
				}
				
				if(base > 0) {
					
					int posFactor = 1 + i + 1000 * j;
					
					cur += base * posFactor;
					
					//sopl(i + ", " + j + ": " + (posFactor + base));
				}
				
				
				
			}
		}
		
		return cur;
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
