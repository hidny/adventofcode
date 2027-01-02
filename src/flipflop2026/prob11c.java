package flipflop2026;
import java.io.File;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;
import java.util.Stack;

import number.IsNumber;
import utils.Mapping;
import utils.Sort;

public class prob11c {

	//https://flipflop.slome.org/demo

	public static final int MAX_HEIGHT = 100;
	public static final int WIDTH = 100000;
	public static final int START_LOCATION = 10000;
	public static final int SPACE_BETWEEN = 4;
	public static final int ID_LENGTH = 2;
	public static final int DISTANCE_BETWEEN_TREES = 10;
	
	public static final int MAX_AGE = 100;
	public static final int ENERGY_MECH_START = 5;

	public static final int ENERGY_TO_LIVE_PER_SEGMENT_START = 3;
	
	public static final String ROOT_ID = "00";
	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("inflipflop2026/prob2026in0.txt"));
			in = new Scanner(new File("inflipflop2026/prob2026in11.txt"));

			String line = "";
			

			//Start at height 1:
			int startIndexI = 1;
			int startIndexJ = START_LOCATION;
			
			
			
			ArrayList <String>lines = new ArrayList<String>();
			
			//dir: 0 up
			//1 right
			//2 down
			//3 left
			
			while(in.hasNextLine()) {
				line = in.nextLine();
				lines.add(line);
				
			}
			

			HashSet<String> stemCoord = new HashSet<String>();
			HashMap<String, String> sproutCoordToID = new HashMap<String, String>();
			HashMap<String, String> TreeAndIDToCoord = new HashMap<String, String>();
			;
			
			HashMap<String, Integer> CoordToOrderID = new HashMap<String, Integer>();
			HashMap<Integer, Integer> OrderIDToTreeID = new HashMap<Integer, Integer>();


			int curTreeOrderID = 0;
			
			long answer = 0;
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);
				String token[] = line.split("  ");
				
				boolean containsSpace = false;
				for(int j=0; j<token.length; j++) {
					
					if(token[j].equals("")) {
						containsSpace = true;
						break;
					}
				}
				
				if(token.length > 0 && containsSpace == false) {
					
					String coordKey  = startIndexI + "," + (startIndexJ + curTreeOrderID * SPACE_BETWEEN * DISTANCE_BETWEEN_TREES);
					sproutCoordToID.put(coordKey, ROOT_ID);
					
					CoordToOrderID.put(coordKey, curTreeOrderID);
					OrderIDToTreeID.put(curTreeOrderID, curTreeOrderID);
					
					//SETUP ID to Coord in the input.txt file:
					for(int j=0; j<token.length; j++) {
						if(j % 3 == 1) {
							
							TreeAndIDToCoord.put(curTreeOrderID + "," +token[j], i + "," + SPACE_BETWEEN * j);
							
							sopl(token[j] + " -> " + i + "," + (SPACE_BETWEEN * j));
						}
					}
					

					curTreeOrderID++;
				}
				
				
			}
			
			int numTrees = curTreeOrderID;

			//SETUP ID to Coord:

			//HashSet<String> stemCoord = new HashSet<String>();
			//HashMap<String, String> sproutCoordToID = new HashMap<String, String>();
			
			
			sopl("Test print:");
			printIt(stemCoord, sproutCoordToID);
			
			
			for(int gen=0; gen<3; gen++) {
				
				
				if(gen > 0) {
					
					//Create next GEN:
					stemCoord = new HashSet<String>();
					
					
					HashMap<String, String> nextGenSproutCoordToID = new HashMap<String, String>();
					
					HashMap<String, Integer> nextCoordToOrderID = new HashMap<String, Integer>();
					HashMap<Integer, Integer> nextOrderIDToTreeID = new HashMap<Integer, Integer>();

					numTrees = 0;
					
					Object prevGenSproutCoord[] = sproutCoordToID.keySet().toArray();
					
					ArrayList<Integer> startLocations = new ArrayList<Integer>();
					
					//Get the x start location:
					for(int i=0; i<prevGenSproutCoord.length; i++) {
						
						String nextCoord = (String)prevGenSproutCoord[i];
						
						int coordJ = pint(nextCoord.split(",")[1]);
						
						String coordToUse = startIndexI + "," + coordJ;
						
						//1 tree per x location:
						if(nextGenSproutCoordToID.containsKey(coordToUse) == false) {
							numTrees++;
							
							//startIndexI = 1
							nextGenSproutCoordToID.put(startIndexI + "," + coordJ, ROOT_ID);
							
							startLocations.add(coordJ);
							
						}
					}
					//END Get the x start location
					
					//SORT the array from left to right, so we grow the trees from left to right
					int arrayToSort[] = new int[startLocations.size()];
					for(int i=0; i<arrayToSort.length; i++) {
						arrayToSort[i] = startLocations.get(i);
					}
					
					arrayToSort = utils.Sort.sort(arrayToSort);
					//END SORT
					
					//SETUP new CoordToOrderID and new OrderIDToTreeID
					for(int i=0; i<arrayToSort.length; i++) {
						
						sopl("arrayToSort[i]: " + arrayToSort[i]);
						String nextCoord = startIndexI + "," + arrayToSort[i];
						
						if(nextGenSproutCoordToID.containsKey(nextCoord) == false) {
							sopl("Doh! There should be a new sprout here. (From previous step)");
							exit(1);
						}
						nextCoordToOrderID.put(nextCoord, i);
						
						//Find highest TREE ID for current j (or x) location:
						for(int i2=MAX_HEIGHT; true; i2--) {
							
							String coordKeyAbove = i2 + "," + arrayToSort[i];
							if(sproutCoordToID.containsKey(coordKeyAbove)) {
								
								int oldOlderID = CoordToOrderID.get(coordKeyAbove);
								int treeID = OrderIDToTreeID.get(oldOlderID);
								
								//Found one above
								nextOrderIDToTreeID.put(i, treeID);
								
								break;
							}
							
							if(i2 == 0) {
								sopl("DOH! Didn't find sprout");
								exit(1);
							}
						}
						//END Find highest TREE ID
					}
					//END SETUP new CoordToOrderID and new OrderIDToTreeID
					
					
					//REFRESH:
					sproutCoordToID = nextGenSproutCoordToID;
							
					CoordToOrderID = nextCoordToOrderID;
					OrderIDToTreeID = nextOrderIDToTreeID;
					//ENDS REFRESH
				}
				


				boolean treeDead[] = new boolean[CoordToOrderID.size()];
				int numDeadTrees= 0;

				int age = 0;
				
				DONE_SIM:
				for(; age<MAX_AGE; age++) {
					
					for(curTreeOrderID=0; curTreeOrderID<numTrees; curTreeOrderID++) {
						
						if(treeDead[curTreeOrderID]) {
							continue;
						}
					
						/*
						 * Important: What happens if 2 sprouts of the same tree grow into the same location? The resulting sprout with the highest DNA id will take priority and grow into that location (not the sprouts it came from, it's about the sprout ids that try to appear there).
						 * 
						 */
						
						Object arraySprouts[] = sproutCoordToID.keySet().toArray();
						
						ArrayList<String> sproutsToTurnToStem = new ArrayList<String>();
						
						HashMap <String, String> CoordnewSproutToID = new HashMap <String, String>();
						
						for(int j=0; j<arraySprouts.length; j++) {
	
							String key = (String)arraySprouts[j];
							
							if(CoordToOrderID.get(key) != curTreeOrderID) {
								continue;
							}
							
							String parentID = sproutCoordToID.get(key);
							//Try to expand
							sopl("Expand: " + key + " -> " + parentID);
							
							int coordI = pint(key.split(",")[0]);
							int coordJ = pint(key.split(",")[1]);
							
							int treeID = OrderIDToTreeID.get(curTreeOrderID);
							
							String coordRule = TreeAndIDToCoord.get(treeID + "," + parentID);
							sopl("parentID: " + parentID);
							sopl("Coord rule: " + coordRule);
							int coordRuleI = pint(coordRule.split(",")[0]);
							int coordRuleJ = pint(coordRule.split(",")[1]);
							
		
							//LEFT:
							int newCoordI = coordI;
							int newCoordJ = (coordJ - SPACE_BETWEEN);
							int newCoordRuleI = coordRuleI - (newCoordI - coordI);
							int newCoordRuleJ = coordRuleJ + newCoordJ - coordJ;
							
							CoordnewSproutToID = tryToAddSprout(
									CoordnewSproutToID,
									newCoordI,
									newCoordJ,
									newCoordRuleI,
									newCoordRuleJ,
									stemCoord,
									sproutCoordToID,
									lines
								);
							
		
							//RIGHT:
							newCoordI = coordI;
							newCoordJ = (coordJ + SPACE_BETWEEN);
							newCoordRuleI = coordRuleI - (newCoordI - coordI);
							newCoordRuleJ = coordRuleJ + newCoordJ - coordJ;
							
							CoordnewSproutToID = tryToAddSprout(
									CoordnewSproutToID,
									newCoordI,
									newCoordJ,
									newCoordRuleI,
									newCoordRuleJ,
									stemCoord,
									sproutCoordToID,
									lines
								);
		
							//UP:
							newCoordI = coordI + 1;
							newCoordJ = coordJ;
							newCoordRuleI = coordRuleI - (newCoordI - coordI);
							newCoordRuleJ = coordRuleJ + newCoordJ - coordJ;
							
							CoordnewSproutToID = tryToAddSprout(
									CoordnewSproutToID,
									newCoordI,
									newCoordJ,
									newCoordRuleI,
									newCoordRuleJ,
									stemCoord,
									sproutCoordToID,
									lines
									
								);
							
							
							
							sproutsToTurnToStem.add(key);
							
						}
						
						
						//Change sprout to stem:
						for(int j=0; j<sproutsToTurnToStem.size(); j++) {
							sproutCoordToID.remove(sproutsToTurnToStem.get(j));
							stemCoord.add(sproutsToTurnToStem.get(j));
						}
						
						//Add the new sprouts:
						//CoordnewSproutToIDparent
						Object sproutToAdd[] = CoordnewSproutToID.keySet().toArray();
						
						for(int j=0; j<sproutToAdd.length; j++) {
							
							String newCoord = (String)sproutToAdd[j];
							String newID = CoordnewSproutToID.get(newCoord);
							
							if(sproutCoordToID.containsKey(newCoord)) {
								sopl("DOH! sprout already there!");
								exit(1);
							}
							sproutCoordToID.put(newCoord, newID);
							CoordToOrderID.put(newCoord, curTreeOrderID);
						}
					}
					
					
					//AHA: check if trees dead at the end of the year!
					//The test input didn't test against this. Oh well!
					for(curTreeOrderID=0; curTreeOrderID<numTrees; curTreeOrderID++) {
						
						if(treeDead[curTreeOrderID]) {
							continue;
						}
						
						if(age >= ENERGY_MECH_START - 1) {
							
							int energyRequired = numEnergyRequired(stemCoord, sproutCoordToID, CoordToOrderID, curTreeOrderID);
							int energyProduced = numEnergyProduced(stemCoord, sproutCoordToID, CoordToOrderID, curTreeOrderID);
							
							sopl("energyRequired: " + energyRequired);
							sopl("energyProduced: " + energyProduced);
							if(energyRequired > energyProduced) {
								//DIED
								
								treeDead[curTreeOrderID] = true;
								numDeadTrees++;
								if(numDeadTrees == treeDead.length) {
									break DONE_SIM;
									
								}
								continue;
							}
						}
						
						
					}
					
					sopl("Age " + (age+1) + ":");
					printIt(stemCoord, sproutCoordToID);
					
				}
			}
			
			
			int bioMassAtEnd = stemCoord.size() + sproutCoordToID.size();
			answer = bioMassAtEnd;
			
			sopl("Answer: " + answer);
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	public static HashMap <String, String> tryToAddSprout(
			HashMap <String, String> coordNewSproutToID,
			int newCoordI,
			int newCoordJ,
			int newCoordRuleI,
			int newCoordRuleJ,
			HashSet<String> stemCoord,
			HashMap<String, String> sproutCoordToID,
			ArrayList<String> lines
		) {
		


		String newID = lines.get(newCoordRuleI).substring(newCoordRuleJ, newCoordRuleJ + ID_LENGTH);
		
		if(newID.equals("XX")) {
			//Do nothing:
			return coordNewSproutToID;
		}
		
		String newCoord = newCoordI + "," + newCoordJ;
		
		if(hasSegment(stemCoord, sproutCoordToID, newCoord)) {

			//Do nothing because segment is already there
			return coordNewSproutToID;
		}
		
		if(coordNewSproutToID.containsKey(newCoord)) {
			
			int oldIDNum = pint(coordNewSproutToID.get(newCoord));
			int newIDNum = pint(newID);
			
			if(newIDNum > oldIDNum) {
				
				coordNewSproutToID.remove(newCoord);
				coordNewSproutToID.put(newCoord, newID);
				
			} else {
				//Do nothing...
			}
			
		} else {
			coordNewSproutToID.put(newCoord, newID);
		}
		
		return coordNewSproutToID;
	}
	
	public static boolean hasSegment(HashSet<String> stemCoord, HashMap<String, String> sproutCoordToID, String coord) {
		
		return stemCoord.contains(coord) || sproutCoordToID.containsKey(coord);
	}
	//HashSet<String> stemCoord = new HashSet<String>();
	//HashMap<String, String> sproutCoordToID
	public static void printIt(HashSet<String> stemCoord, HashMap<String, String> sproutCoordToID) {
		
		int border[] = getBorderCoords(stemCoord.toArray());
		border = getBorderCoords(sproutCoordToID.keySet().toArray(), border);
		

		int mini = border[0];
		int maxi = border[1];

		int minj = border[2];
		int maxj = border[3];
		
		char map[][] = new char[maxi - mini + 1][(maxj - minj + SPACE_BETWEEN)];
		char DEFAULT_EMPTY = '.';
		
		for(int i=0; i<map.length; i++) {
			for(int j=0; j<map[0].length; j+=SPACE_BETWEEN) {
				
				if(stemCoord.contains((mini + i) + "," + (minj + j))) {
					map[i][j] = '#';
					map[i][j+1] = '#';
					
				} else if(sproutCoordToID.containsKey((mini + i) + "," + (minj + j))) {
					
					String id = sproutCoordToID.get((mini + i) + "," + (minj + j));
					map[i][j] = id.charAt(0);
					map[i][j+1] = id.charAt(1);
					
				} else {
					map[i][j] = DEFAULT_EMPTY;
					map[i][j+1] = DEFAULT_EMPTY;
				}
				map[i][j+2] = DEFAULT_EMPTY;
				map[i][j+3] = DEFAULT_EMPTY;
				
				if(stemCoord.contains((mini + i) + "," + (minj + j)) && sproutCoordToID.containsKey((mini + i) + "," + (minj + j))) {
					sopl("ERROR stem and sprout!");
					exit(1);
				}
			}
		}
		
		for(int i=0; i<map.length; i++) {
			String line = "";
			for(int j=0; j<map[0].length; j++) {
				
				line += map[map.length - 1 - i][j];
			}
			sopl(line);
		}
		sopl();
		
	}
	
	//Returns maxi, maxi, minj, max j.
	public static int[] getBorderCoords(Object list[]) {
		return getBorderCoords(list, null);
		
	}

	public static int[] getBorderCoords(Object list[], int ret[]) {
		
		if(list.length == 0) {
			return null;
		}
		
		if(ret == null) {
			ret = new int[4];
			
			String seg1 = (String)list[0];
			
			int height1 = pint(seg1.split(",")[0]);
			int width1 = pint(seg1.split(",")[1]);
			ret[0] = height1;
			ret[1] = height1;
			ret[2] = width1;
			ret[3] = width1;
		}
		
		
		for(int i=0; i<list.length; i++) {
			String seg = (String)list[i];
			
			int height = pint(seg.split(",")[0]);
			int width = pint(seg.split(",")[1]);
		
			if(height < ret[0]) {
				ret[0] = height;
			}
			
			if(height > ret[1]) {
				ret[1] = height;
			}
			
			if(width < ret[2]) {
				ret[2] = width;
			}
			
			if(width > ret[3]) {
				ret[3] = width;
			}
		}
		
		
		
		return ret;
		
	}
	
	public static int numEnergyRequired(HashSet<String> stemCoord, HashMap<String, String> sproutCoordToID, HashMap<String, Integer> CoordToTreeID, int treeID) {
		
		Object array[] = CoordToTreeID.keySet().toArray();
		int numSegments = 0;
		
		for(int i=0; i<array.length; i++) {
			
			if(CoordToTreeID.get((String)array[i]) == treeID) {
				numSegments++;
			}
		}
		
		return ENERGY_TO_LIVE_PER_SEGMENT_START * numSegments;
		
	}
	//Dead trees lose sprot?
	// Not 1 tree at a time?
	
	public static int STEM_UPPER_LIMIT = 10;
	public static int ENERGY_PER_HEIGHT = 3;
	
	public static int numEnergyProduced(HashSet<String> stemCoord, HashMap<String, String> sproutCoordToID, HashMap<String, Integer> CoordToTreeID, int treeID) {
		int ret = 0;
		
		Iterator<String> stems = stemCoord.iterator();
		
		//Let's put the tree upside-down...
		
		while(stems.hasNext()) {
			String stem = stems.next();
			
			if(CoordToTreeID.get(stem) != treeID) {
				continue;
			}
			
			int height = pint(stem.split(",")[0]);
			int j = pint(stem.split(",")[1]);
			
			int tmp = 0;
			tmp = Math.min(height, STEM_UPPER_LIMIT);
			
			int currentMult = ENERGY_PER_HEIGHT;
			
			for(int i=height + 1; currentMult > 0 && i<=MAX_HEIGHT; i++) {
				if(stemCoord.contains(i + "," + j)) {
					currentMult--;
				}
			}
			
			ret += currentMult * tmp;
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
