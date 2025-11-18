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

public class HolidayBonus {
	
	// Bonus constants
    public static final double HIGHEST_BONUS = 5000.0;
    public static final double LOWEST_BONUS = 1000.0;
    public static final double OTHER_BONUS = 2000.0;
	
	public HolidayBonus() {}
	
	static double[] calculateHolidayBonus(double[][] data) {
		double[] bonuses = new double[data.length];
		
		int maxCols = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i].length > maxCols) {
                maxCols = data[i].length;
            }
        }
        
        for (int col = 0; col < maxCols; col++) {

            // Find highest and lowest store indexes in this column
            int highestIndex = TwoDimRaggedArrayUtility.getHighestInColumnIndex(data, col);
            int lowestIndex = TwoDimRaggedArrayUtility.getLowestInColumnIndex(data, col);

            // Award bonuses
            for (int row = 0; row < data.length; row++) {

                // store must have this column
                if (col >= data[row].length) {
                    continue;
                }

                double val = data[row][col];

                // Negative or zero sales receive NO bonus
                if (val <= 0) {
                    continue;
                }

                if (row == highestIndex) {
                    bonuses[row] += HIGHEST_BONUS;
                } 
                else if (row == lowestIndex) {
                    bonuses[row] += LOWEST_BONUS;
                } 
                else {
                    bonuses[row] += OTHER_BONUS;
                }
            }
        }
        return bonuses;
	}
	
	static double calculateTotalHolidayBonus(double[][] data) {
		return 0;
	}
}
