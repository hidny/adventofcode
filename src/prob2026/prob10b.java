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

public class prob10b {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("in2026/prob2026in0.txt"));
			//in = new Scanner(new File("in2026/prob2026in10.txt"));
			int numTimes = 0;
			 
			int count = 0;
			boolean part2 = false;
			String line = "";

			
			Hashtable<Long, Integer> trail = new Hashtable<Long, Integer>();
			
			ArrayList <String>lines = new ArrayList<String>();
			
			
		
			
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
			
			cur = getDistances(lines);


			sopl("Answer: " + cur);
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	
	public static long getDistances(ArrayList <String>lines) {
		
		long ret = 1L;
		
		String locations = "";
		
		for(int i=0; i<lines.size(); i++) {
			
			if(lines.get(i).length() == 0 && locations.length() > 0) {
				long tmp = getDistanceBroadcast(lines, locations);
				
				sopl(tmp);
				
				ret *= tmp;
				sopl();
				
				locations = "";
				
			}
			
			for(int j=0; j<lines.get(i).length(); j++) {
				if(lines.get(i).charAt(j) == '@') {
					
					
					locations += i + "," + j + ",";
					
				}
			}
		}
		
		if(locations.length() > 0) {
			long tmp = getDistanceBroadcast(lines, locations);
			
			sopl(tmp);
			
			ret *= tmp;
			sopl();
		}
		
		return ret;
	}

	public static long getDistanceBroadcast(ArrayList <String>lines, String locations) {
		
		sopl("?????");
		for(int i=1; true; i++) {
			sopl("getDistanceBroadcast with target: " + i);
			long temp = getDistanceBroadcast(lines, locations, i);
			if(temp >= 0) {
				
				sopl("Answer for subprob: " + temp);
				return temp;
			}
		}
		
	}
			
	public static long getDistanceBroadcast(ArrayList <String>lines, String locations, int target) {
		
		if(locations.endsWith(",")) {
			locations = locations.substring(0, locations.length() - 1);
		}
		
		LinkedList<String> queue = new LinkedList<String>();
		HashSet<String> found = new HashSet<String>();
		
		queue.add(locations +"," + 0);
		found.add(locations);
		
		//Hashtable<String, String> curDirDebug = new Hashtable<String, String>();
		//curDirDebug.put(locations +"," + 0, "");
		
		
		while(queue.isEmpty() == false) {
			
			String cur = queue.remove();
			String origTokens[] = cur.split(",");
			
			int dist = pint(origTokens[origTokens.length - 1]);
			
			//String curDirDebugString = curDirDebug.get(cur);
			
			boolean shelterSoFar = true;
			for(int k=0; k+1<origTokens.length; k+=2) {
				
				int curI = pint(origTokens[k]);
				int curJ = pint(origTokens[k+1]);
				
				if(lines.get(curI).charAt(curJ) != 'S') {
					shelterSoFar = false;
					break;
				}
				
				if(dist + getDistance(lines, curI, curJ) > target) {
					return -1;
				}
			}
			if(shelterSoFar) {
				//sopl("curDirDebugString at end: " + curDirDebugString);
				return dist;
			}
			//sopl("cur: " + cur);
			
			
			for(int i2=-1; i2<=1; i2++) {
				for(int j2=-1; j2<=1; j2++) {
					
					if(i2 == 0 ^ j2 == 0) {
						
						String newLocations = "";
						
						for(int k=0; k+1<origTokens.length; k+=2) {
							
							int tmpI = pint(origTokens[k]) + i2;
							int tmpJ = pint(origTokens[k+1]) + j2;
							
							
							if(lines.get(tmpI).charAt(tmpJ) != '#') {
								newLocations += tmpI + "," + tmpJ + ",";
							} else {
								newLocations += pint(origTokens[k]) + "," +  pint(origTokens[k+1]) + ",";
							}
							
							
							
						}
						
						if(newLocations.endsWith(",")) {
							newLocations = newLocations.substring(0, newLocations.length() - 1);
						}

						if(found.contains(newLocations) == false) {
							
							found.add(newLocations);
							queue.add(newLocations + "," + (dist + 1));
							

							/*String curDirDebugString2 = curDirDebugString;
							if(i2 < 0) {
								curDirDebugString2 += "U";
							} else if(i2 > 0) {
								curDirDebugString2 += "D";
							} else if(j2 > 0) {
								curDirDebugString2 += "R";
							} else if(j2 < 0) {
								curDirDebugString2 += "L";
							} else {
								exit(1);
							}
							sopl(newLocations + "," + (dist + 1) + ": " + curDirDebugString2);
							curDirDebug.put(newLocations + "," + (dist + 1), curDirDebugString2);
							
							 */
						}
						
					}
				}
			}
			
		}
		
		return -1;
		
	}
	//RRRR DLLL LDDD DRRU URRD D

	
	public static long getDistance(ArrayList <String>lines, int startI, int startJ) {
		
		if(lines.get(startI).charAt(startJ) == 'S') {
			return 0;
		}
		
		LinkedList<String> queue = new LinkedList<String>();
		HashSet<String> found = new HashSet<String>();
		
		queue.add(startI + "," + startJ +"," + 0);
		found.add(startI + "," + startJ);
		
		
		while(queue.isEmpty() == false) {
			
			String cur = queue.remove();
			String token[] = cur.split(",");
			int i = pint(token[0]);
			int j = pint(token[1]);
			int dist = pint(token[2]);
			
			for(int i2=i-1; i2<=i+1; i2++) {
				for(int j2=j-1; j2<=j+1; j2++) {
					
					if(i2 == i ^ j2 == j && found.contains(i2 +"," + j2) == false) {
						
						found.add(i2 +"," + j2);
						
						if(lines.get(i2).charAt(j2) != '#') {
							
							queue.add(i2 + "," + j2 +"," + (dist + 1));
						}
						
						if(lines.get(i2).charAt(j2) == 'S') {
							return dist + 1;
						}
					}
				}
			}
			
		}
		
		return -1;
		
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
