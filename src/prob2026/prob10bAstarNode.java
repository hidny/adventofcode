package prob2026;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;

import aStar.AstarNode;
import number.IsNumber;

public class prob10bAstarNode implements AstarNode {

	public String location;
	
	public static Hashtable<String, AstarNode> foundList = new Hashtable<String, AstarNode>();
	
	public static ArrayList<String> lines = null;
	
	@Override
	public long getAdmissibleHeuristic(AstarNode goal) {
		
		
		
		String origTokens[] = location.split(",");
		
		int dist = pint(origTokens[origTokens.length - 1]);
		
		//String curDirDebugString = curDirDebug.get(cur);
		
		boolean getNeighbours = true;
		boolean shelterSoFar = true;
		
		long minXDistNeeded = -1;
		long minYDistNeeded = -1;
		
		long totalDistNeededIndividual = -1;
		
		for(int k=0; k+1<origTokens.length; k+=2) {
			
			int curI = pint(origTokens[k]);
			int curJ = pint(origTokens[k+1]);
			long curTotalDist = -1;
			
			if(lines.get(curI).charAt(curJ) != 'S') {
				shelterSoFar = false;
			}
			
			curTotalDist = prob10b.getDistance(lines, curI, curJ);
			
			long tmpX = prob10b.getDistanceDim(lines, curI, curJ, false);
			long tmpY = prob10b.getDistanceDim(lines, curI, curJ, true);
			
			if(tmpX > minXDistNeeded) {
				minXDistNeeded = tmpX;
			}
			if(tmpY > minYDistNeeded) {
				minYDistNeeded = tmpY;
			}
			
			if(curTotalDist > totalDistNeededIndividual) {
				totalDistNeededIndividual = curTotalDist;
			}
		}
		
		if(shelterSoFar) {
			//GOAL_FOUND = -1 (why not 0?) I don't remember...
			return -1;
		}
		
		
		return Math.max(minXDistNeeded + minYDistNeeded, totalDistNeededIndividual);
	}

	@Override
	public ArrayList<AstarNode> getNodeNeighbours() {
		
		ArrayList<AstarNode> ret = new ArrayList<AstarNode>();
		
		String origTokens[] = location.split(",");

		boolean shelterSoFar = true;
		
		for(int k=0; k+1<origTokens.length; k+=2) {
			
			int curI = pint(origTokens[k]);
			int curJ = pint(origTokens[k+1]);
			
			if(lines.get(curI).charAt(curJ) != 'S') {
				shelterSoFar = false;
			}
			
			
		}
		//TODO: consider x and y dists here!
		
		if(shelterSoFar) {
			//sopl("curDirDebugString at end: " + curDirDebugString);
			return ret;
		}
		//sopl("cur: " + cur);
		
		
		for(int i2=-1; i2<=1; i2++) {
			for(int j2=-1; j2<=1; j2++) {
				
				if(i2 == 0 ^ j2 == 0) {
					
					String newLocations = "";
					
					for(int k=0; k+1<origTokens.length; k+=2) {
						
						int tmpI = pint(origTokens[k]) + i2;
						int tmpJ = pint(origTokens[k+1]) + j2;
						
						//sopl(tmpI + "," + tmpJ + "  " + lines.get(tmpI).length());
						
						if(lines.get(tmpI).charAt(tmpJ) != '#') {
							newLocations += tmpI + "," + tmpJ + ",";
						} else {
							newLocations += pint(origTokens[k]) + "," +  pint(origTokens[k+1]) + ",";
							
						}
						
						
						
					}
					
					if(newLocations.endsWith(",")) {
						newLocations = newLocations.substring(0, newLocations.length() - 1);
					}

					if(foundList.containsKey(newLocations)) {
						//pass
					} else {
						prob10bAstarNode newNode = new prob10bAstarNode();
						newNode.location = newLocations;
						foundList.put(newLocations, newNode);
					}
					ret.add(foundList.get(newLocations));
					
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
	

}
