import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Lab11Prob01 {

    public static void main(String[] args) {
        // Input and output file paths
        String inputFile = "src/people.dat";
        String outputFile = "src/people-copy.dat";

        try (
            DataInputStream in = new DataInputStream(new FileInputStream(inputFile));
            DataOutputStream out = new DataOutputStream(new FileOutputStream(outputFile));
        ) {

            while (true) {
                try {
                    int age = in.readInt();
                    String name = in.readUTF();
                    String address = in.readUTF();
                    int zip = in.readInt();
                    double salary = in.readDouble();

                    // REQUIRED output format (single line per employee)
                    System.out.println(age + " " + name + " " + address + " " + zip + " " + salary);

                    // Write copy
                    out.writeInt(age);
                    out.writeUTF(name);
                    out.writeUTF(address);
                    out.writeInt(zip);
                    out.writeDouble(salary);

                } catch (EOFException eof) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}

