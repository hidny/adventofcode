package prob2026;

import java.util.ArrayList;

import aStar.AstarNode;

public class prob12BaseRoomMeasure implements aStar.AstarNode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	}
	
	private int i;
	private int j;
	
	private static int goalI;
	private static int goalJ;
	
	private static boolean map[][];
	public static prob12BaseRoomMeasure map2[][];
	
	public static void setup(boolean baseRoom[][], int startI, int startJ, int endI, int endJ) {
		
		map = baseRoom;
		map2 = new prob12BaseRoomMeasure[baseRoom.length][baseRoom[0].length];
		goalI = endI;
		goalJ = endJ;
		
		for(int i=0; i<map2.length; i++) {
			for(int j=0; j<map2[0].length; j++) {
				map2[i][j] = new prob12BaseRoomMeasure(i, j);
			}
		}
		
	}
	
	public prob12BaseRoomMeasure(int i, int j) {
		this.i = i;
		this.j = j;
	}

	@Override
	public long getAdmissibleHeuristic(AstarNode goal) {
		// TODO Auto-generated method stub
		
		int heuristic = Math.abs(goalI - i) + Math.abs(goalJ - j);
		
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
				
				if(i2 < 0 || j2 < 0 || i2 >= map.length || j2 >= map[0].length) {
					continue;
				}
				
				if(map[i2][j2]) {
					if(i2 == i ^ j2 == j) {
						ret.add(map2[i2][j2]);
					}
				}
			}
		}
		
		return ret;
	}

	@Override
	public long getCostOfMove(AstarNode nextPos) {
		// TODO Auto-generated method stub
		return 1;
	}

}
