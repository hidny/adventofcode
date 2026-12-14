package practice;

public class TB1BAntProblemCircle {

	
	public static void main(String args[]) {
		
		
		int NUM_SIMS = 50000;
		int NUM_ANTS = 16;
		int CIRCLE = 10000;
		
		/*int NUM_SIMS = 50;
		int NUM_ANTS = 10;
		int CIRCLE = 100;
		*/
		long numSuccess = 0;
		
		for(int sim=0; sim<NUM_SIMS; sim++) {

			boolean locations[] = new boolean[CIRCLE];
			
			int ants[] = new int[NUM_ANTS];
			boolean dirAnt[] = new boolean[NUM_ANTS];
			
			ants[0] = 0;
			dirAnt[0] = true;
			
			for(int i=1; i<NUM_ANTS; i++) {
				
				int nextIndex = -1;
				
				do {
					nextIndex = (int)(locations.length * Math.random());
				
				} while (locations[nextIndex]);
			
				locations[nextIndex] = true;
				
				ants[i] = nextIndex;
				
				int dirToUse = nextIndex = (int)(2 * Math.random());
				
				if(dirToUse == 1) {
					dirAnt[i] = true;
				} else {
					dirAnt[i] = false;
				}
			}
			
			boolean backToStart = runSim(ants, dirAnt, CIRCLE, NUM_SIMS <= 100 &&  CIRCLE <= 100);
			
			if(backToStart) {
				numSuccess++;
			}
			
		}
		
		double perc = (100.0 * numSuccess)/ (1.0 * NUM_SIMS);
		
		System.out.println("Red ant returns " + perc + "% of the time");
	}
	
	public static boolean runSim(int ants[], boolean dirAnt[], int CIRCLE, boolean verbose) {
		

		if(verbose) {
			System.out.println("START");
			printAnts(ants, dirAnt, CIRCLE);
		}
		
		for(int i=0; i<CIRCLE; i++) {
			
			boolean alreadyColided[] = new boolean[ants.length];
			
			for(int j=0; j<ants.length; j++) {
				
				if(!alreadyColided[j] ) {
					
					if(dirAnt[j]) {
						ants[j] = (ants[j] + 1) % CIRCLE;
					} else {
						ants[j] = (ants[j] - 1 + CIRCLE) % CIRCLE;
					}
				
					for(int j2=0; j2<ants.length; j2++) {
						if(!alreadyColided[j] 
								&& j2 != j 
								&& (dirAnt[j2] ^ dirAnt[j]) 
								&& ants[j] == ants[j2]) {
							
							dirAnt[j] = !dirAnt[j];
							dirAnt[j2] = !dirAnt[j2];
							
							//Collision:
							if( j2 > j) {
								
								alreadyColided[j2] = true;
								
								if(dirAnt[j]) {
									ants[j] = (ants[j] + 1) % CIRCLE;
								} else {
									ants[j] = (ants[j] - 1 + CIRCLE) % CIRCLE;
								}
							} else {
								//Never mind!
							}
						}
					}

				}
				
				
			}

			if(verbose) {
				printAnts(ants, dirAnt, CIRCLE);
			}
		}
		
		
		
		return ants[0] == 0;
	}
	
	public static void printAnts(int ants[], boolean dirAnt[], int CIRCLE) {
		String ret = "";
		String ret2 = "";
		
		for(int i=0; i<CIRCLE; i++) {
			
			boolean foundAnts = false;
			for(int j=0; j<ants.length; j++) {
				if(ants[j] == i) {
					
					if(! foundAnts) {
							
						ret += (j % 10) + "";
						
						if(dirAnt[j]) {
							ret2 += ">";
						} else {
							ret2 += "<";
						}
						foundAnts = true;

					} else {
						
						if(ret2.endsWith("#") == false) {
							ret2 = ret2.substring(0, ret2.length() - 1) + "#";
						}
					}
				}
			}
			
			if(foundAnts == false) {
				ret  += "_";
				ret2 += " ";
			}
			
			if(ret.length() != ret2.length()) {
				System.out.println("oops " + ret.length() + ", " +ret2.length());
			}
			
		}
		
		System.out.println(ret);
	
		System.out.println(ret2);
		System.out.println();
	}
	
}
