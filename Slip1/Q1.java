// Q1 Write a Java Program to implement I/O Decorator for converting uppercase letters to lower case letters. 

import java.io.*;

class LowerCaseInputStream extends FilterInputStream {
    protected LowerCaseInputStream(InputStream in) {
        super(in);
    }

    public int read() throws IOException {
        int c = super.read();
        return (c == -1 ? c : Character.toLowerCase((char) c));
    }
}

public class Q1 {
    public static void main(String[] args) {
        System.out.print("Enter String or Letters: ");
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String input = br.readLine();

            InputStream in = new LowerCaseInputStream(
                    new ByteArrayInputStream(input.getBytes())
            );

            int c;
            while ((c = in.read()) != -1) {
                System.out.print((char) c);
            }

            in.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}




















































