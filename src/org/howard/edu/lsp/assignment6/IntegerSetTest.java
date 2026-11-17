
package org.howard.edu.lsp.assignment6;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Assignment 6: JUnit 5 tests for IntegerSet.
 *
 * Tests use Arrange, Act, Assert and run independently.
 */
public class IntegerSetTest {

    // ===== clear() =====

    /**
     * Verify clear removes all elements from a populated set.
     */
    @Test
    public void testClearClearsPopulatedSet() {
        IntegerSet set = new IntegerSet();
        set.add(10);
        set.add(20);
        set.add(30);

        set.clear();

        assertTrue(set.isEmpty());
        assertEquals(0, set.length());
    }

    /**
     * Verify clearing an empty set leaves it empty.
     */
    @Test
    public void testClearClearsEmptySet() {
        IntegerSet set = new IntegerSet();

        set.clear();

        assertTrue(set.isEmpty());
        assertEquals(0, set.length());
    }

    // ===== length() =====

    /**
     * Verify length counts distinct elements only.
     */
    @Test
    public void testLengthCountsUniqueElements() {
        IntegerSet set = new IntegerSet();
        set.add(10);
        set.add(20);
        set.add(20);
        set.add(30);

        assertEquals(3, set.length());
    }

    /**
     * Verify a new set has length zero.
     */
    @Test
    public void testLengthEmptySetLength() {
        IntegerSet set = new IntegerSet();

        assertEquals(0, set.length());
    }

    // ===== equals() =====

    /**
     * Verify equality ignores insertion order.
     */
    @Test
    public void testEqualsIgnoresInsertionOrder() {
        IntegerSet a = new IntegerSet();
        a.add(10);
        a.add(20);
        a.add(30);

        IntegerSet b = new IntegerSet();
        b.add(30);
        b.add(10);
        b.add(20);

        assertTrue(a.equals(b));
        assertTrue(b.equals(a));
    }

    /**
     * Verify equal-sized sets with different contents differ.
     */
    @Test
    public void testEqualsDetectsDifferentContents() {
        IntegerSet a = new IntegerSet();
        a.add(10);
        a.add(20);

        IntegerSet b = new IntegerSet();
        b.add(10);
        b.add(30);

        assertFalse(a.equals(b));
        assertFalse(b.equals(a));
    }

    /**
     * Verify two empty sets are equal.
     */
    @Test
    public void testEqualsEmptySetsEqual() {
        IntegerSet a = new IntegerSet();
        IntegerSet b = new IntegerSet();

        assertTrue(a.equals(b));
        assertTrue(b.equals(a));
    }

    /**
     * Verify reflexive equality and different sizes.
     */
    @Test
    public void testEqualsSameObjectAndDifferentSizes() {
        IntegerSet a = new IntegerSet();
        a.add(10);
        a.add(20);

        IntegerSet b = new IntegerSet();
        b.add(10);

        assertTrue(a.equals(a));
        assertFalse(a.equals(b));
        assertFalse(b.equals(a));
    }

    // ===== contains() =====

    /**
     * Verify present and absent element membership.
     */
    @Test
    public void testContainsPresentAndAbsent() {
        IntegerSet set = new IntegerSet();
        set.add(10);
        set.add(20);

        assertTrue(set.contains(10));
        assertTrue(set.contains(20));
        assertFalse(set.contains(30));
    }

    /**
     * Verify an empty set contains nothing.
     */
    @Test
    public void testContainsEmptySetContainsNothing() {
        IntegerSet set = new IntegerSet();

        assertFalse(set.contains(10));
        assertFalse(set.contains(0));
    }

    // ===== largest() =====

    /**
     * Verify largest across negative, zero, and positive values.
     */
    @Test
    public void testLargestNegativeAndPositiveValues() {
        IntegerSet set = new IntegerSet();
        set.add(-20);
        set.add(0);
        set.add(15);
        set.add(50);
        set.add(-100);

        assertEquals(50, set.largest());
    }

    /**
     * Verify largest throws on an empty set.
     */
    @Test
    public void testLargestEmptySetThrowsException() {
        IntegerSet set = new IntegerSet();

        assertThrows(IllegalStateException.class,
                () -> set.largest());
    }

    // ===== smallest() =====

