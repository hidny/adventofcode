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

public class prob9c2 {

	//https://flipflop.slome.org/demo
	
	//LOL! There's a bug! But I didn't hit the bug...
	// Dist from last portal is needed in case you want to:
	// 1) move from location you portaled into.
	// 2) make a distance portal
	// 3) and then move back to original portal.
	// That edge case didn't come up!
	
	// I still don't know the fix. :(
	
	//ex:
/*
 ##############
 #E    #      #
 #            #
 #            #
 #            #
#             #
#             #
# #           #
# #           #
# #          ##
#S#           #
###############
Answer should be 7, but the algo gets 8...

UPDATE: I think I fixed it! (See: "sopl("EDGE CASE FIX!");")
 */
	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("inflipflop2026/prob2026in9.txt"));
			//in = new Scanner(new File("inflipflop2026/edgeCasep9.txt"));
			//edgeCasep9.txt
			//in = new Scanner(new File("inflipflop2026/prob2026in0.txt"));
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

			int portalBesideNext = 0;
			String firstKey = startI + "," + startJ + "," + portalBesideNext;
			queue.add(firstKey);
			
			HashMap<String, Integer> visited = new HashMap<String, Integer>();
			
			visited.put(firstKey, 0);
			
			String endCoord = endI + "," + endJ;
			
			int minDebug[][] = new int[map.length][map[0].length];
			boolean minFound[][] = new boolean[map.length][map[0].length];
			minFound[startI][startJ] = true;
			
			
			while(queue.isEmpty() == false) {
				
				String cur = queue.remove();
				//sopl(cur);
				int dist = visited.get(cur);
				
				int curI = pint(cur.split(",")[0]);
				int curJ = pint(cur.split(",")[1]);
				
				int portalBesidePrev = pint(cur.split(",")[2]);
				
				//sopl(cur);

				if((curI +","+curJ).equals(endCoord)) {
					sopl("Answer: " + dist);
					break;
				}
				
				
				for(int i=curI-1; i<=curI+1; i++) {
					for(int j=curJ-1; j<=curJ+1; j++) {
						
						if(i == curI ^ j == curJ) {
							
							if(map[i][j] == '#') {
								continue;
							}
							
							portalBesideNext = 0;
							if(portalBesidePrev == 1 && distToWall(i, j, map) > distToWall(curI, curJ, map)) {
								//Edge case fix:
								portalBesideNext = portalBesidePrev;
								sopl("EDGE CASE FIX!");
							}
							String next = i +"," + j + "," + portalBesideNext;
							
							if(visited.containsKey(next) && dist + 1 >= visited.get(next)) {
								continue;
							}
							if(visited.containsKey(next)) {
								visited.remove(next);
							}
							
							visited.put(next, dist+1);
							
							if(minFound[i][j] == false) {
								minDebug[i][j] = dist+1;
								minFound[i][j] = true;
							}
							
							
							queue.add(next);
							//sopl("Add: " + next);
							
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
								
								portalBesideNext = 1;
								String next = i +"," + j2 + "," + portalBesideNext;
								
								int newDist = dist + 2 + distToWall(curI, curJ, map) - portalBesidePrev;

								if(i == 1 && j == 2) {
									sopl("Debug2 " + newDist);
								}
								
								if(visited.containsKey(next) && newDist >= visited.get(next)) {
									continue;
								}
								if(visited.containsKey(next)) {
									visited.remove(next);
								}
								visited.put(next, newDist);
								
								if(minFound[i][j2] == false) {
									minDebug[i][j2] = newDist;
									minFound[i][j2] = true;
								}
								
								queue.add(next);
								//sopl("Add portal: " + next);
								
							} else if(j == curJ) {
								
								int diff = i - curI;
								int i2 = i;
								
								while(map[i2][j] != '#') {
									i2 += diff;
								}
								i2-=diff;

								portalBesideNext = 1;
								String next = i2 +"," + j + "," + portalBesideNext;

								int newDist = dist + 2 + distToWall(curI, curJ, map) - portalBesidePrev;

								
								if(visited.containsKey(next) && newDist >= visited.get(next)) {
									continue;
								}
								if(visited.containsKey(next)) {
									visited.remove(next);
								}

								visited.put(next, newDist);

								if(minFound[i2][j] == false) {
									minDebug[i2][j] = newDist;
									minFound[i2][j] = true;
								}
								
								queue.add(next);
								//sopl("Add portal 2: " + next);
								
							} else {
								exit(1);
							}
						}
					}
				}
				
				
			}
			

			sopl();
			for(int i=0; i<map.length; i++) {
				for(int j=0; j<map[0].length; j++) {
					if(map[i][j] == '#') {
						sop("#");
					} else {
						sop(minDebug[i][j] % 10);
					}
				}
				sopl();
			}
			sopl();
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}

	public static int distToWall(int startI, int startJ, char map[][]) {
		LinkedList<String> queue = new LinkedList<String>();
		
		queue.add(startI + "," + startJ);
		
		HashMap<String, Integer> visited = new HashMap<String, Integer>();
		visited.put(startI + "," + startJ, 0);
		
		
		while(queue.isEmpty() == false) {
			
			String cur = queue.remove();
			int dist = visited.get(cur);
			
			int curI = pint(cur.split(",")[0]);
			int curJ = pint(cur.split(",")[1]);
			
			for(int i=curI-1; i<=curI+1; i++) {
				for(int j=curJ-1; j<=curJ+1; j++) {
					
					if(i == curI ^ j == curJ) {
						
						if(map[i][j] == '#') {
							if(dist + 1 > 1) {
								//sopl("HEEEEY");
							} else {
								//sopl("just 1");
							}
							return dist+1;
						}
						
						String next = i +"," + j;
						
						if(visited.containsKey(next) ) {
							continue;
						}
						
						visited.put(next, dist+1);
						
						queue.add(next);
						
					}
				}
			}
		}
		
		exit(1);
		return -100;
		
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
/*CAKE:
 *             ,:/+/-
            /M/              .,-=;//;-
       .:/= ;MH/,    ,=/+%$XH@MM#@:
      -$##@+$###@H@MMM#######H:.    -/H#
 .,H@H@ X######@ -H#####@+-     -+H###@X
  .,@##H;      +XM##M/,     =%@###@X;-
X%-  :M##########$.    .:%M###@%:
M##H,   +H@@@$/-.  ,;$M###@%,          -
M####M=,,---,.-%%H####M$:          ,+@##
@##################@/.         :%H##@$-
M###############H,         ;HM##M$=
#################.    .=$M##M$=
################H..;XM##M$=          .:+
M###################@%=           =+@MH%
@#################M/.         =+H#X%=
=+M###############M,      ,/X#H+:,
  .;XM###########H=   ,/X#H+:;
     .=+HM#######M+/+HM@+=.
         ,:/%XM####H/.
              ,.:=-.
*/
