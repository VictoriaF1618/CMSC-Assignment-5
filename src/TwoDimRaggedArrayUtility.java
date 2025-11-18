/*
 * Class: CMSC203 
 * Instructor: Farnaz Eivazi
 * Description: (Give a brief description for each Class)
 * Due: 11/17/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Victoria Falade
*/

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public final class TwoDimRaggedArrayUtility {
	
	public TwoDimRaggedArrayUtility(){}
	
	public static double getAverage(double[][] data){
		double total = 0;
		int count = 0;

		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				total += data[i][j];
				count++;
			}
		}

		return (count == 0) ? 0 : total / count;
	}
	
	public static double getColumnTotal(double[][] data, int col) {
		double total = 0;
		for (int i = 0; i < data.length; i++) {
			if (col < data[i].length) {
				total += data[i][col];
			}
	    }
		return total;
	}
	
	public static double getHighestInArray(double[][] data) {
		double highest = data[0][0];

		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				if (data[i][j] > highest) {
					highest = data[i][j];
				}
			}
		}
		return highest;
	}
	
	public static double getHighestInColumn(double[][] data, int col) {
		int firstRow = -1;
			for (int i = 0; i < data.length; i++) {
				if (col < data[i].length) {
					firstRow = i;
					break;
				}
			}

			double highest = data[firstRow][col];

			for (int i = firstRow + 1; i < data.length; i++) {
				if (col < data[i].length && data[i][col] > highest) {
					highest = data[i][col];
				}
		    }
		    return highest;
	}
	
	public static int getHighestInColumnIndex(double[][] data, int col){
		int firstRow = -1;
	    for (int i = 0; i < data.length; i++) {
	        if (col < data[i].length) {
	            firstRow = i;
	            break;
	        }
	    }

	    double highest = data[firstRow][col];
	    int index = firstRow;

	    for (int i = firstRow + 1; i < data.length; i++) {
	        if (col < data[i].length && data[i][col] > highest) {
	            highest = data[i][col];
	            index = i;
	        }
	    }
	    return index;
	}
	
	public static double getHighestInRow(double[][] data, int row) {
		double highest = data[row][0];

	    for (int j = 1; j < data[row].length; j++) {
	        if (data[row][j] > highest) {
	            highest = data[row][j];
	        }
	    }
	    return highest;
	}
	
	public static int getHighestInRowIndex(double[][] data, int row) {
		int index = 0;
	    double highest = data[row][0];

	    for (int j = 1; j < data[row].length; j++) {
	        if (data[row][j] > highest) {
	            highest = data[row][j];
	            index = j;
	        }
	    }
	    return index;
	}
	
	public static double getLowestInArray(double[][] data) {
		double lowest = data[0][0];

	    for (int i = 0; i < data.length; i++) {
	        for (int j = 0; j < data[i].length; j++) {
	            if (data[i][j] < lowest) {
	                lowest = data[i][j];
	            }
	        }
	    }
	    return lowest;
	}
	
	public static double getLowestInColumn(double[][] data, int col) {
	    int firstRow = -1;
	    for (int i = 0; i < data.length; i++) {
	        if (col < data[i].length) {
	            firstRow = i;
	            break;
	        }
	    }

	    double lowest = data[firstRow][col];

	    for (int i = firstRow + 1; i < data.length; i++) {
	        if (col < data[i].length && data[i][col] < lowest) {
	            lowest = data[i][col];
	        }
	    }
	    return lowest;
	}
	
	public static int getLowestInColumnIndex(double[][] data, int col) {
		int firstRow = -1;
	    for (int i = 0; i < data.length; i++) {
	        if (col < data[i].length) {
	            firstRow = i;
	            break;
	        }
	    }

	    int index = firstRow;
	    double lowest = data[firstRow][col];

	    for (int i = firstRow + 1; i < data.length; i++) {
	        if (col < data[i].length && data[i][col] < lowest) {
	            lowest = data[i][col];
	            index = i;
	        }
	    }

	    return index;
	}
	
	public static double getLowestInRow(double[][] data, int row) {
		double lowest = data[row][0];

	    for (int j = 1; j < data[row].length; j++) {
	        if (data[row][j] < lowest) {
	            lowest = data[row][j];
	        }
	    }
	    return lowest;
	}
	
	public static int getLowestInRowIndex(double[][] data, int row) {
		int index = 0;
	    double lowest = data[row][0];

	    for (int j = 1; j < data[row].length; j++) {
	        if (data[row][j] < lowest) {
	            lowest = data[row][j];
	            index = j;
	        }
	    }
	    return index;
	}
	
	public static double getRowTotal(double[][] data, int row) {
		double total = 0;
	    for (int j = 0; j < data[row].length; j++) {
	        total += data[row][j];
	    }
	    return total;
	}
	
	public static double getTotal(double[][] data) {
		double total = 0;
	    for (int i = 0; i < data.length; i++) {
	        for (int j = 0; j < data[i].length; j++) {
	            total += data[i][j];
	        }
	    }
	    return total;
	}
	
	public static double[][] readFile(File file) throws FileNotFoundException{
		Scanner scanner = new Scanner(file);
        ArrayList<double[]> rows = new ArrayList<>();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.trim().split("\\s+"); //CHECK THIS
            double[] row = new double[parts.length];
            for (int i = 0; i < parts.length; i++) {
                row[i] = Double.parseDouble(parts[i]);
            }
            rows.add(row);
        }
        scanner.close();
        return rows.toArray(new double[rows.size()][]);
	}
	
	public static void writeToFile(double[][] data, File outputFile) throws FileNotFoundException {
		FileWriter fw = null;
		try {
			fw = new FileWriter(outputFile);
		} catch (IOException e) {
			e.printStackTrace();
		}

	    for (int i = 0; i < data.length; i++) {
	        for (int j = 0; j < data[i].length; j++) {
	            try {
					fw.write(Double.toString(data[i][j]));
				} catch (IOException e) {
					e.printStackTrace();
				}
	            if (j < data[i].length - 1) {
	                try {
						fw.write(" ");
					} catch (IOException e) {
						e.printStackTrace();
					}
	            }
	        }
	        try {
				fw.write(System.lineSeparator());
			} catch (IOException e) {
				e.printStackTrace();
			} 
	    }

	    try {
			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
