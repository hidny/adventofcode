package flipflop2026;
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

public class prob9b {

	//https://flipflop.slome.org/demo
	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("inflipflop2026/prob2026in9.txt"));
			//in = new Scanner(new File("inflipflop2026/prob2026in9.txt"));
			int numTimes = 0;
			 
			int count = 0;
			boolean part2 = false;
			String line = "";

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
				
			}

			int most = 0;
			int most2 = 0;
			int most3 = 0;
			ArrayList ints = new ArrayList<Integer>();

			int digits[] = new int[10];
			
			char map[][] = new char[lines.size()][lines.get(0).length()];
			
			int startI = -1;
			int startJ = -1;
			
			int endI = -1;
			int endJ = -1;
			
			for(int i=0; i<lines.size(); i++) {
				
				for(int j=0; j<lines.get(0).length(); j++) {
					
					map[i][j] = lines.get(i).charAt(j);
					
					if(map[i][j] == 'S') {
						startI = i;
						startJ = j;
						
					} else if(map[i][j] == 'E') {
						endI = i;
						endJ = j;
					}
				}
				
			}

			LinkedList<String> queue = new LinkedList<String>();
			
			queue.add(startI + "," + startJ);
			
			HashMap<String, Integer> visited = new HashMap<String, Integer>();
			
			visited.put(startI + "," + startJ, 0);
			
			String endCoord = endI + "," + endJ;
			
			while(queue.isEmpty() == false) {
				
				String cur = queue.remove();
				int dist = visited.get(cur);
				
				int curI = pint(cur.split(",")[0]);
				int curJ = pint(cur.split(",")[1]);
				
				sopl(cur);

				if(cur.equals(endCoord)) {
					sopl("Answer: " + dist);
					break;
				}
				
				
				for(int i=curI-1; i<=curI+1; i++) {
					for(int j=curJ-1; j<=curJ+1; j++) {
						
						if(i == curI ^ j == curJ) {
							
							if(map[i][j] == '#') {
								continue;
							}
							
							String next = i +"," + j;
							
							if(visited.containsKey(next)) {
								continue;
							}
							
							visited.put(next, dist+1);
							
							queue.add(next);
							sopl("Add: " + next);
							
						} else {
							continue;
						}
					}
				}
				
				
				//Portal:
				for(int i=curI-1; i<=curI+1; i++) {
					for(int j=curJ-1; j<=curJ+1; j++) {
						
						if(i == curI ^ j == curJ) {
							
							if(map[i][j] == '#') {
								continue;
							}
							
							if(i == curI) {
								
								int diff = j - curJ;
								int j2 = j;
								
								while(map[i][j2] != '#') {
									j2 += diff;
								}
								j2-=diff;
								
								String next = i +"," + j2;
								
								if(visited.containsKey(next)) {
									continue;
								}
								
								visited.put(next, dist+1);
								
								queue.add(next);
								sopl("Add portal: " + next);
								
							} else if(j == curJ) {
								
								int diff = i - curI;
								int i2 = i;
								
								while(map[i2][j] != '#') {
									i2 += diff;
								}
								i2-=diff;
								
								String next = i2 +"," + j;
								
								if(visited.containsKey(next)) {
									continue;
								}
								
								visited.put(next, dist+1);
								
								queue.add(next);
								sopl("Add portal 2: " + next);
								
							} else {
								exit(1);
							}
						}
					}
				}
				
				
			}
			
			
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
