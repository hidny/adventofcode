package prob2026;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;

import number.IsNumber;

public class prob7LinedUpEntries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public ArrayList<String> linedUp = new ArrayList<String>();
	
	public prob7LinedUpEntries() {
		//Do nothing...
	}

	public void printLine() {
		for(int i=0; i<linedUp.size(); i++) {
			sop(linedUp.get(i) + ", ");
		}
		sopl();
		if(linedUp.size() > 4) {
			sopl("Found " + linedUp.size() + " ! ");
		}
	}
	
	public prob7LinedUpEntries(String line) {
		
		if(line.contains("is between") == false) {
			sopl("Error: expected a line with 3 variables...");
			
			exit(1);
		}
		
		String tokens[] = line.split(" ");
		
		String L = tokens[0];
		String X = tokens[3];
		String Y = tokens[5];
		
		linedUp.add(L);
		linedUp.add(X);
		linedUp.add(Y);
		
		
	}
	
	public static boolean checkIfBothListsAlligned(prob7LinedUpEntries a, prob7LinedUpEntries b) {
		
		int numMatches = 0;
		
		OUTER_LOOP:
		for(int i=0; i<a.linedUp.size(); i++) {
			for(int j=0; j<b.linedUp.size(); j++) {
				if(a.linedUp.get(i).equals(b.linedUp.get(j))) {
					numMatches++;
					
					if(numMatches >= 2) {
						break OUTER_LOOP;
					}
				}
			}
		}
		
		if(numMatches >= 2) {
			return true;
		}
		
		return false;
	}
	
	
	public static prob7LinedUpEntries mergeLists(prob7LinedUpEntries a, prob7LinedUpEntries b) {
		
		if(checkIfBothListsAlligned(a, b) == false) {
			sopl("ERROR: trying to merge line lists when the lines are misaligned!");
			exit(1);
		}
		
		prob7LinedUpEntries merged = new prob7LinedUpEntries();
		
		for(int i=0; i<b.linedUp.size(); i++) {
			merged.linedUp.add(b.linedUp.get(i));
		}
		
		for(int i=0; i<a.linedUp.size(); i++) {
			
			boolean curFoundMatch = false;
			
			for(int j=0; j<b.linedUp.size(); j++) {
				if(a.linedUp.get(i).equals(b.linedUp.get(j))) {
					
					curFoundMatch = true;
					break;
				}
			}
			
			if(curFoundMatch == false) {
				merged.linedUp.add(a.linedUp.get(i));
			}
		}
		
		
		return merged;
	}
	
	//Need to know 2 entries to be able to solve the rest.
	public boolean areTwoEntriesInLineKnown(Hashtable <String, String> locations) {
		
		int numEntriesKnown = 0;

		for(int i=0; i<this.linedUp.size(); i++) {
			if(locations.containsKey(this.linedUp.get(i))) {
				numEntriesKnown++;
			}
		}
		
		
		return numEntriesKnown >= 2;
	}
	
	//Need to know 2 entries to be able to solve the rest.
	public boolean isOneEntryInLineKnownAndRelativeKnown(Hashtable <String, String> locations, HashSet<String> isRelative) {
		
		int numEntriesKnown = 0;

		for(int i=0; i<this.linedUp.size(); i++) {
			if(locations.containsKey(this.linedUp.get(i))) {
				numEntriesKnown++;
			}
		}
		
		
		if( numEntriesKnown == 0) {
			return false;
		}
		
		sopl("Got this far!");
		
		for(int i=0; i<linedUp.size(); i++) {
			for(int j=i+1; j<linedUp.size(); j++) {
				if(isRelative.contains(linedUp.get(i) + "," + linedUp.get(j))) {
					return true;
				}
			}
		}
		
		return false;
		
	}
	
	public boolean areAllEntriesInLineKnown(Hashtable <String, String> locations) {
		
		for(int i=0; i<this.linedUp.size(); i++) {
			if( ! locations.containsKey(this.linedUp.get(i))) {
				return false;
			}
		}
		
		
		return true;
	}
	
	//TODO: have algo solve the rest of the entries...
	public void solveEntriesInLine(Hashtable <String, String> locations, ArrayList <String>lines) {

		if(areTwoEntriesInLineKnown(locations) == false) {
			sopl("ERROR: Trying to solve a line when the line isn't solvable");
			exit(1);
		}
		
		//TODO: this is the annoying part! (Or at least one of the annoying parts)
		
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

}
