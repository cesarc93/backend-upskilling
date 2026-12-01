package com.upskilling.w01.grademanager;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GradeManagerServiceTest {

    @Test
    void constructorRejectsNonPositiveCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new GradeManagerService(0));
        assertThrows(IllegalArgumentException.class, () -> new GradeManagerService(-5));
    }

    @Test
    void addGradeAndCalculateStatisticsHappyPath() {
        GradeManagerService service = new GradeManagerService(5);
        service.addGrade("Ana", 9.5);
        service.addGrade("Luis", 8.0);
        service.addGrade("Carla", 6.5);

        assertEquals(3, service.size());
        assertEquals(8.0, service.calculateAverage(), 0.001);
        assertEquals(9.5, service.findMax(), 0.001);
        assertEquals(6.5, service.findMin(), 0.001);
        assertEquals(3, service.countPassed(6.0));
    }

    @Test
    void addGradeThrowsWhenFull() {
        GradeManagerService service = new GradeManagerService(2);
        service.addGrade("Ana", 9.0);
        service.addGrade("Luis", 8.5);

        assertThrows(IllegalStateException.class, () -> service.addGrade("Pedro", 7.5));
    }

    @Test
    void addGradeRejectsInvalidNameOrGrade() {
        GradeManagerService service = new GradeManagerService(3);

        assertThrows(IllegalArgumentException.class, () -> service.addGrade(null, 8.0));
        assertThrows(IllegalArgumentException.class, () -> service.addGrade("   ", 8.0));
        assertThrows(IllegalArgumentException.class, () -> service.addGrade("Ana", -0.1));
        assertThrows(IllegalArgumentException.class, () -> service.addGrade("Ana", 10.1));
        assertThrows(IllegalArgumentException.class, () -> service.addGrade("Ana", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> service.addGrade("Ana", Double.POSITIVE_INFINITY));
    }

    @Test
    void statisticsThrowWhenNoGradesRecorded() {
        GradeManagerService service = new GradeManagerService(3);

        assertThrows(IllegalStateException.class, service::calculateAverage);
        assertThrows(IllegalStateException.class, service::findMax);
        assertThrows(IllegalStateException.class, service::findMin);
    }

    @Test
    void countPassed_ValidatesMinimumNoteAndBoundaryValues() {
        GradeManagerService service = new GradeManagerService(4);
        service.addGrade("A", 6.0);
        service.addGrade("B", 5.9);
        service.addGrade("C", 10.0);
        service.addGrade("D", 0.0);

        assertEquals(2, service.countPassed(6.0));
        assertEquals(4, service.countPassed(0.0));
        assertThrows(IllegalArgumentException.class, () -> service.countPassed(-1.0));
        assertThrows(IllegalArgumentException.class, () -> service.countPassed(10.5));
    }

    @Test
    void gradeDistributionCategorizesBoundaryGradesCorrectly() {
        GradeManagerService service = new GradeManagerService(6);
        service.addGrade("S1", 9.0);  // A
        service.addGrade("S2", 8.9);  // B
        service.addGrade("S3", 7.0);  // C
        service.addGrade("S4", 6.0);  // D
        service.addGrade("S5", 5.9);  // F
        service.addGrade("S6", 0.0);   // F

        int[] expected = {1, 1, 1, 1, 2};
        assertArrayEquals(expected, service.gradeDistribution());
    }
}