    /**
     * Verify smallest across negative, zero, and positive values.
     */
    @Test
    public void testSmallestNegativeAndPositiveValues() {
        IntegerSet set = new IntegerSet();
        set.add(10);
        set.add(-50);
        set.add(0);
        set.add(100);
        set.add(-20);

        assertEquals(-50, set.smallest());
    }

    /**
     * Verify smallest throws on an empty set.
     */
    @Test
    public void testSmallestEmptySetThrowsException() {
        IntegerSet set = new IntegerSet();

        assertThrows(IllegalStateException.class,
                () -> set.smallest());
    }

    // ===== add() =====

    /**
     * Verify repeated additions do not create duplicates.
     */
    @Test
    public void testAddIgnoresDuplicates() {
        IntegerSet set = new IntegerSet();

        set.add(10);
        set.add(10);
        set.add(10);

        assertEquals(1, set.length());
        assertTrue(set.contains(10));
        assertEquals("[10]", set.toString());
    }

    /**
     * Verify minimum and maximum integer boundaries.
     */
    @Test
    public void testAddHandlesIntegerBoundaries() {
        IntegerSet set = new IntegerSet();

        set.add(Integer.MIN_VALUE);
        set.add(Integer.MAX_VALUE);
        set.add(0);

        assertEquals(3, set.length());
        assertTrue(set.contains(Integer.MIN_VALUE));
        assertTrue(set.contains(Integer.MAX_VALUE));
        assertTrue(set.contains(0));
        assertEquals(Integer.MIN_VALUE, set.smallest());
        assertEquals(Integer.MAX_VALUE, set.largest());
    }

    // ===== remove() =====

    /**
     * Verify removing an existing element.
     */
    @Test
    public void testRemoveRemovesExistingElement() {
        IntegerSet set = new IntegerSet();
        set.add(10);
        set.add(20);
        set.add(30);

        set.remove(20);

        assertFalse(set.contains(20));
        assertTrue(set.contains(10));
        assertTrue(set.contains(30));
        assertEquals(2, set.length());
    }

    /**
     * Verify removing an absent element changes nothing.
     */
    @Test
    public void testRemoveIgnoresAbsentElement() {
        IntegerSet set = new IntegerSet();
        set.add(10);
        set.add(20);

        set.remove(99);

        assertEquals(2, set.length());
        assertEquals("[10, 20]", set.toString());
    }

    // ===== union() =====

