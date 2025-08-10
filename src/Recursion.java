
/**
 *
 * @author Zachary Adolphsen
 * @version February 9, 2024
 *
 *
 */
import java.io.File;

public class Recursion {
    /**
     * 
     * @param n: the number, specified by user, that we are finding the log2 of
     * @return
     */
    public static int logTwo(int n) {
        if (n <= 1) {
            return 0;
        }

        return 1 + logTwo(n / 2);
    }
    /**
     * 
     * @param m: operand that is getting multiplied. The base operand
     * @param n: the recursive case where m is getting multiplied n times
     * @return 
     */
    public static int multTwo(int m, int n) { // m is base case, n is recursive case
        if (m <= 0) {
            throw new IllegalArgumentException("m cannot be <= 0");
        }
        if (m == 1) {
            return n;
        } else {
            return n + multTwo(m - 1, n);
        }
    }
    
    /**
     * 
     * @param path: the starting path that the user wants the program to start at
     * @param filename: the filename the program is looking for, specified by the user
     */
    public static void find(String path, String filename) {
        File temp = new File(path);

        if (temp.isFile()) { 
            if (temp.getName().equals(filename)) { // if the current file has the same name as the target file, is prints the path to that specific file
                System.out.println(temp.getAbsolutePath());
            }
        }
        if (temp.isDirectory()) {
            File[] files = temp.listFiles();
            for (File f : files) {
                find(f.getAbsolutePath(), filename);
            }
        }

    }
}
