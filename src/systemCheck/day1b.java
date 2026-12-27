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

public class day1b {

	//https://flipflop.slome.org/demo
	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("insystemCheck2026/prob2026in1.txt"));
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
			//boolean nextDisabled[] = new boolean[listKeys.size()];
			boolean done[] =new boolean[listKeys.size()];
			
			
			int prevTimes[] = new int[listKeys.size()];
			int nextTimes[] = new int[listKeys.size()];
			
			//int numEnabled = listKeys.size();
			
			int maxDisabled = 0;
			int timeMaxDisabled = -1;

			int startTimeNDisabled = 0;
			
			int prevNumDisabled = 0;
			
			
			for(int i2=0; i2<lines.size(); i2++) {
				
				line = lines.get(i2);
				String tokens[] = line.split(" ");
				String id = tokens[1];
				
				int curTime = pint(tokens[0].split("=")[1]);
				
				boolean disabled = tokens[2].equals("disabled");
				
				int nextIndex = -1;
				for(int j=0; j<listKeys.size(); j++) {
					if(listKeys.get(j).equals(id)) {
						nextIndex = j;
						break;
					}
				}
				if(nextIndex == -1)
				{
					sopl("Next index not found!");
					exit(1);
				}
				
				//sopl("....");
				
				if(disabled) {
					if(curDisabled[nextIndex]) {
						sopl("Oops! Double disabled");
					}
					curDisabled[nextIndex] = true;
					
					
					
				} else {
					if(! curDisabled[nextIndex]) {
						sopl("Oops! Double enabled");
					}
					curDisabled[nextIndex] = false;
					
					
				}
				
				sopl("---");

				int nextTime = -1;
				if(i2 < lines.size() - 1) {
					nextTime = pint(lines.get(i2+1).split(" ")[0].split("=")[1]);
				} else {
					nextTime = curTime;
				}
				
				
				if(i2==lines.size() - 1
						|| nextTime > curTime) {
					//Only check # disabled after the time step...
					//Annoying!
					
					
					
					int curNumDisabled = 0;
					for(int j=0; j<curDisabled.length; j++) {
						if(curDisabled[j]) {
							curNumDisabled++;
						}
					}

					if(curNumDisabled > prevNumDisabled) {
						startTimeNDisabled = curTime;
					}
					
					if(curNumDisabled >= prevNumDisabled) {
						
						if(startTimeNDisabled == -1) {
							//pass
							
						} else if((curNumDisabled == maxDisabled && nextTime - startTimeNDisabled > timeMaxDisabled)
								|| curNumDisabled > maxDisabled ) {
							maxDisabled = curNumDisabled;
							timeMaxDisabled = nextTime - startTimeNDisabled;
							sopl("maxDisabled: " + maxDisabled);
							sopl("curTime: " + curTime);
							sopl("curID: " + id);
							sopl("timeMaxDisabled: " + timeMaxDisabled);
						}
						
						
					} else {

						startTimeNDisabled = -1;
					}

					prevNumDisabled = curNumDisabled;
					
				}
				
				
			}
			
			
			
			System.out.println("Answer part 2: " + timeMaxDisabled);
			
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
