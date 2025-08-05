package sysImplementation;

public class Utilities {
	// Converts an array to a string with elements separated by a given character.
	public static java.lang.String getArrayString(int[] array, char separator) {
		if (array == null) {
			throw new java.lang.IllegalArgumentException();
		}

		String arrayContainer = "";
		for (int i = 0; i < array.length; i++) {
			arrayContainer += array[i];
			if (i != array.length - 1) {
				arrayContainer += separator;
			}
		}
		return arrayContainer;
	}

	// Counts elements within the specified range in an array.
	public static int getInstances(int[] array, int lowerLimit, int upperLimit) 
	{
		if (array == null) {
			throw new java.lang.IllegalArgumentException("Can't be null");
		}

		int count = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i] >= lowerLimit && array[i] <= upperLimit) {
				count++;
			}
		}
		return count;
	}

	// Filters elements in the specified range from an array.
	public static int[] filter(int[] array, int lowerLimit, int upperLimit) {
		if (array == null) {
			throw new java.lang.IllegalArgumentException();
		}
		if (lowerLimit > upperLimit) {
			throw new java.lang.IllegalArgumentException();
		}

		// Gets the number of instances in the range
		int brook = getInstances(array, lowerLimit, upperLimit);

		// Create a new array to hold the values
		int[] newArray = new int[brook];
		int index = 0;

		// Add elements within the range to the new array
		for (int i = 0; i < array.length; i++) {
			if (array[i] >= lowerLimit && array[i] <= upperLimit) {
				newArray[index] = array[i];
				index++;
			}
		}

		return newArray;
		// return new array
	}

	// Rotates an array left or right by a c number of positions.
	public static void rotate(int[] array, boolean leftRotation, int positions) 
	{
		if (array == null) {
			throw new java.lang.IllegalArgumentException();
		}
		if (array.length < 2 || positions == 0) {
			return; // No rotation needed
		}

		// Limit positions to within the array length
		positions = positions % array.length;
		if (positions == 0) {
			return;
		}

		int length = array.length;

		if (leftRotation) {
			// Store the first positions elements in a temporary array
			int[] temp = new int[positions];
			for (int i = 0; i < positions; i++) {
				temp[i] = array[i];
			}

			// Shift the remaining elements to the left
			for (int i = 0; i < length - positions; i++) {
				array[i] = array[i + positions];
			}

			// Put the temporary elements back at the end of the array
			for (int i = 0; i < positions; i++) {
				array[length - positions + i] = temp[i];
			}
		} else {
			// Store the last positions elements in a temporary array
			int[] temp = new int[positions];
			for (int i = 0; i < positions; i++) {
				temp[i] = array[length - positions + i];
			}

			// Shift the remaining elements to the right
			for (int i = length - 1; i >= positions; i--) {
				array[i] = array[i - positions];
			}

			// Put the temporary elements back at the beginning of the array
			for (int i = 0; i < positions; i++) {
				array[i] = temp[i];
			}
		}
	}

	// Returns elements in an array with a length longer than a specified value.
	public static java.lang.StringBuffer[] getArrayStringsLongerThan
	(java.lang.StringBuffer[] array, int length) {
		if (array == null) {
			throw new IllegalArgumentException();
		}

		int count = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].length() > length) {
				count++;
			}
		}

		StringBuffer[] result = new StringBuffer[count];
		int index = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i].length() > length) {
				result[index++] = new StringBuffer(array[i].toString());
			}
		}

		return result;
	}

}
