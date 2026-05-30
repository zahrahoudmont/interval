package intervallen;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class IntervalTest {
	

	@Test
	void testconstructor() {
		assertThrows(IllegalArgumentException.class, () -> new Interval(6,3));
	}
	
	@Test
	void testgetOndergrens() {
		Interval myInterval = new Interval(3,7);
		assertEquals(3, myInterval.getOndergrens());
	}
	
	@Test
	void testgetBovengrens() {
		Interval myInterval = new Interval(3,7);
		assertEquals(7, myInterval.getBovengrens());
	}
	@Test
	void testgetLength() {
		Interval myInterval = new Interval(3,7);
		assertEquals(4, myInterval.getLength());
	}
	
	@Test
	void testsetOndergrens() {
		Interval myInterval = new Interval(3,7);
		myInterval.setOndergrens(2);
		assertEquals(2, myInterval.getOndergrens());
		assertEquals(7, myInterval.getBovengrens());
	}
	
	@Test
	void testsetBovengrens() {
		Interval myInterval = new Interval(3,7);
		myInterval.setBovengrens(9);
		assertEquals(9, myInterval.getBovengrens());
		assertEquals(3, myInterval.getOndergrens());
	}
		
		
	

}
