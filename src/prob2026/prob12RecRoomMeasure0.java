package prob2026;

import java.util.ArrayList;
import java.util.HashMap;

import aStar.AstarNode;
import number.IsNumber;

public class prob12RecRoomMeasure0 implements aStar.AstarNode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	}
	
	private int entrance;
	private int i;
	private int j;
	private boolean justGoRight;
	
	private static int goalI;
	private static int goalJ;
	
	public static int IndexHighLevelRoom;
	private static char recursiveRoom[][][];
	public static prob12RecRoomMeasure0 map2[][][];
	
	public static long mundane[][][];
	public static HashMap <String, Integer> roomToIndex;
	
	public static int heuristicFactor = -1;
	

	public static final int NUM_ENTRANCES = 4;
	
	public static void setup(
			HashMap <String, Integer> roomToIndex,
			char recursiveRoom[][][],
			long mundane[][][],
			int startRoom,
			int startI, int startJ,
			int endI, int endJ, boolean justGoRight,
			int heuristicFactor) {
		
		prob12RecRoomMeasure0.IndexHighLevelRoom = startRoom;
		prob12RecRoomMeasure0.roomToIndex = roomToIndex;
		prob12RecRoomMeasure0.recursiveRoom = recursiveRoom;
		prob12RecRoomMeasure0.mundane = mundane;
		
		map2 = new prob12RecRoomMeasure0[recursiveRoom[startRoom].length][recursiveRoom[startRoom][0].length + 1][NUM_ENTRANCES];
		goalI = endI;
		goalJ = endJ;
		
		for(int i=0; i<map2.length; i++) {
			
			//Include the rightmost column:
			for(int j=0; j<map2[0].length; j++) {
			
				for(int k=0; k<NUM_ENTRANCES; k++) {
					map2[i][j][k] = new prob12RecRoomMeasure0(i, j, k, justGoRight);
					//System.out.println(i + ", " + j + ", " + k);
				}
			}
		}
		
	}
	
	public prob12RecRoomMeasure0(int i, int j, int k, boolean justGoRight) {
		this.i = i;
		this.j = j;
		this.entrance = k;
		this.justGoRight = justGoRight;
	}

	public static final int DEFAULT_EXIT = 1;
	
	//TODO: CHANGE IT
	@Override
	public long getAdmissibleHeuristic(AstarNode goal) {
		// TODO Auto-generated method stub

		int heuristic = heuristicFactor * (Math.abs(goalI - i) + Math.abs(goalJ - j));
		
		if(this.justGoRight) {
			heuristic = Math.abs(goalJ - j);
		}
		
		if(heuristic == 0) {

			return -1;
			
		} else {
			return heuristic;
		}
	}

	@Override
	public ArrayList<AstarNode> getNodeNeighbours() {
		// TODO Auto-generated method stub
		
		ArrayList<AstarNode> ret = new ArrayList<AstarNode>();
		
		for(int i2=i-1; i2<=i+1; i2++) {
			for(int j2=j-1; j2<=j+1; j2++) {
				
				if(i2 == i ^ j2 == j) {

					
					if(i2 < 0 || j2 < 0 || i2 >= recursiveRoom[IndexHighLevelRoom].length || j2 > recursiveRoom[IndexHighLevelRoom][0].length) {
						continue;
					}
					
					if(j2 ==  recursiveRoom[IndexHighLevelRoom][0].length && justGoRight == false) {
						continue;
					}
					
					int exit = getIndexExit(i, i2, j, j2);
					
					if(this.entrance == exit) {
						continue;
					}
					int newEntrace = getIndexNewEntrance(i, i2, j, j2);
					
					
					
					//sopl(i2);
					//sopl(j2);
					if(getCostOfMove(map2[i2][j2][newEntrace]) < prob12.BIG_NUM) {
						ret.add(map2[i2][j2][newEntrace]);
					}
				
				}
			}
		}
		
		return ret;
	}
	
	private int getIndexExit(int i, int i2, int j, int j2) {
		int indexExit = -1;
		if(i2 < i) {
			indexExit = 0;
			
		} else if(j2 > j) {
			indexExit = 1;
			
		} else if(i2 > i) {
			indexExit = 2;
			
		} else if(j2 < j) {
			indexExit = 3;
			
		} else {
			System.out.println("Bad Exit!");
			System.exit(1);
		}
		
		return indexExit;
	}
	
	private int getIndexNewEntrance(int i, int i2, int j, int j2) {
		return (getIndexExit(i, i2, j, j2) + 2) % 4;
	}

	@Override
	public long getCostOfMove(AstarNode nextPos) {
		// TODO Auto-generated method stub
		
		for(int i2=i-1; i2<=i+1; i2++) {
			for(int j2=j-1; j2<=j+1; j2++) {
				

				if(i2 == i ^ j2 == j) {
					
					if(i2 < 0 || j2 < 0 || i2 >= recursiveRoom[IndexHighLevelRoom].length || j2 > recursiveRoom[IndexHighLevelRoom][0].length) {
						continue;
					}
					
					// Count very right column as a phantom location:
					if(j2 ==  recursiveRoom[IndexHighLevelRoom][0].length && justGoRight == false) {
						continue;
					}
					
					int exit = getIndexExit(i, i2, j, j2);
					
					if(this.entrance == exit) {
						continue;
					}
					int newEntrace = getIndexNewEntrance(i, i2, j, j2);
					
					
					//private static char recursiveRoom[][][];
					if(map2[i2][j2][newEntrace].equals(nextPos)) {
						//sopl("end cost2");
						//sopl("Room Name: " + prob12RecRoomMeasure0.recursiveRoom[prob12RecRoomMeasure0.IndexHighLevelRoom][i][j]);
						
						char roomName = prob12RecRoomMeasure0.recursiveRoom[prob12RecRoomMeasure0.IndexHighLevelRoom][i][j];
						
						int roomIndex = roomToIndex.get(roomName + "");
						
						long ret = mundane[roomIndex][this.entrance][exit];

						//sopl("end cost3: " + ret);
						return ret;
					}
				}
				
			}
		}
		
		
		System.out.println("Could not find neighbour!");
		sopl(this);
		sopl("to");
		sopl(nextPos);
		System.exit(1);
		return 1;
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
	
	public String toString() {
		String dir[] = new String[4];
		dir[0] = "up";
		dir[1] = "right";
		dir[2] = "down";
		dir[3] = "left";
		return "(" + i + ", " + j + ", start: " + dir[entrance] + ")";
	}
}
