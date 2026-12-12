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

public class prob7b {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
			in = new Scanner(new File("in2026/prob2026in7.txt"));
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
			
			Hashtable <String, String> locations = new Hashtable <String, String>();
			
			ArrayList<prob7LinedUpEntries> linedUp = new ArrayList<prob7LinedUpEntries>();
			
			for(int i=0; i<lines.size(); i++) {
				line = lines.get(i);
				String tokens[] = line.split(" ");
				
				if(line.contains("is between")) {
					
					linedUp.add(new prob7LinedUpEntries(line));
					
				}
			}
			
			sopl("Num lined up:  " + linedUp.size());
			
			boolean progress2 = true;
			while(progress2) {
				
				progress2 = false;
				sopl("Progress2");
				
				for(int i=0; i<linedUp.size(); i++) {
					
					prob7LinedUpEntries tempI = linedUp.get(i);
					
					
					for(int j=i+1; j<linedUp.size(); j++) {
	
						
						prob7LinedUpEntries tempJ = linedUp.get(j);
						
						if(prob7LinedUpEntries.checkIfBothListsAlligned(tempI, tempJ)) {
							
							sopl("Merge:");
							tempI.printLine();
							tempJ.printLine();
							
							linedUp.set(i, prob7LinedUpEntries.mergeLists(tempI, tempJ));
							linedUp.remove(j);
							
							tempI = linedUp.get(i);
							sopl(" = ");
							tempI.printLine();
							sopl();
							sopl();
							
							j = i;
							progress2 = true;
						}
						
					}
				}
			}

			sopl("Num lined up2:  " + linedUp.size());
			sopl();
			
			sopl("4 in a row:");
			for(int i=0; i<linedUp.size(); i++) {
				if(linedUp.get(i).linedUp.size() > 3) {
					linedUp.get(i).printLine();
				}
			}
			sopl("End 4 in a row");
			sopl();
		
			

			HashSet<String> items = new HashSet<String>();;
			HashSet<String> isRelative = new HashSet<String>();
			
			for(int i=0; i<lines.size(); i++) {
				line = lines.get(i);
				String tokens[] = line.split(" ");
				
				if(line.contains(" from ")) {

					String lhs = tokens[0];
					String rhs = tokens[tokens.length -1];
					isRelative.add(lhs + "," + rhs);
					isRelative.add(rhs + "," + lhs);
					
					items.add(rhs);
					items.add(lhs);
					
				}
			}
			
			Object itemList[] = items.toArray();
			
			int numRelative = 0;
			progress2 = true;
			while(progress2) {
				
				progress2 = false;
				sopl("Progress2");
				
				for(int i=0; i<itemList.length; i++) {
					for(int j=i+1; j<itemList.length; j++) {
						
						for(int k=0; k<itemList.length; k++) {
							
							if(isRelative.contains(itemList[i] + "," + itemList[k])
									&& isRelative.contains(itemList[j] + "," + itemList[k])
									&& ! isRelative.contains(itemList[i] + "," + itemList[j]) ) {
								
								progress2 = true;
								
								isRelative.add(itemList[i] + "," + itemList[j]);
								isRelative.add(itemList[j] + "," + itemList[i]);
								numRelative++;
							}
						}
					}
				}
				
			}
			
			sopl("Num extra relatives found: " + numRelative);
			
