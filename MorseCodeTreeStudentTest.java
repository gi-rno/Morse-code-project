import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MorseCodeTreeStudentTest {
	
	private MorseCodeTree tree;

	@BeforeEach
	void setUp() throws Exception {
		
		tree = new MorseCodeTree();
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
    void testFetchSingleLetter() {
		
        assertEquals("e", tree.fetch("."));
        
        assertEquals("t", tree.fetch("-"));
    }
	
	@Test
    void testFetchMultipleLevels() {
		
        assertEquals("a", tree.fetch(".-"));
        
        assertEquals("g", tree.fetch("--."));
    }
	
	@Test
    void testToArrayListInOrderTraversal() {
		
        ArrayList<String> list = tree.toArrayList();
        
        assertNotNull(list);
        
        assertTrue(list.size() > 0);
        
        int indexE = list.indexOf("e");
        
        int indexT = list.indexOf("t");
        
        assertTrue(indexE < indexT);
    }

}
