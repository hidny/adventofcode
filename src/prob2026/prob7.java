package prob2026;
import java.io.File;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import number.IsNumber;
import utils.Mapping;
import utils.Sort;

public class prob7 {

	
	public static void main(String[] args) {
		Scanner in;
		try {
			//in = new Scanner(new File("in2026/prob2026in0.txt"));
			in = new Scanner(new File("in2026/prob2026in7.txt"));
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
			
			Hashtable <String, String> locations = new Hashtable <String, String>();
			
			HashSet <String> variablesDebug = new HashSet <String>();
			

			boolean progress = true;
			
			while(progress == true) {
				
				progress = false;
				
				for(int i=0; i<lines.size(); i++) {
					
					line = lines.get(i);
	
					//sopl("line:");
					//sopl(line);
					
					String tokens[] = line.split(" ");
					
					String lhs = tokens[0];
					
					variablesDebug.add(lhs);
					
					if(line.contains("is at")) {
						
						if(locations.containsKey(lhs) == false) {
							locations.put(lhs, tokens[3]);
							progress = true;
							sopl("test1 " + lhs);
							
						}
						
					} else if(line.contains(" from ")) {
						
						String rhs = tokens[tokens.length -1];
						
						variablesDebug.add(rhs);
						
						if(locations.containsKey(lhs) ^ locations.containsKey(rhs) ) {
							
							int dx = pint(tokens[2].split(",")[0]);
							int dy = pint(tokens[2].split(",")[1]);
							

							
							if(locations.containsKey(lhs) == false) {
								
								String coord[] = locations.get(rhs).split(",");
								
								int x = pint(coord[0]);
								int y = pint(coord[1]);
								
								locations.put(lhs, (x + dx) + "," + (y + dy));
								progress = true;
								sopl("test12");
								
							} else if(locations.containsKey(rhs) == false) {
								
								String coord[] = locations.get(lhs).split(",");
								
								int x = pint(coord[0]);
								int y = pint(coord[1]);
								
								locations.put(rhs, (x - dx) + "," + (y - dy));
								progress = true;
								sopl("test3");
								
							} else {
								sopl("Should not happen");
								exit(1);
							}
						}
					} else if(line.contains("is between")) {
						
						String X = tokens[3];
						String Y = tokens[5];

						variablesDebug.add(X);
						variablesDebug.add(Y);
						
						if(X.equals(Y)) {
							sopl("OMG!");
							exit(1);
						}
						if(lhs.equals("GVDBTG") && cur > 0) {
							sopl("Debug");
							if(line.equals("GVDBTG is between RP and FHBCB")) {
								sopl("debug2");
								
								if(locations.containsKey(X)) {
									sopl("X");
									sopl(locations.get("RP"));
								}
								if(locations.containsKey(Y)) {
									sopl("Y");
									sopl(locations.get("FHBCB"));
								}
							}
						}
						
						
						if(locations.containsKey(lhs) == false
								&& locations.containsKey(X)
								&& locations.containsKey(Y)) {
							
							//String coord1[] = locations.get(lhs).split(",");
							String coord2[] = locations.get(X).split(",");
							String coord3[] = locations.get(Y).split(",");
							
							int x1 = pint(coord2[0]);
							int y1 = pint(coord2[1]);
	
							int x2 = pint(coord3[0]);
							int y2 = pint(coord3[1]);
							
							locations.put(lhs, ((x1 + x2)/2) + "," + ((y1 + y2)/2));
							progress = true;
							sopl("test4");
							
						} else if(locations.containsKey(lhs)
								&& locations.containsKey(X) == false
								&& locations.containsKey(Y)) {
	
							String coord1[] = locations.get(lhs).split(",");
							//String coord2[] = locations.get(X).split(",");
							String coord3[] = locations.get(Y).split(",");
							
	
							int x1 = pint(coord1[0]);
							int y1 = pint(coord1[1]);
	
							int x2 = pint(coord3[0]);
							int y2 = pint(coord3[1]);
							
	
							locations.put(X, (x1 - (x2-x1)) + "," + (y1 - (y2-y1)));
							progress = true;
							sopl("test5");
							
						} else if(locations.containsKey(lhs)
								&& locations.containsKey(X)
								&& locations.containsKey(Y) == false) {
							
	
							String coord1[] = locations.get(lhs).split(",");
							String coord2[] = locations.get(X).split(",");
							//String coord3[] = locations.get(Y).split(",");
							
	
							int x1 = pint(coord1[0]);
							int y1 = pint(coord1[1]);
							
							int x2 = pint(coord2[0]);
							int y2 = pint(coord2[1]);
	
	
							locations.put(Y, (x1 - (x2-x1)) + "," + (y1 - (y2-y1)));
							progress = true;
							sopl("test6");
						}
					}
				}
				
				if(! progress) {
					sopl("DOH!");
					cur++;
					
					progress  = true;
					if(cur > 10) {
						progress = false;
					}
				}
				
				sopl("Full loop... " + locations.size());
			}
			
			
			

			Iterator<String> it = locations.keys().asIterator();
			
			sopl();
			sopl();
			sopl("keys:");
			while(it.hasNext()) {
				String tmp = it.next();
				if(tmp.length() > tmp.trim().length()) {
					exit(1);
				}
				sopl(tmp);
			}

			sopl("Answer: " + locations.get("SHOVEL"));
			sopl("Answer: " + locations.get("X"));
			
			Iterator<String> it2 = variablesDebug.iterator();
			
			sopl();
			
			int numKnown = 0;
			int numMissing = 0;
			while(it2.hasNext()) {

				//sopl("line:");
				//sopl(line);
				String var = it2.next();
				
			
				if(locations.containsKey(var) == false) {
					sopl("Missing " + var);
					numMissing++;
				}
			
			}
			
			it2 = variablesDebug.iterator();
			while(it2.hasNext()) {

				//sopl("line:");
				//sopl(line);
				String var = it2.next();
				
			
				if(locations.containsKey(var)) {
					sopl("Known " + var);
					numKnown++;
				}
			
			}
			
			sopl("Known: " + numKnown);
			sopl("numMissing: " + numMissing);
			

			tryWithRelativeX2(lines/*, locations*/);
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}

	public static void tryWithRelativeX1(ArrayList<String> lines, Hashtable <String, String> locations) {
		
		int cur = 0;
		boolean progress = true;
		String line;
		
		Hashtable <String, String> locationsRelativeX = new Hashtable<String, String>();
		
		//Plan:
		// var - >  c X  + d, C2 x + d2
		
		locationsRelativeX.put("X", "1 X + 0 , 1 X + 0");
		
		//locations.put("X", "0,0");
		
		
		
		while(progress == true) {
			
			progress = false;
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);

				//sopl("line:");
				//sopl(line);
				
				String tokens[] = line.split(" ");
				
				String lhs = tokens[0];
				
				
				if(line.contains("is at")) {
					
					if(locations.containsKey(lhs) == false) {
						locations.put(lhs, tokens[3]);
						progress = true;
						sopl("test1 " + lhs);
						
					}
					
				} else if(line.contains(" from ")) {
					
					String rhs = tokens[tokens.length -1];
					
					
					if(locations.containsKey(lhs) ^ locations.containsKey(rhs) ) {
						
						int dx = pint(tokens[2].split(",")[0]);
						int dy = pint(tokens[2].split(",")[1]);
						

						
						if(locations.containsKey(lhs) == false) {
							
							String coord[] = locations.get(rhs).split(",");
							
							int x = pint(coord[0]);
							int y = pint(coord[1]);
							
							locations.put(lhs, (x + dx) + "," + (y + dy));
							progress = true;
							sopl("test12");
							
						} else if(locations.containsKey(rhs) == false) {
							
							String coord[] = locations.get(lhs).split(",");
							
							int x = pint(coord[0]);
							int y = pint(coord[1]);
							
							locations.put(rhs, (x - dx) + "," + (y - dy));
							progress = true;
							sopl("test3");
							
						} else {
							sopl("Should not happen");
							exit(1);
						}
					}
				} else if(line.contains("is between")) {
					
					String X = tokens[3];
					String Y = tokens[5];

					
					if(X.equals(Y)) {
						sopl("OMG!");
						exit(1);
					}
					if(lhs.equals("GVDBTG") && cur > 0) {
						sopl("Debug");
						if(line.equals("GVDBTG is between RP and FHBCB")) {
							sopl("debug2");
							
							if(locations.containsKey(X)) {
								sopl("X");
								sopl(locations.get("RP"));
							}
							if(locations.containsKey(Y)) {
								sopl("Y");
								sopl(locations.get("FHBCB"));
							}
						}
					}
					
					
					if(locations.containsKey(lhs) == false
							&& locations.containsKey(X)
							&& locations.containsKey(Y)) {
						
						//String coord1[] = locations.get(lhs).split(",");
						String coord2[] = locations.get(X).split(",");
						String coord3[] = locations.get(Y).split(",");
						
						int x1 = pint(coord2[0]);
						int y1 = pint(coord2[1]);

						int x2 = pint(coord3[0]);
						int y2 = pint(coord3[1]);
						
						locations.put(lhs, ((x1 + x2)/2) + "," + ((y1 + y2)/2));
						progress = true;
						sopl("test4");
						
					} else if(locations.containsKey(lhs)
							&& locations.containsKey(X) == false
							&& locations.containsKey(Y)) {

						String coord1[] = locations.get(lhs).split(",");
						//String coord2[] = locations.get(X).split(",");
						String coord3[] = locations.get(Y).split(",");
						

						int x1 = pint(coord1[0]);
						int y1 = pint(coord1[1]);

						int x2 = pint(coord3[0]);
						int y2 = pint(coord3[1]);
						

						locations.put(X, (x1 - (x2-x1)) + "," + (y1 - (y2-y1)));
						progress = true;
						sopl("test5");
						
					} else if(locations.containsKey(lhs)
							&& locations.containsKey(X)
							&& locations.containsKey(Y) == false) {
						

						String coord1[] = locations.get(lhs).split(",");
						String coord2[] = locations.get(X).split(",");
						//String coord3[] = locations.get(Y).split(",");
						

						int x1 = pint(coord1[0]);
						int y1 = pint(coord1[1]);
						
						int x2 = pint(coord2[0]);
						int y2 = pint(coord2[1]);


						locations.put(Y, (x1 - (x2-x1)) + "," + (y1 - (y2-y1)));
						progress = true;
						sopl("test6");
					}
				}
			}
			
			if(! progress) {
				sopl("DOH!");
				cur++;
				
				progress  = true;
				if(cur > 10) {
					progress = false;
				}
			}
			
			sopl("Full loop... " + locations.size());
		}
		
	}
	
	
	

	public static void tryWithRelativeX2(ArrayList<String> lines/*, Hashtable <String, String> locations*/) {
		
		int cur = 0;
		boolean progress = true;
		String line;
		
		Hashtable <String, String> locationsRelativeX = new Hashtable<String, String>();
		
		//Plan:
		// var - >  c X + d, C2 x + d2
		
		locationsRelativeX.put("X", "1 X + 0,1 X + 0");
		
		//locations.put("X", "0,0");
		
		
		
		while(progress == true) {
			
			progress = false;
			
			for(int i=0; i<lines.size(); i++) {
				
				line = lines.get(i);

				//sopl("line:");
				//sopl(line);
				
				String tokens[] = line.split(" ");
				
				String lhs = tokens[0];
				
				
				if(line.contains("is at")) {

					//pass
					
				} else if(line.contains(" from ")) {
					
					String rhs = tokens[tokens.length -1];
					
					
					if(locationsRelativeX.containsKey(lhs) ^ locationsRelativeX.containsKey(rhs) ) {
						
						int disp[] = new int[2];
						disp[0] = pint(tokens[2].split(",")[0]);
						disp[1] = pint(tokens[2].split(",")[1]);
						

						
						if(locationsRelativeX.containsKey(lhs) == false) {
							
							String coord[] = locationsRelativeX.get(rhs).split(",");
							
							//c X + d
							String newVars[] = new String[2];
							for(int j=0; j<2; j++) {

								String tokens2[] = coord[j].split(" ");
								int c = pint(tokens2[0]);
								int d = pint(tokens2[3]);
								
								newVars[j] = c + " X + " + (d + disp[j]);
							}
							
							String res = newVars[0] + "," + newVars[1];

							locationsRelativeX.put(lhs, res);
							progress = true;
							sopl("test12 X");
							
							sopl(lhs + ": " + res);
							
						} else if(locationsRelativeX.containsKey(rhs) == false) {
							
							String coord[] = locationsRelativeX.get(lhs).split(",");
							
							//c X + d
							String newVars[] = new String[2];
							for(int j=0; j<2; j++) {

								String tokens2[] = coord[j].split(" ");
								int c = pint(tokens2[0]);
								int d = pint(tokens2[3]);
								
								newVars[j] = c + " X + " + (d - disp[j]);
							}
							
							String res = newVars[0] + "," + newVars[1];

							locationsRelativeX.put(rhs, res);
							progress = true;
							sopl("test3 X");
							
							sopl(rhs + ": " + res);
							
						} else {
							sopl("Should not happen");
							exit(1);
						}
					}
				}/* else if(line.contains("is between")) {
					
					String X = tokens[3];
					String Y = tokens[5];

					
					if(X.equals(Y)) {
						sopl("OMG!");
						exit(1);
					}
					if(lhs.equals("GVDBTG") && cur > 0) {
						sopl("Debug");
						if(line.equals("GVDBTG is between RP and FHBCB")) {
							sopl("debug2");
							
							if(locations.containsKey(X)) {
								sopl("X");
								sopl(locations.get("RP"));
							}
							if(locations.containsKey(Y)) {
								sopl("Y");
								sopl(locations.get("FHBCB"));
							}
						}
					}
					
					
					if(locations.containsKey(lhs) == false
							&& locations.containsKey(X)
							&& locations.containsKey(Y)) {
						
						//String coord1[] = locations.get(lhs).split(",");
						String coord2[] = locations.get(X).split(",");
						String coord3[] = locations.get(Y).split(",");
						
						int x1 = pint(coord2[0]);
						int y1 = pint(coord2[1]);

						int x2 = pint(coord3[0]);
						int y2 = pint(coord3[1]);
						
						locations.put(lhs, ((x1 + x2)/2) + "," + ((y1 + y2)/2));
						progress = true;
						sopl("test4");
						
					} else if(locations.containsKey(lhs)
							&& locations.containsKey(X) == false
							&& locations.containsKey(Y)) {

						String coord1[] = locations.get(lhs).split(",");
						//String coord2[] = locations.get(X).split(",");
						String coord3[] = locations.get(Y).split(",");
						

						int x1 = pint(coord1[0]);
						int y1 = pint(coord1[1]);

						int x2 = pint(coord3[0]);
						int y2 = pint(coord3[1]);
						

						locations.put(X, (x1 - (x2-x1)) + "," + (y1 - (y2-y1)));
						progress = true;
						sopl("test5");
						
					} else if(locations.containsKey(lhs)
							&& locations.containsKey(X)
							&& locations.containsKey(Y) == false) {
						

						String coord1[] = locations.get(lhs).split(",");
						String coord2[] = locations.get(X).split(",");
						//String coord3[] = locations.get(Y).split(",");
						

						int x1 = pint(coord1[0]);
						int y1 = pint(coord1[1]);
						
						int x2 = pint(coord2[0]);
						int y2 = pint(coord2[1]);


						locations.put(Y, (x1 - (x2-x1)) + "," + (y1 - (y2-y1)));
						progress = true;
						sopl("test6");
					}
				}*/
			}
			
			if(! progress) {
				sopl("DOH!");
				cur++;
				
				progress  = true;
				if(cur > 10) {
					progress = false;
				}
			}
			
			sopl("Full loop... " + locationsRelativeX.size());
		}
		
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
