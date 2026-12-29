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

public class prob12 {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
			in = new Scanner(new File("in2026/prob2026in12.txt"));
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
			
			String dir[] = new String[4];
			dir[0] = "up";
			dir[1] = "right";
			dir[2] = "down";
			dir[3] = "left";
			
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
			
			//TODO: Do room T... and get the value of 40 (or 41 - 1)
			/*
			//Old style:
			solveRecursive(
					roomToIndex,
					indexToRoom,
					baseRoom,
					recursiveRoom,
					minLeftToRight,
					mundane //TODO: make this higher level...
				);

			solveRecursiveDir(
					roomToIndex,
					indexToRoom,
					baseRoom,
					recursiveRoom,
					minLeftToRight,
					mundane, //long lowerLevelScores[][][],
					roomToIndex.get("T"), //int roomIndex,
					LEFT_ENTRANCE_INDEX,
					RIGHT_ENTRANCE_INDEX
							
				);
			
			sopl("-----------------");

			solveRecursiveDir(
					roomToIndex,
					indexToRoom,
					baseRoom,
					recursiveRoom,
					minLeftToRight,
					mundane, //long lowerLevelScores[][][],
					roomToIndex.get("T"), //int roomIndex,
					TOP_ENTRANCE_INDEX,
					LEFT_ENTRANCE_INDEX
							
				);*/
			sopl("-----------------");
			sopl("-----------------");
			sopl("-----------------");
			//exit(1);
			
			sopl();
			sopl();
			sopl();
			

			char recursiveRoomUpper[][][] = recursiveRoom;
			
			char recursiveRoom2[][][] = getRecursiveOneLevelUp(
					recursiveRoomUpper,
					recursiveRoom,
					roomToIndex
				);
			
			
			
			for(int baseRoomIndex=0; baseRoomIndex<recursiveRoom.length; baseRoomIndex++) {
				sopl();
				sopl("LEFT TO TOP:");
				solveRecursiveDir(
						roomToIndex,
						indexToRoom,
						baseRoom,
						//recursiveRoom,
						recursiveRoom2,
						minLeftToRight,
						mundane, //long lowerLevelScores[][][],
						baseRoomIndex, //int roomIndex,
						LEFT_ENTRANCE_INDEX,
						TOP_ENTRANCE_INDEX
						
								
					);
				sopl();
				sopl("LEFT TO RIGHT:");
				solveRecursiveDir(
						roomToIndex,
						indexToRoom,
						baseRoom,
						//recursiveRoom,
						recursiveRoom2,
						minLeftToRight,
						mundane, //long lowerLevelScores[][][],
						baseRoomIndex, //int roomIndex,
						LEFT_ENTRANCE_INDEX,
						RIGHT_ENTRANCE_INDEX
								
					);
				sopl();
				sopl("LEFT TO BOTTOM:");
				solveRecursiveDir(
						roomToIndex,
						indexToRoom,
						baseRoom,
						//recursiveRoom,
						recursiveRoom2,
						minLeftToRight,
						mundane, //long lowerLevelScores[][][],
						baseRoomIndex, //int roomIndex,
						LEFT_ENTRANCE_INDEX,
						BOTTOM_ENTRANCE_INDEX
								
					);
				sopl();
				sopl("RIGHT TO TOP:");
				solveRecursiveDir(
						roomToIndex,
						indexToRoom,
						baseRoom,
						//recursiveRoom,
						recursiveRoom2,
						minLeftToRight,
						mundane, //long lowerLevelScores[][][],
						baseRoomIndex, //int roomIndex,
						RIGHT_ENTRANCE_INDEX,
						TOP_ENTRANCE_INDEX
								
					);
				sopl();
				sopl("RIGHT TO BOTTOM:");
				solveRecursiveDir(
						roomToIndex,
						indexToRoom,
						baseRoom,
						//recursiveRoom,
						recursiveRoom2,
						minLeftToRight,
						mundane, //long lowerLevelScores[][][],
						baseRoomIndex, //int roomIndex,
						RIGHT_ENTRANCE_INDEX,
						BOTTOM_ENTRANCE_INDEX
								
					);
				sopl();
				sopl("TOP TO BOTTOM:");
				solveRecursiveDir(
						roomToIndex,
						indexToRoom,
						baseRoom,
						//recursiveRoom,
						recursiveRoom2,
						minLeftToRight,
						mundane, //long lowerLevelScores[][][],
						baseRoomIndex, //int roomIndex,
						TOP_ENTRANCE_INDEX,
						BOTTOM_ENTRANCE_INDEX
								
					);
				sopl("-----------------");
			}
			//TODO: AHA LEFt to TOP has 1 way.
			// left to bottom has 1 way 
			// left to right has 1 way(recursiveRoom2 has 1 or 0 ways)
			// right to left has 1 way
			//Guess: just go left to right along 1 (no up or down?)
			// No...
			sopl("Done test!");
			
