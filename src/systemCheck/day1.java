package systemCheck;
import java.io.File;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import number.IsNumber;
import utils.Mapping;
import utils.Sort;

public class day1 {

	//https://flipflop.slome.org/demo
	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("insystemCheck2026/prob2026in0.txt"));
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
				//sopl(line);
				
			}

			int most = 0;
			int most2 = 0;
			int most3 = 0;
			ArrayList ints = new ArrayList<Integer>();

			int digits[] = new int[10];
			
			Hashtable <String, ArrayList<String>> logs = new Hashtable<String, ArrayList<String>>();
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				String tokens[] = line.split(" ");
				
				String id = tokens[1];
				String value = tokens[0] + "," + tokens[2];
				
				
				//sopl("Go " + line);
				
				if(! logs.containsKey(id)) {
					
					ArrayList<String> newId = new ArrayList<String>();
					newId.add(value);
					logs.put(id, newId);
					
				} else {
					ArrayList<String> listId = logs.get(id);
					listId.add(value);
					
					logs.remove(id);
					logs.put(id, listId);
				}
				
			}
			
			List<String> listKeys = Collections.list(logs.keys());

			long curAnswer = 0;
			
			for(int i=0; i<listKeys.size(); i++) {
				//sopl(listKeys.get(i));
				
				ArrayList<String> listTimes = logs.get(listKeys.get(i));
			
				
				//TODO: sort times.
				for(int j=0; j<listTimes.size(); j++) {
					int swapIndex = j;
					
					int tswap = pint(listTimes.get(j).split(",")[0].split("=")[1]);
					
					for(int k=j+1; k<listTimes.size(); k++) {
						
						int curT = pint(listTimes.get(k).split(",")[0].split("=")[1]);
						
						if(curT < tswap) {
							tswap = curT;
							swapIndex = k;
						}
					}
					
					String tmp = listTimes.get(j);
					listTimes.set(j, listTimes.get(swapIndex));
					listTimes.set(swapIndex, tmp);
				}
				
				// part1: go through sorted list and figure out what was off the longest.
				
				
				boolean curEnabled = true;
				int disabledStartTime = -1;

				//sopl();
				//sopl();
				for(int j=0; j<listTimes.size(); j++) {
					
					String tokens[] = listTimes.get(j).split(",");
					
					
					int time = pint(tokens[0].split("=")[1]);
					
					boolean disabled = tokens[1].equals("disabled");
					
					if(disabled) {
						if(curEnabled) {
							disabledStartTime = time;
						} else {
							sopl("Warning");
							exit(1);
						}
						
						curEnabled = false;
					} else {
						
						if(! curEnabled) {
							int timeDisabled = time - disabledStartTime;
							
							if(timeDisabled > curAnswer) {
								curAnswer = timeDisabled;
							}
							curEnabled = true;
						} else {
							sopl("Warning 2");
							exit(1);
						}
					}
					
					//sopl(listTimes.get(j));
				}
			}

			sopl("Answer part 1: " + curAnswer);
			sopl();
			sopl();
			sopl();
			
			curAnswer = 0;
			//part2:
			//longest minDowntime
			
			int indexes[] = new int[listKeys.size()];
			
			boolean curDisabled[] = new boolean[listKeys.size()];
			boolean nextDisabled[] = new boolean[listKeys.size()];
			boolean done[] =new boolean[listKeys.size()];
			
			
			int prevTimes[] = new int[listKeys.size()];
			int nextTimes[] = new int[listKeys.size()];
			
			//int numEnabled = listKeys.size();
			
			int maxDisabled = 0;
			int maxTimeMinEnabled = -1;

			int curTimeNDisabled = 0;
			
			int nextTimeNEnabled = 0;
			
			while(true) {
				sopl("....");
				
				boolean isDoneSoFar = true;
				
				int curMinTime = -1;
				
				int numCurDisabled = 0;
				for(int i=0; i<curDisabled.length; i++) {
					if(curDisabled[i]) {
						numCurDisabled++;
					}
				}
				
				for(int i=0; i<listKeys.size(); i++) {

					ArrayList<String> listTimes = logs.get(listKeys.get(i));
					
					//sopl(listKeys.get(i));
					
					//if(listKeys.get(i).equals("#21")) {
					//	sopl("Debug");
					//}
					
					if(indexes[i] < listTimes.size()) {
						isDoneSoFar = false;
					} else {
						done[i] = true;
						continue;
					}
					
					
					nextTimes[i] = pint(listTimes.get(indexes[i]).split(",")[0].split("=")[1]);
					nextDisabled[i] = listTimes.get(indexes[i]).split(",")[1].equals("disabled");
					
					if(curMinTime == -1 || curMinTime > nextTimes[i]) {
						curMinTime = nextTimes[i];
					}
				}

				
				if(isDoneSoFar) {
					break;
				}
				
				int nextNumDisabled = numCurDisabled;

				sopl("curMinTime: " + curMinTime);
				
				for(int i=0; i<listKeys.size(); i++) {
					if(done[i]) {
						continue;
					}
					
					if(nextTimes[i] == curMinTime) {

						indexes[i]++;
						
						if(nextDisabled[i]) {
							sopl(listKeys.get(i) + ","+curMinTime + ",disabled");
						} else {
							sopl(listKeys.get(i) + ","+curMinTime + ",enabled");
						}
						
						if(nextDisabled[i] && curDisabled[i] == false) {
							
							curDisabled[i] = true;
							prevTimes[i] = curMinTime;
							nextNumDisabled++;
							
						} else if(nextDisabled[i] == false && curDisabled[i] == true){

							curDisabled[i] = false;
							prevTimes[i] = -1;
							nextNumDisabled--;
							
						} else {
							sopl("oops 123!");
							exit(1);
						}
						

						
					}
				}
				
				if(nextNumDisabled == numCurDisabled) {
					// do nothing
				} else if(nextNumDisabled < numCurDisabled) {
					
					curTimeNDisabled = curMinTime;
					
					
				} else if(nextNumDisabled > numCurDisabled) {
					
					nextTimeNEnabled = curMinTime;
					
					if((numCurDisabled == maxDisabled && nextTimeNEnabled - curTimeNDisabled > maxTimeMinEnabled)
							|| (numCurDisabled > maxDisabled) ) {
						
						maxDisabled = numCurDisabled;
						maxTimeMinEnabled = nextTimeNEnabled - curTimeNDisabled;
						sopl("Max Disabled = " + numCurDisabled);
						sopl("maxTimeMinEnabled= " + maxTimeMinEnabled);
					}
				}
				
				if(curMinTime == 45947) {
					sopl("At end:");
					sopl("numCurDisabled: " + numCurDisabled);
					sopl("maxDisabled: " + maxDisabled);
					
				}
			}
			
			
			
			System.out.println("Answer part 2: " + maxTimeMinEnabled);
			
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
