import static org.junit.Assert.*;
import org.junit.Test;
import java.io.*;
import java.util.*;

public class RandomQuizTests {
    
    @Test //Checks if ID is 6 characters long and each one is between a-z and lowercase
    public void testIDFormat() {
        String id = RandomQuiz.generateID();
        assertEquals(6, id.length());
        for (int i = 0; i < 6; i++) {
            char c = id.charAt(i);
            assertTrue(c >= 'a' && c <= 'z');
        }
    }

    @Test //Checks randomness of ID
    public void testIDDifferent() {
        String id1 = RandomQuiz.generateID();
        String id2 = RandomQuiz.generateID();
        assertNotEquals(id1, id2);
    }

    @Test //Checks if a java file is created
    public void testCreatesJavaFile() throws Exception {
        RandomQuiz.generateTests(1);
        File folder = new File(".");
        File[] files = folder.listFiles();
        boolean found = false;
        for (int i = 0; i < files.length; i++) {
            if (files[i].getName().endsWith(".java")) {
                found = true;
            }
        }
        assertTrue(found);
    }
    
    @Test //Checks if the file name itself is a random ID
    public void testFileNameFormat() throws Exception {
        RandomQuiz.generateTests(1);
        File folder = new File(".");
        File[] files = folder.listFiles();
        for (int i = 0; i < files.length; i++) {
            if (files[i].getName().endsWith(".java")) {
                String name = files[i].getName().substring(0, 6);
                assertEquals(6, name.length());
                for (int j = 0; j < 6; j++) {
                    char c = name.charAt(j);
                    assertTrue(c >= 'a' && c <= 'z');
                }
                return;
            }
        }
    }

    @Test //Checks if its a multiplication quiz
    public void testMultiplicity() throws Exception {
        RandomQuiz.generateTests(1);
        File folder = new File(".");
        File[] files = folder.listFiles();
        File quiz = null;
        for (int i = 0; i < files.length; i++) {
            if (files[i].getName().endsWith(".java")) {
                quiz = files[i];
                break;
            }
        }
        StringBuilder questionBuilder = new StringBuilder();
        Scanner sc = new Scanner(quiz);
        while (sc.hasNextLine()) {
            questionBuilder.append(sc.nextLine()).append("\n");
        }
        sc.close();
        String question = questionBuilder.toString();
        assertTrue(question.contains("multiplied by"));
    }
}