			sopl("Dimensions:");
			sopl(recursiveRoom2[0].length + " x " + recursiveRoom2[0][0].length);
			sopl(recursiveRoom2[1].length + " x " + recursiveRoom2[1][0].length);
			
			exit(1);
			

			//TODO: update: minLeftToRight!!! (As of now, it's too low)
			

			solveRecursiveDir(
					roomToIndex,
					indexToRoom,
					baseRoom,
					recursiveRoom2,
					minLeftToRight,
					mundane, //long lowerLevelScores[][][],
					roomToIndex.get("T"), //int roomIndex,
					LEFT_ENTRANCE_INDEX,
					RIGHT_ENTRANCE_INDEX
							
				);

			sopl("-----------------");


			solveRecursiveDir(
					roomToIndex,
					indexToRoom,
					baseRoom,
					recursiveRoom2,
					minLeftToRight,
					mundane, //long lowerLevelScores[][][],
					roomToIndex.get("T"), //int roomIndex,
					TOP_ENTRANCE_INDEX,
					LEFT_ENTRANCE_INDEX
							
				);
			sopl("-----------------");
			//exit(1);
			
			//Java heap space problem:
			char recursiveRoom3[][][] = getRecursiveOneLevelUp(
					recursiveRoom2,
					recursiveRoom,
					roomToIndex
				);
			

			solveRecursiveDir(
					roomToIndex,
					indexToRoom,
					baseRoom,
					recursiveRoom3,
					minLeftToRight,
					mundane, //long lowerLevelScores[][][],
					roomToIndex.get("T"), //int roomIndex,
					LEFT_ENTRANCE_INDEX,
					RIGHT_ENTRANCE_INDEX
							
				);

			
			//End java heap space problem.
			
			sopl("-----------------");

			//Java heap space problem:
			char recursiveRoom4[][][] = getRecursiveOneLevelUp(
					recursiveRoom3,
					recursiveRoom,
					roomToIndex
				);
			

			solveRecursiveDir(
					roomToIndex,
					indexToRoom,
					baseRoom,
					recursiveRoom4,
					minLeftToRight,
					mundane, //long lowerLevelScores[][][],
					roomToIndex.get("T"), //int roomIndex,
					LEFT_ENTRANCE_INDEX,
					RIGHT_ENTRANCE_INDEX
							
				);
			//End java heap space problem.

			sopl("-----------------");
			

			solveRecursiveDir(
					roomToIndex,
					indexToRoom,
					baseRoom,
					recursiveRoom4,
					minLeftToRight,
					mundane, //long lowerLevelScores[][][],
					roomToIndex.get("T"), //int roomIndex,
					TOP_ENTRANCE_INDEX,
					BOTTOM_ENTRANCE_INDEX
							
				);
			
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

	public static final int TOP_ENTRANCE_INDEX = 0;
	public static final int BOTTOM_ENTRANCE_INDEX = 2;
	
	public static final int LEFT_ENTRANCE_INDEX = 3;
	public static final int RIGHT_ENTRANCE_INDEX = 1;
	

