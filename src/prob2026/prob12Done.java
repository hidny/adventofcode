package prob2026;
import java.io.File;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import aStar.AstarNode;
import number.IsNumber;
import utils.Mapping;
import utils.Sort;

public class prob12Done {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("in2026/prob2026in0.txt"));
			//in = new Scanner(new File("in2026/prob2026in12.txt"));
			 
			String line = "";
			
			ArrayList <String>lines = new ArrayList<String>();
			
			
			//dir: 0 up
			//1 right
			//2 down
			//3 left
			
			while(in.hasNextLine()) {
				line = in.nextLine();
				lines.add(line);
				
			}
			
			String roomName = "";
			int roomIndex = -1;
			
			
			int numRooms = 0;

			for(int i=0; i<lines.size(); i++) {
				if(lines.get(i).startsWith("Room ")) {
					numRooms++;
				}
			}
			sopl("Number of rooms: " + numRooms);

			HashMap <String, Integer> roomToIndex = new  HashMap <String, Integer>();
			HashMap <Integer, String> indexToRoom = new  HashMap <Integer, String>();
			boolean baseRoom[][][] = new boolean[numRooms][][];
			char recursiveRoom[][][] = new char[numRooms][][];
			
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);

				sopl("line:");
				sopl(line);
				
				if(line.startsWith("Room ")) {
					roomName = line.split("\"")[1];
					roomIndex++;
					
					roomToIndex.put(roomName, roomIndex);
					indexToRoom.put(roomIndex, roomName);
					
				} else if(line.startsWith("#")) {
					

					int roomHeight = 0;
					for(int i2=0; i+i2<lines.size(); i2++) {
						if(lines.get(i + i2).equals("")) {
							break;
						}
						roomHeight++;
					}

					sopl("height base: " + roomHeight);
					
					baseRoom[roomIndex] = new boolean[roomHeight][line.length()];
					
					for(int i2=0; i2<roomHeight; i2++) {
						for(int j2=0; j2<line.length(); j2++) {
							if(lines.get(i + i2).charAt(j2) == '#') {
								baseRoom[roomIndex][i2][j2] = false;
							} else {
								baseRoom[roomIndex][i2][j2] = true;
							}
						}
					}
					
					i+=roomHeight;
					
				} else if(line.equals("")) {
					
				} else if((line.charAt(0) >= 'A' && line.charAt(0) <= 'Z') 
						|| (line.charAt(0) >= 'a' && line.charAt(0) <= 'z') 
						|| (line.charAt(0) >= '0' && line.charAt(0) <= '9')) {
					
					int roomHeight = 0;
					for(int i2=0; i+i2<lines.size(); i2++) {
						
						if(lines.get(i + i2).equals("")) {
							break;
						}
						roomHeight++;
					}
					
					sopl("height: " + roomHeight);
					recursiveRoom[roomIndex] = new char[roomHeight][line.length()];
					
					for(int i2=0; i2<roomHeight; i2++) {
						//sopl(i2);
						for(int j2=0; j2<line.length(); j2++) {
							
							recursiveRoom[roomIndex][i2][j2] = lines.get(i + i2).charAt(j2);
						}
					}

					i+=roomHeight;
				}
				
				
			}
			
			
			//At this point, I'm setup with:
			//
			//HashMap <String, Integer> roomToIndex = new  HashMap <String, Integer>();
			//boolean baseRoom[][][] = new boolean[numRooms][][];
			//char recursiveRoom[][][] = new char[numRooms][][];

			//Solve the mudane ones:
			
			long mundane[][][] = new long[numRooms][4][4];
			
			
			sopl("----------");
			
			long minLeftToRight = BIG_NUM;
			long minAnyDir = BIG_NUM;
			
			for(int i=0; i<numRooms; i++) {
				
				for(int startI=0; startI<4; startI++) {
					for(int endI=0; endI<4; endI++) {
						
						if(startI==endI) {
							mundane[i][startI][endI] = 0;
						} else {
							mundane[i][startI][endI] = solveMundane(startI, endI, baseRoom[i]);
							
							if(startI < endI) {
								sopl("Room " + indexToRoom.get(i) + " from " + dir[startI] + " to " + dir[endI] + ": " + mundane[i][startI][endI]);
							}
							
							if(startI == 3 && endI == 1 && mundane[i][startI][endI] < minLeftToRight) {
								minLeftToRight = mundane[i][startI][endI];
							}
							
							if(startI < endI && mundane[i][startI][endI] < minAnyDir) {
								minAnyDir = mundane[i][startI][endI];
							}
						}
						
					}
				}
				
				for(int startI=0; startI<4; startI++) {
					for(int endI=0; endI<4; endI++) {
						
						if(startI>endI) {
							if(mundane[i][startI][endI] != mundane[i][endI][startI]) {
								sopl("Error! Bad Calc mundane!");
								exit(1);
							}
						}
						
					}
				}
				
				sopl();
			}
			

			sopl("-----------------");
			sopl("Min left to right: " + minLeftToRight);
			
			minLeftToRight = Math.min(2 * minAnyDir, minLeftToRight);
			if(minLeftToRight < 2) {
				sopl("Min left to right too small...");
				exit(1);
			}
			
			
			sopl();
			sopl();
			sopl();
			
			
			long lowerLevelLengths[][][] = mundane;
			
			for(int numLevels=0; numLevels<=8; numLevels++) {
			
				sopl("Recursive level: " + numLevels);
				long newLowerLevelMundane[][][] = new long[numRooms][4][4];
				
				for(int roomInd=0; roomInd<numRooms; roomInd++) {
					
					for(int startI=0; startI<4; startI++) {
						for(int endI=0; endI<4; endI++) {
							
							if(startI == endI) {
								newLowerLevelMundane[roomInd][startI][endI] = 0;
								continue;
							} else if(startI < endI) {
								//Just assume that (start to end index) = (end to start index)
								continue;
							}
							
							newLowerLevelMundane[roomInd][startI][endI] = 
									solveRecursiveDir(
											roomToIndex,
											indexToRoom,
											baseRoom,
											//recursiveRoom,
											recursiveRoom,
											minLeftToRight,
											lowerLevelLengths, //long lowerLevelScores[][][],
											roomInd, //int roomIndex,
											startI,
											endI
											
										);
							
							
							
							newLowerLevelMundane[roomInd][endI][startI] = newLowerLevelMundane[roomInd][startI][endI];
						}
					}
					
					sopl();
				}
				
				lowerLevelLengths = newLowerLevelMundane;
				
				sopl();
			}
			
			//TODO: solve for T and adjust by 1 here...
			
			long answerPlus1 = lowerLevelLengths[roomToIndex.get("T")][LEFT_ENTRANCE_INDEX][RIGHT_ENTRANCE_INDEX];
			
			long answer = answerPlus1 - 1;
			
			sopl("Answer: " + answer);
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	
	/*
	 * 
			HashMap <String, Integer> roomToIndex = new  HashMap <String, Integer>();
			HashMap <Integer, String> indexToRoom = new  HashMap <Integer, String>();
			boolean baseRoom[][][] = new boolean[numRooms][][];
			char recursiveRoom[][][] = new char[numRooms][][];
			
	 */
	

	public static String dir[];
	static {

		dir = new String[4];
		dir[0] = "up";
		dir[1] = "right";
		dir[2] = "down";
		dir[3] = "left";
	}

	public static final int TOP_ENTRANCE_INDEX = 0;
	public static final int BOTTOM_ENTRANCE_INDEX = 2;
	
	public static final int LEFT_ENTRANCE_INDEX = 3;
	public static final int RIGHT_ENTRANCE_INDEX = 1;
	
	public static final long BIG_NUM = (long)Math.pow(10, 14);
	
	public static long solveRecursiveDir(
			HashMap <String, Integer> roomToIndex,
			HashMap <Integer, String> indexToRoom,
			boolean baseRoom[][][],
			char recursiveRoom[][][],
			long minAnyDir,
			long lowerLevelScores[][][],
			int roomIndex,
			int startDir,
			int endDir
					
		) {
		
		if(startDir == endDir) {
			sopl("ERROR: not crossing anything!");
			exit(1);
		}

		//int startRoomIndex = roomToIndex.get("T");
		int startRoomIndex = roomIndex;

		//HashMap <String, Integer> roomToIndex = new  HashMap <String, Integer>();
		//boolean baseRoom[][][] = new boolean[numRooms][][];
		//char recursiveRoom[][][] = new char[numRooms][][];

		//Solve the mudane ones:
		//long mundane[][][] = new long[numRooms][4][4];
		
		long best = -1;
		
		int debugNumGoodPaths = 0;
		
		for(int trial=0; trial<recursiveRoom[startRoomIndex].length; trial++) {
			
			//sopl();

			//sopl("Start dir: " + startDir);
			//sopl("End dir: " + endDir);
			int startI = -2;
			int startJ = -2;
			
			if(startDir == 0) {
				startI = 0;
				
			} else if(startDir == 1) {
				startJ = recursiveRoom[startRoomIndex][0].length - 1;
				
			} else if(startDir == 2) {
				startI = recursiveRoom[startRoomIndex].length - 1;
				
			} else if(startDir == 3) {
				startJ = 0;
				
			} else {
				sopl("ERROR: invalid dir!");
				exit(1);
			}
			
			if(startDir % 2 == 0) {
				startJ = trial;
			} else {
				startI = trial;
			}
			if(startI == -2 || startJ == -2) {
				sopl("ERROR: init startI or startJ!");
				exit(1);
			}
			
			
			prob12RecRoomFourEntrances.setup(
					roomToIndex,
					recursiveRoom,
					lowerLevelScores,
					startRoomIndex,
					startI, startJ,
					(int)minAnyDir,
					startDir,
					endDir
					);
			
			
			ArrayList<AstarNode> ret = 
					aStar.AstarAlgo.astar(prob12RecRoomFourEntrances.map2
							[prob12RecRoomFourEntrances.actualStartI]
							[prob12RecRoomFourEntrances.actualStartJ]
							[startDir],
						null);
			
			 
			
			if(ret == null) {
				//sopl("No way for startI = " + trial);
			} else {
				
				long curPathCost = (long)aStar.AstarAlgo.getCostOfOptimalPath(ret);

				if(curPathCost < BIG_NUM) {
					debugNumGoodPaths++;
				
					if((best == -1 || curPathCost < best)) {
						
						//sopl("Found potential solution for startI = " + trial + ": " + curPathCost);
						
						best = curPathCost;
						//TODO: Ahh! there's only one left side entrance that works!
	
						
						//Debug print:
						//for(int i=0; i<ret.size() - 1; i++) {
						//	sopl("From: " + ret.get(i) + " to " + ret.get(i + 1) + ": " + ret.get(i).getCostOfMove(ret.get(i+1)));
						//}
					}
				}
			}
			
		}
		
		//TODO: get dirs start to end
		//TODO: room index -> room name
		
		if(debugNumGoodPaths > 1) {
			sopl("ERROR: Number of good paths start to end for room index " + roomIndex + ": " + debugNumGoodPaths);
			sopl("****************************");
			sopl("****************************");
			exit(1);
		}
		if(best == -1) {
			best = BIG_NUM;
		}
		sopl("Best for room " + indexToRoom.get(roomIndex) + " from " + dir[startDir] + " to " + dir[endDir] + ": " + best);
		
		return best;
		
	}
	
	

	public static long solveMundane(int indexStart, int indexEnd, boolean baseRoom[][]) {
		
		int startI = getI(indexStart, baseRoom);
		int startJ = getJ(indexStart, baseRoom);

		int endI = getI(indexEnd, baseRoom);
		int endJ = getJ(indexEnd, baseRoom);
		
		prob12BaseRoomMeasure.setup(baseRoom, startI, startJ, endI, endJ);
		
		ArrayList<AstarNode> ret = aStar.AstarAlgo.astar(prob12BaseRoomMeasure.map2[startI][startJ], prob12BaseRoomMeasure.map2[endI][endJ]);
		
		
		
		if( ret == null) {
			return BIG_NUM;
		}
		
		//Making it ret.size() because I want the number to go past the room...
		return ret.size();
	}
	
	public static int getI(int index, boolean baseRoom[][]) {
		
		if(index == 0) {
			return 0;
			
		} else if(index == 1) {
			for(int i=0; i<baseRoom.length; i++) {
				if(baseRoom[i][baseRoom[0].length - 1] == true) {
					return i;
				}
			}
			
		} else if(index == 2) {
			return baseRoom.length - 1;
			
		} else if(index == 3) {
			for(int i=0; i<baseRoom.length; i++) {
				if(baseRoom[i][0] == true) {
					return i;
				}
			}
		}
		
		exit(1);
		return -1;
	}
	
	public static int getJ(int index, boolean baseRoom[][]) {
		
		if(index == 0) {
			for(int j=0; j<baseRoom[0].length; j++) {
				if(baseRoom[0][j] == true) {
					return j;
				}
			}
			
		} else if(index == 1) {
			return baseRoom[0].length - 1;
			
		} else if(index == 2) {
			for(int j=0; j<baseRoom[0].length; j++) {
				if(baseRoom[baseRoom.length - 1][j] == true) {
					return j;
				}
			}
			
		} else if(index == 3) {
			return 0;
		}
		
		exit(1);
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
