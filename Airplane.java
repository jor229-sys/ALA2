import java.util.*;
import java.io.*;

public class Airplane {

    private char[][] seatMap;

    /**
     * Default constructor
     */
    public Airplane() {
        seatMap = new char[9][8];
        for (int i = 0; i < seatMap.length; i++) {
            for (int j = 0; j < seatMap[i].length; j++) {
                seatMap[i][j] = '.';
            }
        }
    }

    /**
     * Constructor with 1 parameter
     * @param filename the file we're reading from
     */
    public Airplane(String filename) {
        this();
        readMap(filename);
    }

    /**
     * Reads the data from the file to the array seatMap
     *
     * @param filename the file we're reading from
     */
    private void readMap(String filename) {
        File file = new File(filename);
        try {
            Scanner reader = new Scanner(file);
            for (int i = 0; i < seatMap.length; i++) {
                for (int j = 0; j < seatMap[i].length; j++) {
                    seatMap[i][j] = reader.next().charAt(0);
                }
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred: File not found.");
        }
    }

    /**
     * Returns true if seatNumber is freed successfully,
     * false if the seat is already free
     */
    public boolean freeSeat(String seatNumber) throws InvalidSeatException {
        checkSeatNumber(seatNumber);
        int row = seatNumber.charAt(0) - '1';
        int col = seatNumber.charAt(1) - 'A';
        if (seatMap[row][col] == 'X') {
            seatMap[row][col] = '.';
            return true;
        }
        return false;
    }

    /**
     * Returns true if seatNumber is valid, otherwise throws InvalidSeatException
     */
    private boolean checkSeatNumber(String seatNumber) throws InvalidSeatException {
        if (!seatNumber.matches("[1-9][A-H]")) {
            throw new InvalidSeatException("Invalid seat number (row[1-9] column[A-H])");
        }
        return true;
    }

    /**
     * Returns true if seatNumber is reserved successfully,
     * false if the seat is already occupied
     */
    public boolean reserveSeat(String seatNumber) throws InvalidSeatException {
        checkSeatNumber(seatNumber);
        int row = seatNumber.charAt(0) - '1';
        int col = seatNumber.charAt(1) - 'A';
        if (seatMap[row][col] == '.') {
            seatMap[row][col] = 'X';
            return true;
        }
        return false;
    }

    /**
     * Writes the contents of the array seatMap to the file filename
     */
    public void saveMap(String filename) {
        try {
            PrintWriter writer = new PrintWriter(new File(filename));
            for (int i = 0; i < seatMap.length; i++) {
                for (int j = 0; j < seatMap[0].length; j++) {
                    writer.print(seatMap[i][j] + " ");
                }
                writer.println();
            }
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occured: Cannot write to file.");
        }
    }

    /**
     * Returns the content of the array seatMap in a formatted string
     */
    public String toString() {
        String output = "\tA\tB\tC\tD\tE\tF\tG\tH\n";
        for (int i = 0; i < seatMap.length; i++) {
            output += (i + 1) + "\t";
            for (int j = 0; j < seatMap[i].length; j++) {
                output += seatMap[i][j] + "\t";
            }
            output += "\n";
        }
        return output;
    }
}