	public static void solveRecursiveDir(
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

				debugNumGoodPaths++;
				
				if(best == -1 || curPathCost < best) {
					
					//sopl("Found potential solution for startI = " + trial + ": " + curPathCost);
					
					best = curPathCost;
					//TODO: Ahh! there's only one left side entrance that works!

					sopl("DEBUG Best (not right, but whatever): " + best);
					
					if(best < 400) {
						sopl(prob12RecRoomFourEntrances.actualStartI);
						sopl(prob12RecRoomFourEntrances.actualStartJ);
						
						sopl("Start dir: " + startDir);
						sopl("End dir: " + endDir);
						sopl("Trial: " + trial);
						for(int i=0; i<ret.size() - 1; i++) {
							sopl("From: " + ret.get(i) + " to " + ret.get(i + 1) + ": " + ret.get(i).getCostOfMove(ret.get(i+1)));
						}
						exit(1);
					}
					//Debug print:
					//for(int i=0; i<ret.size() - 1; i++) {
					//	sopl("From: " + ret.get(i) + " to " + ret.get(i + 1) + ": " + ret.get(i).getCostOfMove(ret.get(i+1)));
					//}
				}
			}
			
		}
		
		//TODO: get dirs start to end
		//TODO: room index -> room name
		sopl("Number of good paths start to end for room index " + roomIndex + ": " + debugNumGoodPaths);
		
		if(debugNumGoodPaths > 1) {
			sopl("****************************");
			sopl("****************************");
			exit(1);
		}
		sopl("Best (not right, but whatever): " + best);
		
		long adjusted = best - 1;
		sopl("Adjusted answer: " + adjusted);
		
	}
	
	
	public static char[][][] getRecursiveOneLevelUp(
			char recursiveRoomUpper[][][],
			char recursiveRoom[][][],
			HashMap <String, Integer> roomToIndex
		) {
		char recursiveRoom2[][][] = new char
				[recursiveRoomUpper.length]
				[recursiveRoomUpper[0].length * recursiveRoom[0].length]
				[recursiveRoomUpper[0][0].length * recursiveRoom[0][0].length];
		
		if(recursiveRoom2[0].length != recursiveRoom2[0][0].length) {
			sopl("Warning: not a square map!");
		}
		for(int r=0; r<recursiveRoomUpper.length; r++) {
			for(int i=0; i<recursiveRoom2[0].length; i++) {

				int indexRecursiveI = i / recursiveRoom[0].length;
				int indexInnerI = i % recursiveRoom[0].length;
				
				for(int j=0; j<recursiveRoom2[0][0].length; j++) {
					

					int indexRecursiveJ = j / recursiveRoom[0][0].length;
					int indexInnerJ = j % recursiveRoom[0][0].length;
					
					int roomIndexToUse = roomToIndex.get(
							recursiveRoomUpper[r][indexRecursiveI][indexRecursiveJ] + ""
							);
					
					recursiveRoom2[r][i][j] = recursiveRoom[roomIndexToUse][indexInnerI][indexInnerJ];
				}
			}
		}
		
		return recursiveRoom2;
	}
	
	public static void solveRecursive(
			HashMap <String, Integer> roomToIndex,
			HashMap <Integer, String> indexToRoom,
			boolean baseRoom[][][],
			char recursiveRoom[][][],
			long minLeftToRight,
			long mundane[][][]
		) {
		

		int startRoomIndex = roomToIndex.get("T");
		

		//HashMap <String, Integer> roomToIndex = new  HashMap <String, Integer>();
		//boolean baseRoom[][][] = new boolean[numRooms][][];
		//char recursiveRoom[][][] = new char[numRooms][][];

		//Solve the mudane ones:
		//long mundane[][][] = new long[numRooms][4][4];
		
		long best = -1;
		
		int debugNumGoodPaths = 0;
		
		for(int startI=0; startI<recursiveRoom[startRoomIndex].length; startI++) {
			
			//sopl();

			int startJ = 0;
			
			//START OLD
			/*
			int goalI = -1;
			
			//Go to the very right:
			int goalJ = recursiveRoom[startRoomIndex][0].length;
			
			boolean justGoRight = true;
			prob12RecRoomMeasure0.setup(
					roomToIndex,
					recursiveRoom,
					mundane,
					startRoomIndex,
					startI, startJ,
					goalI, goalJ, justGoRight,
					(int)minLeftToRight);
			
			int LEFT_ENTRANCE = 3;
			
			ArrayList<AstarNode> ret = 
					aStar.AstarAlgo.astar(prob12RecRoomMeasure0.map2[startI][startJ][LEFT_ENTRANCE], null);
			 */
			//END OLD
			
			//STRRT NEW
			
			
			prob12RecRoomFourEntrances.setup(
					roomToIndex,
					recursiveRoom,
					mundane,
					startRoomIndex,
					startI, startJ,
					(int)minLeftToRight,
					LEFT_ENTRANCE_INDEX,
					RIGHT_ENTRANCE_INDEX
					);
			
			
			ArrayList<AstarNode> ret = 
					aStar.AstarAlgo.astar(prob12RecRoomFourEntrances.map2
							[prob12RecRoomFourEntrances.actualStartI]
							[prob12RecRoomFourEntrances.actualStartJ]
							[LEFT_ENTRANCE_INDEX],
						null);
			
			//END NEW
			///
			///
			 
			
			if(ret == null) {
				sopl("No way for startI = " + startI);
			} else {
				
				long curPathCost = (long)aStar.AstarAlgo.getCostOfOptimalPath(ret);

				debugNumGoodPaths++;
				
				if(best == -1 || curPathCost < best) {
					
					sopl("Found potential solution for startI = " + startI + ": " + curPathCost);
					
					best = curPathCost;
					//TODO: Ahh! there's only one left side entrance that works!
					
					
					for(int i=0; i<ret.size() - 1; i++) {
						sopl("From: " + ret.get(i) + " to " + ret.get(i + 1) + ": " + ret.get(i).getCostOfMove(ret.get(i+1)));
					}
				}
			}
			
		}
		
		sopl("Number of good paths left to right: " + debugNumGoodPaths);
		sopl("Best (not right, but whatever): " + best);
		
		long adjusted = best - 1;
		sopl("Adjusted answer: " + adjusted);
		
	}
	
	public static long BIG_NUM = (long)Math.pow(2, 32);
	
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
