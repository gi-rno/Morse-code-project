

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/** 
 * This class utilizes the implemented MorseCodeTree data structure to translate words to english given morse code from .txt files. It uses the 
 * methods within MorseCodeTree to fetch letters depending on the separated character input from file and that is how it traverses the tree. Then 
 * each english letter retrieved is appended to construct words.
 * 
 * @author Christopher Joya Lopez
 */

public class MorseCodeConverter {
	
	private static MorseCodeTree tree = new MorseCodeTree();

	public static String printTree() {
		
		ArrayList<String> list = tree.toArrayList();
		
		StringBuilder s = new StringBuilder();
		
		for(int i = 0; i < list.size(); i++) {
			
			s.append(list.get(i));
			
			if(i < list.size() - 1) {
				
				s.append(" ");
			}
		}
		
		return s.toString();
	}
	/**@param code (morse)
	 * 
	 * @return english string
	 */
	public static String convertToEnglish(String code) {
		
		StringBuilder s = new StringBuilder();
		
		String[] words = code.trim().split(" / ");
		
		for(int i = 0; i < words.length; i++) {
			
			String[] letters = words[i].trim().split(" ");
			
			for(int k = 0; k < letters.length; k++) {
				
				if(!letters[k].isEmpty()) {
					
				s.append(tree.fetch(letters[k]));
				}
			}
			
			if(i < words.length - 1) {
				
				s.append(" ");
			}
		}
		
		return s.toString();
	}
	
	public static String convertToEnglish(File codeFile) throws FileNotFoundException{
		
		Scanner inpt = new Scanner(codeFile);
		
		StringBuilder s = new StringBuilder();
		
		while(inpt.hasNextLine()) {
			
			s.append(inpt.nextLine());
			
			if(inpt.hasNextLine()) {
				
				s.append(" ");
			}
		}
		
		inpt.close();
		
		return convertToEnglish(s.toString());
	}
}