    /**
     * Verify union contains all distinct elements.
     */
    @Test
    public void testUnionOverlappingSets() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);
        a.add(3);

        IntegerSet b = new IntegerSet();
        b.add(3);
        b.add(4);
        b.add(5);

        IntegerSet result = a.union(b);

        assertEquals("[1, 2, 3, 4, 5]", result.toString());
        assertEquals(5, result.length());
    }

    /**
     * Verify union with empty and same operand.
     */
    @Test
    public void testUnionEmptyAndSameOperand() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet empty = new IntegerSet();

        assertEquals("[1, 2]", a.union(empty).toString());
        assertEquals("[1, 2]", empty.union(a).toString());
        assertEquals("[1, 2]", a.union(a).toString());
    }

    /**
     * Verify union does not mutate inputs and returns
     * an independent result.
     */
    @Test
    public void testUnionDoesNotMutateInputs() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(2);
        b.add(3);

        IntegerSet result = a.union(b);

        assertNotSame(a, result);
        assertNotSame(b, result);
        assertEquals("[1, 2, 3]", result.toString());
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());

        result.add(99);
        result.remove(2);

        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
        assertEquals("[1, 3, 99]", result.toString());
    }

    // ===== intersect() =====

    /**
     * Verify intersection contains only shared elements.
     */
    @Test
    public void testIntersectOverlappingSets() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);
        a.add(3);

        IntegerSet b = new IntegerSet();
        b.add(2);
        b.add(3);
        b.add(4);

        IntegerSet result = a.intersect(b);

        assertEquals("[2, 3]", result.toString());
        assertEquals(2, result.length());
    }

    /**
     * Verify disjoint and self-intersection.
     */
    @Test
    public void testIntersectDisjointAndSameOperand() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(3);
        b.add(4);

        assertTrue(a.intersect(b).isEmpty());
        assertEquals("[1, 2]", a.intersect(a).toString());
    }

    /**
     * Verify intersection result independence.
     */
    @Test
    public void testIntersectIndependentResult() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(2);
        b.add(3);

        IntegerSet result = a.intersect(b);

        assertNotSame(a, result);
        assertNotSame(b, result);
        assertEquals("[2]", result.toString());
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());

        result.add(99);
        result.remove(2);

        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
        assertEquals("[99]", result.toString());
    }

    // ===== diff() =====

    /**
     * Verify difference direction matters.
     */
    @Test
    public void testDiffDirectionMatters() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);
        a.add(3);

        IntegerSet b = new IntegerSet();
        b.add(3);
        b.add(4);

        assertEquals("[1, 2]", a.diff(b).toString());
        assertEquals("[4]", b.diff(a).toString());
    }

    /**
     * Verify difference with empty and same operand.
     */
    @Test
    public void testDiffEmptyAndSameOperand() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet empty = new IntegerSet();

        assertEquals("[1, 2]", a.diff(empty).toString());
        assertTrue(empty.diff(a).isEmpty());
        assertTrue(a.diff(a).isEmpty());
    }

    /**
     * Verify difference result independence.
     */
    @Test
    public void testDiffIndependentResult() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);
        a.add(3);

        IntegerSet b = new IntegerSet();
        b.add(3);
        b.add(4);

        IntegerSet result = a.diff(b);

        assertNotSame(a, result);
        assertNotSame(b, result);
        assertEquals("[1, 2]", result.toString());
        assertEquals("[1, 2, 3]", a.toString());
        assertEquals("[3, 4]", b.toString());

        result.add(99);
        result.remove(1);

        assertEquals("[1, 2, 3]", a.toString());
        assertEquals("[3, 4]", b.toString());
        assertEquals("[2, 99]", result.toString());
    }

    // ===== complement() =====

    /**
     * Verify complement returns elements in B but not A.
     */
    @Test
    public void testComplementReverseDifference() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);
        a.add(3);

        IntegerSet b = new IntegerSet();
        b.add(3);
        b.add(4);
        b.add(5);

        assertEquals("[4, 5]", a.complement(b).toString());
        assertEquals("[1, 2]", b.complement(a).toString());
    }

    /**
     * Verify complement with empty operands.
     */
    @Test
    public void testComplementEmptyOperands() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet empty = new IntegerSet();

        assertEquals("[1, 2]", empty.complement(a).toString());
        assertTrue(a.complement(empty).isEmpty());
        assertTrue(empty.complement(empty).isEmpty());
    }

    /**
     * Verify complement result independence.
     */
    @Test
    public void testComplementIndependentResult() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(2);
        b.add(3);

        IntegerSet result = a.complement(b);

        assertNotSame(a, result);
        assertNotSame(b, result);
        assertEquals("[3]", result.toString());
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());

        result.add(99);
        result.remove(3);

        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
        assertEquals("[99]", result.toString());
    }

    // ===== isSubsetOf() =====

    /**
     * Verify a proper subset is recognized.
     */
    @Test
    public void testIsSubsetOfProperSubset() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(1);
        b.add(2);
        b.add(3);

        assertTrue(a.isSubsetOf(b));
        assertFalse(b.isSubsetOf(a));
    }

    /**
     * Verify a set missing an element is not a subset.
     */
    @Test
    public void testIsSubsetOfNotSubset() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(4);

        IntegerSet b = new IntegerSet();
        b.add(1);
        b.add(2);
        b.add(3);

        assertFalse(a.isSubsetOf(b));
    }

    /**
     * Verify equal sets are subsets of each other.
     */
    @Test
    public void testIsSubsetOfEqualSets() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(2);
        b.add(1);

        assertTrue(a.isSubsetOf(b));
        assertTrue(b.isSubsetOf(a));
    }

    /**
     * Verify empty set subset behavior.
     */
    @Test
    public void testIsSubsetOfEmptyCases() {
        IntegerSet empty = new IntegerSet();

        IntegerSet a = new IntegerSet();
        a.add(1);

        assertTrue(empty.isSubsetOf(a));
        assertFalse(a.isSubsetOf(empty));
        assertTrue(empty.isSubsetOf(empty));
    }

    // ===== isDisjoint() =====

    /**
     * Verify sets without shared elements are disjoint.
     */
    @Test
    public void testIsDisjointNoOverlap() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(3);
        b.add(4);

        assertTrue(a.isDisjoint(b));
        assertTrue(b.isDisjoint(a));
    }

    /**
     * Verify overlapping sets are not disjoint.
     */
    @Test
    public void testIsDisjointOverlap() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(2);
        b.add(3);

        assertFalse(a.isDisjoint(b));
        assertFalse(b.isDisjoint(a));
    }

    /**
     * Verify empty and same-operand disjointness.
     */
    @Test
    public void testIsDisjointEmptyAndSameOperand() {
        IntegerSet a = new IntegerSet();
        a.add(1);

        IntegerSet empty = new IntegerSet();

        assertTrue(a.isDisjoint(empty));
        assertTrue(empty.isDisjoint(a));
        assertFalse(a.isDisjoint(a));
        assertTrue(empty.isDisjoint(empty));
    }

    // ===== symmetricDiff() =====

    /**
     * Verify elements appearing in exactly one set.
     */
    @Test
    public void testSymmetricDiffPartiallyOverlappingSets() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);
        a.add(3);

        IntegerSet b = new IntegerSet();
        b.add(3);
        b.add(4);
        b.add(5);

        IntegerSet result = a.symmetricDiff(b);

        assertEquals("[1, 2, 4, 5]", result.toString());
        assertEquals(4, result.length());
        assertFalse(result.contains(3));
    }

    /**
     * Verify symmetric difference of identical sets is empty.
     */
    @Test
    public void testSymmetricDiffIdenticalSets() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(2);
        b.add(1);

        assertTrue(a.symmetricDiff(b).isEmpty());
        assertTrue(a.symmetricDiff(a).isEmpty());
    }

    /**
     * Verify symmetric difference with empty and disjoint sets.
     */
    @Test
    public void testSymmetricDiffEmptyAndDisjointSets() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(3);
        b.add(4);

        IntegerSet empty = new IntegerSet();

        assertEquals("[1, 2]", a.symmetricDiff(empty).toString());
        assertEquals("[1, 2]", empty.symmetricDiff(a).toString());
        assertEquals("[1, 2, 3, 4]", a.symmetricDiff(b).toString());
    }

    /**
     * Verify symmetric difference result independence.
     */
    @Test
    public void testSymmetricDiffIndependentResult() {
        IntegerSet a = new IntegerSet();
        a.add(1);
        a.add(2);

        IntegerSet b = new IntegerSet();
        b.add(2);
        b.add(3);

        IntegerSet result = a.symmetricDiff(b);

        assertNotSame(a, result);
        assertNotSame(b, result);
        assertEquals("[1, 3]", result.toString());
        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());

        result.add(99);
        result.remove(1);

        assertEquals("[1, 2]", a.toString());
        assertEquals("[2, 3]", b.toString());
        assertEquals("[3, 99]", result.toString());
    }

    // ===== isEmpty() =====

    /**
     * Verify a newly constructed set is empty.
     */
    @Test
    public void testIsEmptyNewSet() {
        IntegerSet set = new IntegerSet();

        assertTrue(set.isEmpty());
    }

    /**
     * Verify a populated set is not empty.
     */
    @Test
    public void testIsEmptyPopulatedSet() {
        IntegerSet set = new IntegerSet();
        set.add(10);

        assertFalse(set.isEmpty());
    }

    /**
     * Verify a populated set becomes empty after clear.
     */
    @Test
    public void testIsEmptyAfterClear() {
        IntegerSet set = new IntegerSet();
        set.add(10);
        set.add(20);

        set.clear();

        assertTrue(set.isEmpty());
    }

    // ===== toString() =====

    /**
     * Verify ascending numeric order.
     */
    @Test
    public void testToStringAscendingOrder() {
        IntegerSet set = new IntegerSet();
        set.add(50);
        set.add(-10);
        set.add(20);
        set.add(0);

        assertEquals("[-10, 0, 20, 50]", set.toString());
    }

    /**
     * Verify empty set formatting.
     */
    @Test
    public void testToStringEmptyFormatting() {
        IntegerSet set = new IntegerSet();

        assertEquals("[]", set.toString());
    }

    /**
     * Verify brackets, spacing, and duplicate suppression.
     */
    @Test
    public void testToStringExactSpacingAndDuplicates() {
        IntegerSet set = new IntegerSet();
        set.add(3);
        set.add(1);
        set.add(2);
        set.add(2);
        set.add(1);

        assertEquals("[1, 2, 3]", set.toString());
        assertEquals(3, set.length());
    }
}
