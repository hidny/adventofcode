package prob2026;

import java.util.ArrayList;
import java.util.HashMap;

import aStar.AstarNode;
import number.IsNumber;

public class prob12RecRoomFourEntrances implements aStar.AstarNode {

	
	private int entrance;
	private int i;
	private int j;
	
	//Don't assume left to right.
	//private boolean justGoRight;
	
	//TODO: use this eventually
	public static int globalStartEntraceIndex;
	
	public static int globalEndEntraceIndex;
	
	
	public static int IndexHighLevelRoom;
	private static char recursiveRoom[][][];
	public static prob12RecRoomFourEntrances map2[][][];
	
	public static long lowerAnswer4Entrances[][][];
	public static HashMap <String, Integer> roomToIndex;
	
	public static int heuristicFactor = -1;
	

	public static final int NUM_ENTRANCES = 4;
	
	public static final int MARGIN = 1;
	
	public static int actualStartI;
	public static int actualStartJ;
	
	public static void setup(
			HashMap <String, Integer> roomToIndex,
			char recursiveRoom[][][],
			long lowerAnswer4Entrances[][][],
			int startRoom,
			int startI, int startJ,
			int heuristicFactor,
			int startEntraceIndex,
			int endEntraceIndex) {
		
		prob12RecRoomFourEntrances.IndexHighLevelRoom = startRoom;
		prob12RecRoomFourEntrances.roomToIndex = roomToIndex;
		prob12RecRoomFourEntrances.recursiveRoom = recursiveRoom;
		prob12RecRoomFourEntrances.lowerAnswer4Entrances = lowerAnswer4Entrances;
		
		map2 = new prob12RecRoomFourEntrances
				[recursiveRoom[startRoom].length + 2 * MARGIN]
				[recursiveRoom[startRoom][0].length + 2 * MARGIN]
				[NUM_ENTRANCES];
		
		//TODO: look into rming this...
		for(int i=0; i<map2.length; i++) {
			
			//Include the rightmost column:
			for(int j=0; j<map2[0].length; j++) {
			
				for(int k=0; k<NUM_ENTRANCES; k++) {
					map2[i][j][k] = new prob12RecRoomFourEntrances(i, j, k);
					//System.out.println(i + ", " + j + ", " + k);
				}
			}
		}
		//END TODO
		
		actualStartI = startI + MARGIN;
		actualStartJ = startJ + MARGIN;
		
		globalStartEntraceIndex = startEntraceIndex;
		globalEndEntraceIndex = endEntraceIndex;
		
		prob12RecRoomFourEntrances.heuristicFactor = heuristicFactor;
		
		if(prob12RecRoomFourEntrances.heuristicFactor < 1) {
			sopl("Error: bad heuristic Factor!");
			exit(1);
		}
		
		//TODO: look into mem management:
		/*prob12RecRoomFourEntrances.map2
		[prob12RecRoomFourEntrances.actualStartI]
		[prob12RecRoomFourEntrances.actualStartJ]
		[startEntraceIndex] = new prob12RecRoomFourEntrances(
				prob12RecRoomFourEntrances.actualStartI,
				prob12RecRoomFourEntrances.actualStartJ,
				startEntraceIndex);
		*/
	}
	
	public prob12RecRoomFourEntrances(int i, int j, int k) {
		this.i = i;
		this.j = j;
		this.entrance = k;
	}

	public static final int DEFAULT_EXIT = 1;
	
	@Override
	public long getAdmissibleHeuristic(AstarNode goal) {

		int heuristic = 0;
		
		//Get Distance from margin:
		if(globalEndEntraceIndex == 0) {
			heuristic = Math.abs(i);
		
		} else if(globalEndEntraceIndex == 1) {
			heuristic = Math.abs(j - (map2[0].length - 1));
			
		} else if(globalEndEntraceIndex == 2) {
			heuristic = Math.abs(i - (map2.length - 1));
			
		} else if(globalEndEntraceIndex == 3) {
			heuristic = Math.abs(j);
		}
		
		
		if(heuristic == 0) {

			return -1;
			
		} else {
			return heuristicFactor * heuristic;
		}
	}

	@Override
	public ArrayList<AstarNode> getNodeNeighbours() {
		
		
		ArrayList<AstarNode> ret = new ArrayList<AstarNode>();

		//Check if we reached the margin:
		if(i == 0 || j == 0 || i == map2.length - 1 || j == map2[0].length - 1) {
			return ret;
		}
		//End check if we reached the margin
		
		for(int i2=i-1; i2<=i+1; i2++) {
			for(int j2=j-1; j2<=j+1; j2++) {
				
				if(i2 == i ^ j2 == j) {

					//No margin check needed because it was handled earlier:
					//if(i2 < 0 || j2 < 0 || i2 >= recursiveRoom[IndexHighLevelRoom].length || j2 >= recursiveRoom[IndexHighLevelRoom][0].length) {
					//	continue;
					//}
					
					int exit = getIndexExit(i, i2, j, j2);
					
					if(this.entrance == exit) {
						continue;
					}
					int newEntrace = getIndexNewEntrance(i, i2, j, j2);
					
					//TODO: look into mem management
					//if(map2[i2][j2][newEntrace] == null) {
					//	map2[i2][j2][newEntrace] = new prob12RecRoomFourEntrances(i2, j2, newEntrace);
					//}
					
					//if(getCostOfMove(map2[i2][j2][newEntrace]) < prob12.BIG_NUM) {
						ret.add(map2[i2][j2][newEntrace]);
					//} else {
					//	map2[i2][j2][newEntrace] = null;
					//}
					//END TODO
				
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

		
		for(int i2=i-1; i2<=i+1; i2++) {
			for(int j2=j-1; j2<=j+1; j2++) {
				

				if(i2 == i ^ j2 == j) {

					//No margin check needed because it was handled earlier:
					//if(i2 < 0 || j2 < 0 || i2 >= recursiveRoom[IndexHighLevelRoom].length || j2 >= recursiveRoom[IndexHighLevelRoom][0].length) {
					//	continue;
					//}
					
					
					int exit = getIndexExit(i, i2, j, j2);
					
					if(this.entrance == exit) {
						continue;
					}
					int newEntrace = getIndexNewEntrance(i, i2, j, j2);
					
					
					//private static char recursiveRoom[][][];
					if(map2[i2][j2][newEntrace] != null && map2[i2][j2][newEntrace].equals(nextPos)) {
						
						char roomName = prob12RecRoomFourEntrances.recursiveRoom[prob12RecRoomFourEntrances.IndexHighLevelRoom][i - MARGIN][j - MARGIN];
						
						int roomIndex = roomToIndex.get(roomName + "");
						
						long ret = lowerAnswer4Entrances[roomIndex][this.entrance][exit];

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
