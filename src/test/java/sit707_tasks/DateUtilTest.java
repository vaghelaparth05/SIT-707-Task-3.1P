package sit707_tasks;

import java.util.Random;

import org.junit.Assert;
import org.junit.Test;

/**
 * @author Parth Vaghela
 */
public class DateUtilTest {
	
	@Test
	public void testingIfTestCaseWorks() {
		DateUtil date = new DateUtil(4,11,1999);
		System.out.println("Before increment: " + date);
		date.increment();
		System.out.println("After increment: " + date);
		Assert.assertEquals(5, date.getDay());
	}
	
	@Test
	public void testStudentIdentity() {
		System.out.println("Testing student identity");
		String studentId = "225139485";
		Assert.assertNotNull("Student ID is 225139485", studentId);
	}

	@Test
	public void testStudentName() {
		System.out.println("Testing student name");
		String studentName = "Parth Vaghela";
		Assert.assertNotNull("Student name is null", studentName);
	}

	@Test
	public void testMaxJanuary31ShouldIncrementToFebruary1() {
		DateUtil date = new DateUtil(31, 1, 2024);
		System.out.println("Before increment: " + date);
        date.increment();
        System.out.println("After increment: " + date);
        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(1, date.getDay());
	}
	
	@Test
	public void testMaxJanuary31ShouldDecrementToJanuary30() {
		DateUtil date = new DateUtil(31, 1, 2024);
		System.out.println("Before decrement: " + date);
        date.decrement();
        System.out.println("After decrement: " + date);
        Assert.assertEquals(30, date.getDay());
        Assert.assertEquals(1, date.getMonth());
	}
	
	@Test
	public void testNominalJanuary() {
		int rand_day_1_to_31 = 1 + new Random().nextInt(31);
        DateUtil date = new DateUtil(rand_day_1_to_31, 1, 2024);
        System.out.println("Random date: " + date);
        date.increment();
        System.out.println("After increment: " + date);
	}
	
	@Test
	public void testMinJanuary1ShouldIncrementToJanuary2() {
		DateUtil date = new DateUtil(1, 1, 2024);
		System.out.println("Before increment: " + date);
		date.increment();
		System.out.println("After increment: " + date);
		Assert.assertEquals(2, date.getDay());
		Assert.assertEquals(1, date.getMonth());
	}
	
	@Test
	public void testMinJanuary1ShouldDecrementToDecember31() {
		DateUtil date = new DateUtil(1, 1, 2024);
		System.out.println("Before decrement: " + date);
		date.decrement();
		System.out.println("After decrement: " + date);
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(12, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	@Test
	public void testJune1ShouldDecrementToMay31() {
		DateUtil date = new DateUtil(1, 6, 1994);
		System.out.println("Before decrement: " + date);
		date.decrement();
		System.out.println("After decrement: " + date);
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(5, date.getMonth());
	}
	
	@Test
	public void testJune2ShouldDecrementToJune1() {
		DateUtil date = new DateUtil(2, 6, 1994);
		System.out.println("Before decrement: " + date);
		date.decrement();
		System.out.println("After decrement: " + date);
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testJune15ShouldDecrementToJune14() {
		DateUtil date = new DateUtil(15, 6, 1994);
		System.out.println("Before decrement: " + date);
		date.decrement();
		System.out.println("After decrement: " + date);
		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testJune30ShouldDecrementToJune29() {
		DateUtil date = new DateUtil(30, 6, 1994);
		System.out.println("Before decrement: " + date);
		date.decrement();
		System.out.println("After decrement: " + date);
		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(6, date.getMonth());
	}

	@Test
	public void testJune1ShouldIncrementToJune2() {
		DateUtil date = new DateUtil(1, 6, 1994);
		System.out.println("Before increment: " + date);
		date.increment();
		System.out.println("After increment: " + date);
		Assert.assertEquals(2, date.getDay());
		Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testJune2ShouldIncrementToJune3() {
		DateUtil date = new DateUtil(2, 6, 1994);
		System.out.println("Before increment: " + date);
		date.increment();
		System.out.println("After increment: " + date);
		Assert.assertEquals(3, date.getDay());
		Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testJune30ShouldIncrementToJuly1() {
		DateUtil date = new DateUtil(30, 6, 1994);
		System.out.println("Before increment: " + date);
		date.increment();
		System.out.println("After increment: " + date);
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(7, date.getMonth());
	}

	@Test
	public void testLeapYearFeb28ShouldGoToFeb29() {
		DateUtil date = new DateUtil(28, 2, 2024);
		System.out.println("Before increment: " + date);
		date.increment();
		System.out.println("After increment: " + date);
		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(2, date.getMonth());
	}
	
	@Test
	public void testLeapYearFeb29ShouldGoToMarch1() {
		DateUtil date = new DateUtil(29, 2, 2024);
		System.out.println("Before increment: " + date);
		date.increment();
		System.out.println("After increment: " + date);
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(3, date.getMonth());
	}
	
	@Test
	public void testNonLeapYearFeb28ShouldGoToMarch1() {
		DateUtil date = new DateUtil(28, 2, 2023);
		System.out.println("Before increment: " + date);
		date.increment();
		System.out.println("After increment: " + date);
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(3, date.getMonth());
	}
}