package systemCheck;

import java.util.ArrayList;

import aStar.AstarNode;

public class day2Node implements AstarNode {

	public static boolean map[][];

	public static AstarNode entries[][];
	
	public static int goalI;
	public static int goalJ;
	
	public int i;
	public int j;

	public static int cost[][];
	
	
	public static void init(boolean map[][], boolean part2) {
		day2Node.map = map;
		goalI = map.length -1;
		goalJ = map[0].length - 1;
		
		entries = new AstarNode[map.length][map[0].length];
		
		for(int i=0; i<map.length; i++) {
			for(int j=0; j<map[0].length; j++) {
				entries[i][j] = new day2Node(i, j);
			}
		}

		cost = new int[map.length][map[0].length];
		
		for(int i=0; i<map.length; i++) {
			for(int j=0; j<map[0].length; j++) {
				cost[i][j] = 1;
				
				if(part2) {
					SUB_LOOP:
					for(int i2=i-1; i2<=i+1; i2++) {
						for(int j2=j-1; j2<=j+1; j2++) {
							
							if(i2 < 0 || j2 < 0 || i2 >= entries.length || j2 >= entries[0].length) {
								continue;
							}
							
							if(!map[i2][j2]) {
	
								cost[i][j] = 2;
								System.out.println("Cost up");
								break SUB_LOOP;
							}
						}
					}
				}
			}
		}
	}
	
	public day2Node(int startI, int startJ) {
		this.i = startI;
		this.j = startJ;
		
	}
	@Override
	public long getAdmissibleHeuristic(AstarNode goal) {
		
		if(Math.abs(goalI - this.i) + Math.abs(goalJ - this.j) == 0) {
			return -1;
		}
		// TODO Auto-generated method stub
		return Math.abs(goalI - this.i) + Math.abs(goalJ - this.j);
	}

	@Override
	public ArrayList<AstarNode> getNodeNeighbours() {
		
		ArrayList<AstarNode> ret = new ArrayList<AstarNode>();
		for(int i2=i-1; i2<=i+1; i2++) {
			for(int j2=j-1; j2<=j+1; j2++) {
				
				if(i2 < 0 || j2 < 0 || i2 >= entries.length || j2 >= entries[0].length) {
					continue;
				}
				
				if(j2 == j ^ i2== i) {
					if(map[i2][j2]) {
						ret.add(entries[i2][j2]);
					}
				}
			}
		}
		// TODO Auto-generated method stub
		return ret;
	}

	@Override
	public long getCostOfMove(AstarNode nextPos) {
		// TODO Auto-generated method stub
		return cost[((day2Node)nextPos).i][((day2Node)nextPos).j];
	}

}
