package flipflop2026;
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

public class prob6again3 {

	//https://flipflop.slome.org/demo
	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("inflipflop2026/prob2026in6.txt"));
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
			long cur = 0L;
			ArrayList ints = new ArrayList<Integer>();

			int digits[] = new int[10];
			
			int startI = -1;
			int startJ = -1;
			
			char map[][] = new char[lines.size()][lines.get(0).length()];
			for(int i=0; i<lines.size(); i++) {
				for(int j=0; j<lines.get(0).length(); j++) {
					map[i][j] = lines.get(i).charAt(j);
					
					if(map[i][j] == 'S') {
						startI = i;
						startJ = j;
					}
				}
			}

			int gearsRot[][] =  getGears(map, startI, startJ);
			
			String ret = "";
			long ret2 = 0;
			for(int i=0; i<lines.size(); i++) {
				for(int j=0; j<lines.get(0).length(); j++) {
					
					if(isLight(map, i, j)) {
						
						if(gearsRot[i][j] == 1) {
							ret += 1;
							ret2 = 2*ret2 + 1;
						} else if(gearsRot[i][j] == 2){
							ret += 0;
							ret2 = 2*ret2 + 0;
						} else {
							//sopl("Warning: gear not touched at " + i + " and " + j);
						}
						sop(gearsRot[i][j]);
					} else if(gearsRot[i][j] > 0){
						sop(gearsRot[i][j] + 2);
					} else {
						sop(" ");
					}
					
				}
				sopl();
			}
			sopl();
			
			
			
			sopl("Answer: " + ret);
			sopl("Answer: " + ret2);
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	public static int[][] getGears(char map[][], int startI, int startJ) {
		
		int ret[][] = new int[map.length][map[0].length];
		
		ret[startI][startJ] = 1;
		
		return getGears(map, startI, startJ, ret);
	}
	
	public static int[][] getGears(char map[][], int i, int j, int ret[][]) {
		
		int curGear = ret[i][j];
		
		for(int i2=i-1; i2<=i+1; i2++) {
			for(int j2=j-1; j2<=j+1; j2++) {
				
				if(i2<0 || j2 <0 || i2 >= map.length || j2 >= map[0].length) {
					continue;
				}
				
				if(ret[i2][j2] != 0) {
					continue;
				}
				
				if(i2 == i ^ j2 == j) {
					
					if(isGear(map, i2, j2) || isLight(map, i2, j2)) {
						
						if(curGear == 1) {
							ret[i2][j2] = 2;
							
						} else{

							ret[i2][j2] = 1;
						}
						
						ret = getGears(map, i2, j2, ret);
					
					} else if(isBlueTooth(map, i2, j2)) {
						int newCoord[] = getBlueToothLinkCoord(map, i2, j2);
						
						if( ! isPrimeGear(map, newCoord[0], newCoord[1])) {
							
							if(curGear == 1) {
								ret[i2][j2] = 2;
								ret[newCoord[0]][newCoord[1]] = 1;
							} else{
	
								ret[i2][j2] = 1;
								ret[newCoord[0]][newCoord[1]] = 2;
							}
							
							ret = getGears(map, newCoord[0], newCoord[1], ret);
						}
					}
				}
			}
		}
		
		return ret;
	}
	
	public static boolean isGear(char map[][], int i, int j) {
		
		return map[i][j] == '#' || map[i][j] == '3';
	}

	public static boolean isLight(char map[][], int i, int j) {
		
		return map[i][j] == '*';
	}
	
	public static boolean isBlueTooth(char map[][], int i, int j) {
		
		return (map[i][j] >= 'a' && map[i][j] <= 'z') || (map[i][j] >= 'A' && map[i][j] <= 'Z');
	}

	public static int[] getBlueToothLinkCoord(char map[][], int i, int j) {
		char target = getBlueToothLinkChar(map, i, j);
		
		for(int i2=0; i2<map.length; i2++) {
			for(int j2=0; j2<map[0].length; j2++) {
				if(map[i2][j2] == target) {
					return new int[] {i2, j2};
				}
			}
		}
		
		return null;
	}
	
	public static char getBlueToothLinkChar(char map[][], int i, int j) {
		
		if(map[i][j] >= 'a' && map[i][j] <= 'z') {
			return (char)(map[i][j] + 'A' - 'a');
		} else if(map[i][j] >= 'A' && map[i][j] <= 'Z') {
			return (char)(map[i][j] + 'a' - 'A');
		} else {
			sopl("ERROR");
			exit(1);
			return 0;
		}
	}
	
	public static boolean primes[] = new boolean[1000];
	
	static {
		
		for(int i=2; i<primes.length; i++) {
			primes[i] = true;
		}
		
		for(int div=2; div <= primes.length / (div * div); div++) {
		
			if(primes[div] == false) {
				continue;
			}
			for(int i=2; i*div < primes.length; i++) {
				
				primes[i*div] = false;
			}
		}
		sopl("Primes:");
		for(int i=0; i<primes.length; i++) {
			if(primes[i]) {
				sopl(i);
			}
		}
	}
	
	public static boolean isPrimeGear(char map[][], int i, int j) {
		
		sopl("Output " + map[i][j] + ": " + getNumGears(map, i, j));
		if(primes[getNumGears(map, i, j)]) {
			sopl("Is prime (true)");
		} else {
			sopl("Is not prime (false)");
		}
		
		return primes[getNumGears(map, i, j)];
		
	}
	public static int getNumGears(char map[][], int i, int j) {
		
		boolean explored[][] = new boolean[map.length][map[0].length];
		
		return getNumGears(map, i, j, explored);
	}

	public static int getNumGears(char map[][], int i, int j, boolean explored[][]) {
		int ret = 0;
		
		if(isGear(map, i, j)) {
			ret++;
		}
		
		explored[i][j] = true;
		
		for(int i2=i-1; i2<=i+1; i2++) {
			for(int j2=j-1; j2<=j+1; j2++) {
				
				if(i2<0 || j2 <0 || i2 >= map.length || j2 >= map[0].length) {
					continue;
				}
				
				if(explored[i2][j2]) {
					continue;
				}
				
				if(i2 == i ^ j2 == j) {
					
					if(isGear(map, i2, j2) || isLight(map, i2, j2)) {

						ret += getNumGears(map, i2, j2, explored);
						
					
					} else if(isBlueTooth(map, i2, j2)) {
						//pass
					}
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
