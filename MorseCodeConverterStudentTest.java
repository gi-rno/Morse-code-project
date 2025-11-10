import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MorseCodeConverterStudentTest {

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
    void convertToEnglishSingleWordTest() {
		
        String morse = ".... . .-.. .-.. ---";
        
        assertEquals("hello", MorseCodeConverter.convertToEnglish(morse));
    }
	
	@Test
    void convertToEnglishMultipleWordsTest() {
		
        String morse = ".... . .-.. .-.. --- / .-- --- .-. .-.. -..";
        
        assertEquals("hello world", MorseCodeConverter.convertToEnglish(morse));
    }
	
	@Test
    void convertToEnglishPhraseTest() {
		
        String morse = ".--- .- ...- .- / .. ... / ..-. ..- -.";
        
        assertEquals("java is fun", MorseCodeConverter.convertToEnglish(morse));
    
    }

}
