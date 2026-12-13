package probs2015;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Scanner;
import java.util.Set;

import utils.Mapping;
import utilsPE.Fraction;
import utilsPE.Matrix;

public class prob19b {

	public static void main(String[] args) {
		Scanner in;
		try {
			in = new Scanner(new File("in2015/prob2015in19.txt"));
			//in = new Scanner(new File("in2015/prob2015in0.txt"));
			String medicine = "";
			
			int numRules = 0;
			HashMap<String, Integer> varToInt = new HashMap<String, Integer>();
			HashMap<Integer, String> IntToVar = new HashMap<Integer, String>();
			
			ArrayList <String>rules = new ArrayList<String>();
			
			int currentIndexAdd = 0;
			
			//Step 1 cound and get all the labels:
			while(in.hasNextLine()) {
				
				String line = in.nextLine();
				
				String token[] = line.split(" ");
				
				if(token.length == 3) {
					rules.add(line);
					
					if(varToInt.containsKey(token[0]) == false) {
						System.out.println("Set " + token[0] + " to 0");
						varToInt.put(token[0], currentIndexAdd);
						IntToVar.put(currentIndexAdd, token[0]);
						currentIndexAdd++;
					}
					String element;
					int lastIndex = 0;
					for(int i=1; i<token[2].length(); i++) {
						if(token[2].charAt(i) >='A' && token[2].charAt(i) <= 'Z') {
							element = token[2].substring(lastIndex, i);
							lastIndex = i;
							
							if(varToInt.containsKey(element) == false) {
								System.out.println("Set " + element + " to 0 (2)");
								varToInt.put(element, currentIndexAdd);
								IntToVar.put(currentIndexAdd, element);
								currentIndexAdd++;
							}
							
						}
					}
					//Handle last var:
					element = token[2].substring(lastIndex, token[2].length());
					lastIndex = token[2].length();
					
					if(varToInt.containsKey(element) == false) {
						
						System.out.println("Set " + element + " to 0 (3)");
						varToInt.put(element, currentIndexAdd);
						IntToVar.put(currentIndexAdd, element);
						currentIndexAdd++;
					}
					
					numRules++;
					
				} else if(token.length == 1 ){
					medicine = in.nextLine();
				}
			}
			
			//Step 2: figure out the values of the labels
			//labels have values because the creator of this puzzle was nice
			
			System.out.println("hello?");
			
			for(int i=0; i<IntToVar.size(); i++) {
				System.out.println("i = " + i + ": " + IntToVar.get(i));
			}
			System.out.println();
			
			Fraction matrix[][] = new Fraction[numRules][IntToVar.size() + 1];
			
			for(int i=0; i<matrix.length; i++) {
				for(int j=0; j<matrix[0].length; j++) {
					matrix[i][j] = Fraction.ZERO;
				}
			}
			
			for(int i=0; i<matrix.length; i++) {
				matrix[i][IntToVar.size()] = Fraction.ONE;
			}
			
			for(int i=0; i<rules.size(); i++) {
				String token[] = rules.get(i).split(" ");
				int indexVar = varToInt.get(token[0]);
				System.out.println(token[0]);
				
				matrix[i][indexVar] = Fraction.minus( matrix[i][indexVar], Fraction.ONE);
				
				String element;
				int lastIndex = 0;
				for(int j=1; j<token[2].length(); j++) {
					if(token[2].charAt(j) >='A' && token[2].charAt(j) <= 'Z') {
						element = token[2].substring(lastIndex, j);
						lastIndex = j;
						
						System.out.println("Element tried: " + element);
						indexVar = varToInt.get(element);
						
						matrix[i][indexVar] = Fraction.plus( matrix[i][indexVar], Fraction.ONE);
						
						
					}
				}
				//Handle last var:
				element = token[2].substring(lastIndex, token[2].length());
				indexVar = varToInt.get(element);
				matrix[i][indexVar] = Fraction.plus( matrix[i][indexVar], Fraction.ONE);
				
			}
			
			
			for(int i=0; i<matrix.length; i++) {
				for(int j=0; j<matrix[0].length; j++) {
					System.out.print(matrix[i][j] + "\t");
				}
				System.out.println();
			}
			
			Fraction matrixAnswer[] =  utilsPE.Matrix.solveMatrixSlow(matrix);
			
			
			for(int i=0; i<varToInt.size(); i++) {
				System.out.println( "( " + IntToVar.get(i) + ") = " +matrixAnswer[i] + "\t");
			}
			
			Fraction result2[][] = utilsPE.Matrix.getReducedRowEchelonForm(matrix);

			System.out.println();
			for(int i=0; i<result2.length; i++) {
				for(int j=0; j<result2[0].length; j++) {
					System.out.print(result2[i][j] + "    ");
				}
				System.out.println();
			}
			System.out.println();
			System.out.println();
			
			///Step 3:
			//Count up the answer:
			
			String element;
			double count = 0.0;
			int lastIndex = 0;
			for(int i=1; i<medicine.length(); i++) {
				if(medicine.charAt(i) >='A' && medicine.charAt(i) <= 'Z') {
					element = medicine.substring(lastIndex, i);
					lastIndex = i;
					
					int indexVar = varToInt.get(element);
					
					count += matrixAnswer[indexVar].getDecimalFormat();
					
				}
			}
			//handle last element
			element = medicine.substring(lastIndex, medicine.length());
			int indexVar = varToInt.get(element);
			count += matrixAnswer[indexVar].getDecimalFormat();
			
			System.out.println("Answer to part 2: " + count);
			in.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
		}
	}
	
}

//CRnCaSiRnCaCaCaFYFArFYFArRnFArF

//CRnCaSiRnBSiRnFArTiBPTiTiBFArPBCaSiThSiRnTiBPBPMgArCaSiRnTiMgArCaSiThCaSiRnFArRnSiRnFArTiTiBFArCaCaSiRnSiThCaCaSiRnMgArFYSiRnFYCaFArSiThCaSiThPBPTiMgArCaPRnSiAlArPBCaCaSiRnFYSiThCaRnFArArCaCaSiRnPBSiRnFArMgYCaCaCaCaSiThCaCaSiAlArCaCaSiRnPBSiAlArBCaCaCaCaSiThCaPBSiThPBPBCaSiRnFYFArSiThCaSiRnFArBCaCaSiRnFYFArSiThCaPBSiThCaSiRnPMgArRnFArPTiBCaPRnFArCaCaCaCaSiRnCaCaSiRnFYFArFArBCaSiThFArThSiThSiRnTiRnPMgArFArCaSiThCaPBCaSiRnBFArCaCaPRnCaCaPMgArSiRnFYFArCaSiThRnPBPMgAr
//Plan: maybe go backwards...