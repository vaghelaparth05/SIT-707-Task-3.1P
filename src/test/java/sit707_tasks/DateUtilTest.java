package sit707_tasks;

import org.junit.Assert;
import org.junit.Test;

public class DateUtilTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "225139485";	
        Assert.assertNotNull("Student ID should not be null", studentId);
        Assert.assertEquals("225139485", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Parth Vaghela";
        Assert.assertNotNull("Student name should not be null", studentName);
        Assert.assertEquals("Parth Vaghela", studentName);
    }

    @Test
    public void testNormalDateIncrement() {
        DateUtil date = new DateUtil(15, 6, 2024);
        date.increment();

        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(6, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testNormalDateDecrement() {
        DateUtil date = new DateUtil(15, 6, 2024);
        date.decrement();

        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(6, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testMinimumDayBoundaryIncrement() {
        DateUtil date = new DateUtil(1, 6, 2024);
        date.increment();

        Assert.assertEquals(2, date.getDay());
        Assert.assertEquals(6, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testMinimumDayBoundaryDecrement() {
        DateUtil date = new DateUtil(1, 6, 2024);
        date.decrement();

        Assert.assertEquals(31, date.getDay());
        Assert.assertEquals(5, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testThirtyDayMonthMaximumBoundaryIncrement() {
        DateUtil date = new DateUtil(30, 6, 2024);
        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(7, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testThirtyDayMonthMaximumBoundaryDecrement() {
        DateUtil date = new DateUtil(30, 6, 2024);
        date.decrement();

        Assert.assertEquals(29, date.getDay());
        Assert.assertEquals(6, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testThirtyOneDayMonthMaximumBoundaryIncrement() {
        DateUtil date = new DateUtil(31, 1, 2024);
        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testThirtyOneDayMonthMaximumBoundaryDecrement() {
        DateUtil date = new DateUtil(31, 1, 2024);
        date.decrement();

        Assert.assertEquals(30, date.getDay());
        Assert.assertEquals(1, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testFebruaryNonLeapYearIncrement() {
        DateUtil date = new DateUtil(28, 2, 2023);
        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(3, date.getMonth());
        Assert.assertEquals(2023, date.getYear());
    }

    @Test
    public void testFebruaryLeapYearIncrementFrom28() {
        DateUtil date = new DateUtil(28, 2, 2024);
        date.increment();

        Assert.assertEquals(29, date.getDay());
        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testFebruaryLeapYearIncrementFrom29() {
        DateUtil date = new DateUtil(29, 2, 2024);
        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(3, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testMarchFirstDecrementInNonLeapYear() {
        DateUtil date = new DateUtil(1, 3, 2023);
        date.decrement();

        Assert.assertEquals(28, date.getDay());
        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(2023, date.getYear());
    }

    @Test
    public void testMarchFirstDecrementInLeapYear() {
        DateUtil date = new DateUtil(1, 3, 2024);
        date.decrement();

        Assert.assertEquals(29, date.getDay());
        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testYearBoundaryIncrement() {
        DateUtil date = new DateUtil(31, 12, 2023);
        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(1, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testYearBoundaryDecrement() {
        DateUtil date = new DateUtil(1, 1, 2024);
        date.decrement();

        Assert.assertEquals(31, date.getDay());
        Assert.assertEquals(12, date.getMonth());
        Assert.assertEquals(2023, date.getYear());
    }

    @Test
    public void testMinimumSupportedDateIncrement() {
        DateUtil date = new DateUtil(1, 1, 1700);
        date.increment();

        Assert.assertEquals(2, date.getDay());
        Assert.assertEquals(1, date.getMonth());
        Assert.assertEquals(1700, date.getYear());
    }

    @Test(expected = IllegalStateException.class)
    public void testMinimumSupportedDateCannotDecrement() {
        DateUtil date = new DateUtil(1, 1, 1700);
        date.decrement();
    }

    @Test(expected = IllegalStateException.class)
    public void testMaximumSupportedDateCannotIncrement() {
        DateUtil date = new DateUtil(31, 12, 2024);
        date.increment();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDayZero() {
        new DateUtil(0, 6, 2024);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDayThirtyOneInThirtyDayMonth() {
        new DateUtil(31, 6, 2024);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidFebruaryTwentyNineInNonLeapYear() {
        new DateUtil(29, 2, 2023);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidMonthZero() {
        new DateUtil(15, 0, 2024);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidMonthThirteen() {
        new DateUtil(15, 13, 2024);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidYearBeforeMinimum() {
        new DateUtil(15, 6, 1699);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidYearAfterMaximum() {
        new DateUtil(15, 6, 2025);
    }

    @Test
    public void testLeapYearFunctionForValidLeapYear() {
        Assert.assertTrue(DateUtil.isLeapYear(2024));
    }

    @Test
    public void testLeapYearFunctionForCenturyNonLeapYear() {
        Assert.assertFalse(DateUtil.isLeapYear(1900));
    }

    @Test
    public void testValidDateFunction() {
        Assert.assertTrue(DateUtil.isValidDate(29, 2, 2024));
        Assert.assertFalse(DateUtil.isValidDate(29, 2, 2023));
    }
}