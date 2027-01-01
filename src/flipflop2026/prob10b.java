package flipflop2026;
import java.io.File;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import number.IsNumber;
import utils.Mapping;
import utils.Sort;

public class prob10b {

	//https://flipflop.slome.org/demo
	
	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("inflipflop2026/prob2026in10.txt"));
			//in = new Scanner(new File("inflipflop2026/prob2026in10.txt"));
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
			int table342[] = new int[LIMIT];
			
			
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
			long answer = 0L;
			ArrayList ints = new ArrayList<Integer>();
			
			
			int digits[] = new int[10];
			
			NEXT_PROG:
			for(int prog=0; prog<100; prog++) {
				
				sopl();
				sopl("Prog index: " + prog);
				
				long reg[] = new long[16];
				reg[0] = prog;
				long numCommandsRun = 0;
				
				for(int pc=0; pc<lines.size(); pc++) {
					
					
					line = lines.get(pc);
					
					int curIndex = 0;
					
					if(line.startsWith("be")) {
						//Found label
						continue;
					} else if(line.startsWith("ba")) {
						
						//20 is wrong...
						//if(numCommandsRun > 5000000) {
						if(numCommandsRun > 10000000) {
							answer++;
							sopl("Infinite loop! numCommandsRun: " + numCommandsRun);
							continue NEXT_PROG;
						}
						numCommandsRun++;
						
						curIndex += 2;
						
						int numNa = getNextValue(line, curIndex);
						curIndex = adjustCurIndex(line, curIndex);
						
						
						//Get instruction type here:
						
						if(line.substring(curIndex - 2, curIndex).equals("ne") == false) {
							sopl("ERROR: expected ne.");
							exit(1);
						}
						int value;
						int regIndex1;
						int regIndex2;
						int regIndex3;
						String label;
						boolean foundLabel;
						
						//sopl(line);
						switch (numNa) {
							case 0:
								value = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								regIndex1 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								reg[regIndex1] = value;
								
								break;
								
							case 1:
								regIndex1 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								regIndex2 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								reg[regIndex2] = reg[regIndex1];
								break;
								
							case 2:
								regIndex1 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								regIndex2 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
	
								regIndex3 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								reg[regIndex3] = add(reg[regIndex1], reg[regIndex2]);
								
								break;
							case 3:
								regIndex1 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								regIndex2 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
	
								regIndex3 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								reg[regIndex3] = subtract(reg[regIndex1], reg[regIndex2]);
								
								
								break;
							case 4:
								regIndex1 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								regIndex2 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
	
								regIndex3 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								reg[regIndex3] = mult(reg[regIndex1], reg[regIndex2]);
								
								
								break;
							case 5:
								regIndex1 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								regIndex2 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
	
								regIndex3 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								reg[regIndex3] = divideAndMod(reg[regIndex1], reg[regIndex2])[1];
								
								
								break;
							case 6:
								regIndex1 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								reg[regIndex1] = add(reg[regIndex1], 1);
								
								break;
							case 7:
								regIndex1 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								reg[regIndex1] = subtract(reg[regIndex1], 1);
								
								break;
							case 8:
								label = getLabel(line, curIndex);
								foundLabel = false;
								for(int j=0; j<lines.size(); j++) {
									if(lines.get(j).equals(label)) {
										pc = j;
										foundLabel = true;
									}
								}
								if(foundLabel == false) {
									sopl("ERROR: no label!");
									exit(1);
								}
								
								break;
							case 9:
	
								regIndex1 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								label = getLabel(line, curIndex);
								if(reg[regIndex1] == 0) {
									//JUMP:
									foundLabel = false;
									for(int j=0; j<lines.size(); j++) {
										if(lines.get(j).equals(label)) {
											pc = j;
											foundLabel = true;
										}
									}
									if(foundLabel == false) {
										sopl("ERROR: no label!");
										exit(1);
									}
								}
								
								break;
							case 10:
								
								regIndex1 = getNextValue(line, curIndex);
								curIndex = adjustCurIndex(line, curIndex);
								
								label = getLabel(line, curIndex);
								if(reg[regIndex1] != 0) {
									//JUMP:
									foundLabel = false;
									for(int j=0; j<lines.size(); j++) {
										if(lines.get(j).equals(label)) {
											pc = j;
											foundLabel = true;
										}
									}
									if(foundLabel == false) {
										sopl("ERROR: no label!");
										exit(1);
									}
								}
								break;
							default:
								sopl("ERROR: unknown arg!");
								exit(1);
						}
						
						
					} else {
						sopl("ERROR: start unexpected.");
						exit(1);
					}
					
					
				}
				

				sopl("Done programe after numCommandsRun: " + numCommandsRun);
				
				String regS = getRegister(reg);
			}

			
			
			sopl("Answer: " + answer);
			
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
	public static int getNextValue(String line, int curIndex) {
		int numNa = 0;
		
		while(line.length() >= curIndex + 2 && line.substring(curIndex, curIndex + 2).equals("na")) {
			numNa++;
			curIndex += 2;
		}
		return numNa;
	}
	
	public static int adjustCurIndex(String line, int curIndex) {
		int numNa = getNextValue(line, curIndex);
		
		return curIndex + 2*(numNa+1);
	}
	
	public static String getLabel(String line, int curIndex) {
		String tmp= line.substring(curIndex);
		
		tmp = "be" + tmp;
		
		//sopl("Using label: " + tmp);
		return tmp;
	}
	
	public static String getRegister(long reg[]) {
		String ret = "[";
		
		for(int i=0; i<reg.length; i++) {
			ret += reg[i] + ", ";
		}
		
		ret = ret.substring(0, ret.length() - 2);
		
		ret += "]";
		return ret;
	}
	
	public static final int pow16 = (int)Math.pow(2, 16);
	
	public static long add(long num1, long num2) {
		return mod16Bit(num1 + num2);
	}

	public static long subtract(long num1, long num2) {
		return add(num1, 0-num2);
	}
	
	public static long mult(long num1, long num2) {
		return mod16Bit(num1 * num2);
	}
	
	public static long[] divideAndMod(long num, long div) {
		
		long ret[] = new long[2];
		
		if(div == 0) {
			ret[0] = 0;
			ret[1] = 0;
		} else {
			ret[0] = mod16Bit(num / div);
			ret[1] = mod16Bit(num % div);
		}
		
		return ret;
	}
	
	public static long mod16Bit(long num) {
		
		long ret = num % pow16;
		
		if(ret < 0) {
			ret += pow16;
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