			while(locations.containsKey("X") == false) {
				
				boolean progress = false;
				
				for(int i=0; i<lines.size(); i++) {
					
					line = lines.get(i);
	
					//sopl("line:");
					//sopl(line);
					
					String tokens[] = line.split(" ");
					
					String lhs = tokens[0];
					
					if(line.contains("is at")) {
						
						if(locations.containsKey(lhs) == false) {
							locations.put(lhs, tokens[3]);
							progress = true;
							
						}
						
					} else if(line.contains(" from ")) {
						
						String rhs = tokens[tokens.length -1];
						
						if(locations.containsKey(lhs) ^ locations.containsKey(rhs) ) {
							
							int dx = pint(tokens[2].split(",")[0]);
							int dy = pint(tokens[2].split(",")[1]);
							

							
							if(locations.containsKey(lhs) == false) {
								
								String coord[] = locations.get(rhs).split(",");
								
								int x = pint(coord[0]);
								int y = pint(coord[1]);
								
								locations.put(lhs, (x + dx) + "," + (y + dy));
								progress = true;
								
							} else if(locations.containsKey(rhs) == false) {
								
								String coord[] = locations.get(lhs).split(",");
								
								int x = pint(coord[0]);
								int y = pint(coord[1]);
								
								locations.put(rhs, (x - dx) + "," + (y - dy));
								progress = true;
								
							} else {
								sopl("Should not happen");
								exit(1);
							}
						}
						
					} else if(line.contains("is between")) {
						
						String X = tokens[3];
						String Y = tokens[5];
						
						if(locations.containsKey(lhs) == false
								&& locations.containsKey(X)
								&& locations.containsKey(Y)) {
							
							//String coord1[] = locations.get(lhs).split(",");
							String coord2[] = locations.get(X).split(",");
							String coord3[] = locations.get(Y).split(",");
							
							int x1 = pint(coord2[0]);
							int y1 = pint(coord2[1]);
	
							int x2 = pint(coord3[0]);
							int y2 = pint(coord3[1]);
							
							locations.put(lhs, ((x1 + x2)/2) + "," + ((y1 + y2)/2));
							progress = true;
							
						} else if(locations.containsKey(lhs)
								&& locations.containsKey(X) == false
								&& locations.containsKey(Y)) {
	
							String coord1[] = locations.get(lhs).split(",");
							//String coord2[] = locations.get(X).split(",");
							String coord3[] = locations.get(Y).split(",");
							
	
							int x1 = pint(coord1[0]);
							int y1 = pint(coord1[1]);
	
							int x2 = pint(coord3[0]);
							int y2 = pint(coord3[1]);
							
	
							locations.put(X, (x1 - (x2-x1)) + "," + (y1 - (y2-y1)));
							progress = true;
							
						} else if(locations.containsKey(lhs)
								&& locations.containsKey(X)
								&& locations.containsKey(Y) == false) {
							
	
							String coord1[] = locations.get(lhs).split(",");
							String coord2[] = locations.get(X).split(",");
							//String coord3[] = locations.get(Y).split(",");
							
	
							int x1 = pint(coord1[0]);
							int y1 = pint(coord1[1]);
							
							int x2 = pint(coord2[0]);
							int y2 = pint(coord2[1]);
	
	
							locations.put(Y, (x1 - (x2-x1)) + "," + (y1 - (y2-y1)));
							progress = true;
						}
					}
				}
				
				
				
				for(int i=0; i<linedUp.size(); i++) {
					
					prob7LinedUpEntries tempI = linedUp.get(i);
					//if(tempI.linedUp.size() > 3) {
					//	sopl("...");
					//}
					if(tempI.areTwoEntriesInLineKnown(locations) && ! tempI.areAllEntriesInLineKnown(locations)) {
						sopl("found 2 entries in line");
						tempI.printLine();
					}
					if(tempI.areTwoEntriesInLineKnown(locations)) {
						
						if(tempI.linedUp.size() > 3) {
							sopl("??????????");
							exit(1);
						}
						
						if( ! tempI.areAllEntriesInLineKnown(locations)) {

							progress = true;

							tempI.solveEntriesInLine(locations, lines);

							sopl();
							sopl("'solve' ");
							tempI.printLine();
							
						} else {
							sopl();
							sopl("Just remove line...");
							tempI.printLine();
						}
						
						linedUp.remove(i);
						i--;
						
					}
					
					if( tempI.isOneEntryInLineKnownAndRelativeKnown(locations, isRelative)) {
						
						sopl("Jackpot!");
						tempI.printLine();
						
						exit(1);
					}
				}
				
				//TODO:
				// Put lined up progess logic here.
				
				
				//END TODO
				
				if(! progress) {
					sopl("DOH!");
					cur++;
					
					if(cur > 2) {
						break;
					}
				}

				sopl();
				sopl();
				sopl();
				sopl("Done full loop... " + locations.size());
			}
			
			


			sopl("Answer: " + locations.get("SHOVEL"));
			sopl("Answer: " + locations.get("X"));
			
			
			//TODO: find variables that are colinear... and then solve the equations somehow...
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
