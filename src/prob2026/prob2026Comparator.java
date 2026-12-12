package prob2026;

import number.IsNumber;

public class prob2026Comparator implements Comparable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public prob2026Comparator(String range) {
		this.range = range;
		this.firstNum = plong(this.range.split(",")[0]);
	}
	
	private String range;
	private long firstNum;
	
	public String getRange() {
		return range;
	}

	@Override
	public int compareTo(Object o) {
		// TODO Auto-generated method stub
		
		long otherNum = ((prob2026Comparator)o).firstNum;
		
		if(this.firstNum < otherNum) {
			return -1;
		} else if(this.firstNum == otherNum) {
			return 0;
		} else {
			return 1;
		}
		
	}


	public static long plong(String s) {
		if (IsNumber.isLong(s)) {
			return Long.parseLong(s);
		} else {
			System.out.println("Error: (" + s + ") is not a number");
			return -1;
		}
	}
}
