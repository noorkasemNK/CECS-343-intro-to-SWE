import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class StudentGradeManagerTest {

    private StudentGradeManager manager;

    @BeforeEach
    void setUp() {
        manager = new StudentGradeManager();
    }

// task 1
@Test
@DisplayName("addGrade: valid grade is added successfully")
void testAddValidGrade() {
    manager.addGrade(85);
    assertEquals(1, manager.getGradeCount());
}

@Test
@DisplayName("calculateAverage: average of multiple grades is correct")
void testCalculateAverage() {
    manager.addGrade(80);
    manager.addGrade(90);
    manager.addGrade(70);
    assertEquals(80.0, manager.calculateAverage(), 0.001);
}

@Test
@DisplayName("getLetterGrade: returns correct letter for a given average")
void testGetLetterGrade() {
    assertEquals("A", manager.getLetterGrade(92.5));
    assertEquals("B", manager.getLetterGrade(85));
    assertEquals("C", manager.getLetterGrade(72));
    assertEquals("D", manager.getLetterGrade(65));
    assertEquals("F", manager.getLetterGrade(50));
}

@Test
@DisplayName("getHighestGrade: identifies the highest grade correctly")
void testGetHighestGrade() {
    manager.addGrade(70);
    manager.addGrade(95);
    manager.addGrade(88);
    assertEquals(95, manager.getHighestGrade());
}

@Test
@DisplayName("getLowestGrade: identifies the lowest grade correctly")
void testGetLowestGrade() {
    manager.addGrade(70);
    manager.addGrade(95);
    manager.addGrade(55);
    assertEquals(55, manager.getLowestGrade());
}

@Test
@DisplayName("isPassed: correctly identifies a passing student")
void testIsPassed() {
    manager.addGrade(70);
    manager.addGrade(80);
    assertTrue(manager.isPassed());
}


// task 2
@Test
@DisplayName("Boundary: minimum valid grade 0 is accepted")
void testAddGradeMinBoundary() {
    manager.addGrade(0);
    assertEquals(1, manager.getGradeCount());
    assertEquals(0, manager.getLowestGrade());
}

@Test
@DisplayName("Boundary: maximum valid grade 100 is accepted")
void testAddGradeMaxBoundary() {
    manager.addGrade(100);
    assertEquals(1, manager.getGradeCount());
    assertEquals(100, manager.getHighestGrade());
}

@Test
@DisplayName("Boundary: average exactly 60 → passed")
void testIsPassedBoundary() {
    manager.addGrade(60);
    assertTrue(manager.isPassed());
}

@Test
@DisplayName("Boundary: average 59 → failed")
void testIsFailedJustBelowBoundary() {
    manager.addGrade(59);
    assertFalse(manager.isPassed());
}

@Test
@DisplayName("Boundary: letter grade thresholds")
void testLetterGradeBoundaries() {
    assertEquals("A", manager.getLetterGrade(90));
    assertEquals("B", manager.getLetterGrade(80));
    assertEquals("C", manager.getLetterGrade(70));
    assertEquals("D", manager.getLetterGrade(60));
    assertEquals("F", manager.getLetterGrade(59.9));
}

//task 3

@Test
@DisplayName("Exception: negative grade throws IllegalArgumentException")
void testAddNegativeGrade() {
    IllegalArgumentException ex = assertThrows(
        IllegalArgumentException.class,
        () -> manager.addGrade(-10)
    );
    assertEquals("Grade must be between 0 and 100", ex.getMessage());
}

@Test
@DisplayName("Exception: grade > 100 throws IllegalArgumentException")
void testAddGradeAbove100() {
    IllegalArgumentException ex = assertThrows(
        IllegalArgumentException.class,
        () -> manager.addGrade(110)
    );
    assertEquals("Grade must be between 0 and 100", ex.getMessage());
}

@Test
@DisplayName("Exception: calculateAverage with empty list throws IllegalStateException")
void testCalculateAverageEmpty() {
    IllegalStateException ex = assertThrows(
        IllegalStateException.class,
        () -> manager.calculateAverage()
    );
    assertEquals("No grades available", ex.getMessage());
}

@Test
@DisplayName("Exception: getHighestGrade with empty list throws IllegalStateException")
void testGetHighestGradeEmpty() {
    IllegalStateException ex = assertThrows(
        IllegalStateException.class,
        () -> manager.getHighestGrade()
    );
    assertEquals("No grades available", ex.getMessage());
}

// Bonus useful ones
@Test
@DisplayName("Exception: getLowestGrade with empty list throws IllegalStateException")
void testGetLowestGradeEmpty() {
    assertThrows(IllegalStateException.class, () -> manager.getLowestGrade());
}

@Test
@DisplayName("Exception: invalid average to getLetterGrade throws IllegalArgumentException")
void testGetLetterGradeInvalidAverage() {
    assertThrows(IllegalArgumentException.class, () -> manager.getLetterGrade(-5));
    assertThrows(IllegalArgumentException.class, () -> manager.getLetterGrade(101));
}

// task 4
@Test
@DisplayName("Multiple operations: full scenario with 85, 90, 75, 95")
void testMultipleOperations() {
    // 1. Create manager (already done in @BeforeEach)

    // 2. Add grades
    manager.addGrade(85);
    manager.addGrade(90);
    manager.addGrade(75);
    manager.addGrade(95);

    // 3. Verify count
    assertEquals(4, manager.getGradeCount());

    // 4. Verify average
    assertEquals(86.25, manager.calculateAverage(), 0.001);

    // 5. Verify highest
    assertEquals(95, manager.getHighestGrade());

    // 6. Verify lowest
    assertEquals(75, manager.getLowestGrade());

    // 7. Verify passed
    assertTrue(manager.isPassed());

    // Optional extras
    assertEquals("B", manager.getLetterGrade(manager.calculateAverage()));
}

// INTENTIONAL FAILURE (for demonstration): a 27% should be an "F", but this test wrongly expects "D".
@Test
@DisplayName("Intentional failure: 27% is wrongly expected to be a D")
void testFailingOnPurpose27Percent() {
    manager.addGrade(27);
    assertEquals(27.0, manager.calculateAverage(), 0.001);   // passes
    assertEquals("D", manager.getLetterGrade(manager.calculateAverage()));  // FAILS: actual is "F"
}
}
