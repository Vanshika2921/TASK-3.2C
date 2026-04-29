package sit707_tasks;

import org.junit.Assert;
import org.junit.Test;

/**
 * @author Ahsan Habib
 */
public class DateUtilTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "225159328";
        Assert.assertNotNull(studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Vanshika Dhawan";
        Assert.assertNotNull(studentName);
    }

    // ===== VALID EQUIVALENCE TESTS =====

    @Test
    public void testNormalDate() {
        DateUtil d = new DateUtil(15, 1, 2023);
        d.increment();
        Assert.assertEquals(16, d.getDay());
    }

    @Test
    public void testEndOf31DayMonth() {
        DateUtil d = new DateUtil(31, 1, 2023);
        d.increment();
        Assert.assertEquals(1, d.getDay());
        Assert.assertEquals(2, d.getMonth());
    }

    @Test
    public void testEndOf30DayMonth() {
        DateUtil d = new DateUtil(30, 4, 2023);
        d.increment();
        Assert.assertEquals(1, d.getDay());
        Assert.assertEquals(5, d.getMonth());
    }

    @Test
    public void testFebNonLeap() {
        DateUtil d = new DateUtil(28, 2, 2023);
        d.increment();
        Assert.assertEquals(1, d.getDay());
    }

    @Test
    public void testFebLeap() {
        DateUtil d = new DateUtil(29, 2, 2024);
        d.increment();
        Assert.assertEquals(1, d.getDay());
    }

    @Test
    public void testLeapNormal() {
        DateUtil d = new DateUtil(28, 2, 2024);
        d.increment();
        Assert.assertEquals(29, d.getDay());
    }

    @Test
    public void testYearBoundarySafe() {
        DateUtil d = new DateUtil(31, 12, 2023);
        d.increment();
        Assert.assertEquals(1, d.getDay());
        Assert.assertEquals(1, d.getMonth());
        Assert.assertEquals(2024, d.getYear());
    }

    @Test
    public void testDecrementNormal() {
        DateUtil d = new DateUtil(15, 6, 2023);
        d.decrement();
        Assert.assertEquals(14, d.getDay());
    }

    @Test
    public void testDecrementMonthBoundary() {
        DateUtil d = new DateUtil(1, 5, 2023);
        d.decrement();
        Assert.assertEquals(30, d.getDay());
    }

    @Test
    public void testDecrementYearBoundary() {
        DateUtil d = new DateUtil(1, 1, 2024);
        d.decrement();
        Assert.assertEquals(31, d.getDay());
        Assert.assertEquals(12, d.getMonth());
        Assert.assertEquals(2023, d.getYear());
    }

    // ===== INVALID TESTS =====

    @Test(expected = RuntimeException.class)
    public void testInvalidDay() {
        new DateUtil(32, 1, 2023);
    }

    @Test(expected = RuntimeException.class)
    public void testInvalidMonth() {
        new DateUtil(10, 13, 2023);
    }

    @Test(expected = RuntimeException.class)
    public void testInvalidYear() {
        new DateUtil(10, 1, 1600);
    }

    @Test(expected = RuntimeException.class)
    public void testInvalidLeapDay() {
        new DateUtil(29, 2, 2023);
    }

    @Test(expected = RuntimeException.class)
    public void testInvalid31In30Month() {
        new DateUtil(31, 4, 2023);
    }
}