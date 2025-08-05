package tests;

import static org.junit.Assert.*;
import org.junit.Test;
import sysImplementation.Utilities;

public class StudentTests {

    @Test
    public void testGetArrayString_validArray() {
        int[] array = {1, 2, 3, 4};
        assertEquals("1,2,3,4", Utilities.getArrayString(array, ','));
    }

    @Test
    public void testGetArrayString_emptyArray() {
        int[] array = {};
        assertEquals("", Utilities.getArrayString(array, ','));
    }

    @Test
    public void testGetArrayString_nullArray() {
        assertThrows(IllegalArgumentException.class, () -> Utilities.getArrayString(null, ','));
    }

    @Test
    public void testGetInstances_withinRange() {
        int[] array = {1, 2, 3, 4, 5, 6};
        assertEquals(3, Utilities.getInstances(array, 2, 4));
    }

    @Test
    public void testGetInstances_outOfRange() {
        int[] array = {1, 2, 3};
        assertEquals(0, Utilities.getInstances(array, 10, 15));
    }

    @Test
    public void testGetInstances_nullArray() {
        assertThrows(IllegalArgumentException.class, () -> Utilities.getInstances(null, 1, 5));
    }

    @Test
    public void testFilter_withinRange() {
        int[] array = {1, 2, 3, 4, 5, 6};
        int[] expected = {2, 3, 4};
        assertArrayEquals(expected, Utilities.filter(array, 2, 4));
    }

    @Test
    public void testFilter_outOfRange() {
        int[] array = {1, 2, 3};
        int[] expected = {};
        assertArrayEquals(expected, Utilities.filter(array, 10, 15));
    }

    @Test
    public void testFilter_invalidRange() {
        int[] array = {1, 2, 3};
        assertThrows(IllegalArgumentException.class, () -> Utilities.filter(array, 5, 3));
    }

    @Test
    public void testRotate_leftRotation() {
        int[] array = {1, 2, 3, 4, 5};
        int[] expected = {3, 4, 5, 1, 2};
        Utilities.rotate(array, true, 2);
        assertArrayEquals(expected, array);
    }

    @Test
    public void testRotate_rightRotation() {
        int[] array = {1, 2, 3, 4, 5};
        int[] expected = {4, 5, 1, 2, 3};
        Utilities.rotate(array, false, 2);
        assertArrayEquals(expected, array);
    }

    @Test
    public void testRotate_zeroPositions() {
        int[] array = {1, 2, 3};
        int[] expected = {1, 2, 3};
        Utilities.rotate(array, true, 0);
        assertArrayEquals(expected, array);
    }

    @Test
    public void testRotate_nullArray() {
        assertThrows(IllegalArgumentException.class, () -> Utilities.rotate(null, true, 2));
    }

    @Test
    public void testGetArrayStringsLongerThan() {
        StringBuffer[] array = {
            new StringBuffer("short"),
            new StringBuffer("very long string"),
            new StringBuffer("longer")
        };
        StringBuffer[] result = Utilities.getArrayStringsLongerThan(array, 5);
        assertEquals(2, result.length);
        assertEquals("very long string", result[0].toString());
        assertEquals("longer", result[1].toString());
    }

    @Test
    public void testGetArrayStringsLongerThan_noLongStrings() {
        StringBuffer[] array = {
            new StringBuffer("a"),
            new StringBuffer("b"),
            new StringBuffer("c")
        };
        StringBuffer[] result = Utilities.getArrayStringsLongerThan(array, 5);
        assertEquals(0, result.length);
    }

    @Test
    public void testGetArrayStringsLongerThan_nullArray() {
        assertThrows(IllegalArgumentException.class, () -> Utilities.getArrayStringsLongerThan(null, 5));
    }
}
