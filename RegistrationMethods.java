import java.io.IOException;
import java.io.FileWriter;
import java.util.*;
import java.io.File;
import java.io.PrintWriter;

/**
 * Technical subsystem managing file scanning, object conversions, and the date calculations.
 * * @author Cristian Paraschiv
 */
public class RegistrationMethods {
    private String inputFileName;
    private String outputFileName;

    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    /**
     * Asks the user for input pathing locations and maps valid target endpoints.
     */
    public void setFileNames() {
        Scanner keyboard = new Scanner(System.in);
        File inFile = null;
        boolean fileExists = false;

        // Loop until a valid input file path is provided
        while (!fileExists) {
            System.out.print("Enter path and filename for input data file (e.g., registration.csv): ");
            String pathInput = keyboard.nextLine();
            inFile = new File(pathInput);

            if (inFile.exists() && !inFile.isDirectory()) {
                this.inputFileName = pathInput;
                fileExists = true;
            } else {
                System.out.println("File not found! Please check your file directory path and try again.");
            }
        }

        // Prompt for the output location destination
        System.out.print("Enter path and filename for output report file (e.g., output.txt): ");
        this.outputFileName = keyboard.nextLine();
    }

    /**
     * Determines active records inside the tracking document while ignoring metadata headers.
     * * @return Total line instances.
     * @throws IOException Checked standard file handling errors.
     */
    public int getArraySize() throws IOException {
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        int count = 0;

        // Skip CSV title header row line
        if (input.hasNextLine()) {
            input.nextLine();
        }

        while (input.hasNextLine()) {
            input.nextLine();
            count++;
        }
        input.close();
        return count;
    }

    /**
     * Extracts token pieces across CSV items to populate structural context arrays.
     * * @param inArray Storage target.
     * @throws IOException Checked standard file handling errors.
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException {
        File file = new File(inputFileName);
        Scanner inputStream = new Scanner(file);
        int element = 0;

        // Clear top row labels header
        if (inputStream.hasNextLine()) {
            inputStream.nextLine();
        }

        while (inputStream.hasNextLine() && element < inArray.length) {
            String rawLine = inputStream.nextLine();
            // Split tokens apart using standard comma separators
            String[] tokens = rawLine.split(",");

            if (tokens.length >= 5) {
                // CSV Ordering details match: Last Name, First Name, License, Month, Year
                String last = tokens[0].trim();
                String first = tokens[1].trim();
                String lic = tokens[2].trim();
                int m = Integer.parseInt(tokens[3].trim());
                int y = Integer.parseInt(tokens[4].trim());

                inArray[element] = new CarOwner(first, last, lic, m, y);
                element++;
            }
        }
        inputStream.close();
    }

    /**
     * Appends organized report sections to target document file fields.
     * @param inMsg   Header segment display title string.
     * @param inArray Targeted source data.
     * @throws IOException Checked standard file handling errors.
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException {
        FileWriter fw = new FileWriter(outputFileName, true); 
        
        PrintWriter pw = new PrintWriter(fw);

        pw.println(inMsg);
        pw.println("-----------------------------------------------------------------");
        for (CarOwner owner : inArray) {
            if (owner != null) {
                pw.println(owner.toString());
            }
        }
        pw.println(); 
        pw.close();
    }

    /**
     * Generates collections matching records overdue by more than 12 months.
     * @param inArray Structural check source data.
     * @return Target slice collection array.
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        int matchCount = 0;

        // Count exact matches
        for (CarOwner owner : inArray) {
            if (owner != null) {
                int monthsElapsed = ((REG_YEAR - owner.getYear()) * 12) + (REG_MONTH - owner.getMonth());
                if (monthsElapsed > 12) {
                    matchCount++;
                }
            }
        }

        // Extract data into targeted array bounds
        CarOwner[] overdue = new CarOwner[matchCount];
        int targetIdx = 0;
        for (CarOwner owner : inArray) {
            if (owner != null) {
                int monthsElapsed = ((REG_YEAR - owner.getYear()) * 12) + (REG_MONTH - owner.getMonth());
                if (monthsElapsed > 12) {
                    overdue[targetIdx] = owner;
                    targetIdx++;
                }
            }
        }
        return overdue;
    }

    /**
     * Pulls elements scheduled to expire within an impending 3-month window (10 to 12 months elapsed).
     * * @param inArray Structural check source data.
     * @return Targeted notice distribution collection matching conditions.
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        int matchCount = 0;

        // Counts exact matches within the 10-12 month threshold
        for (CarOwner owner : inArray) {
            if (owner != null) {
                int monthsElapsed = ((REG_YEAR - owner.getYear()) * 12) + (REG_MONTH - owner.getMonth());
                if (monthsElapsed >= 10 && monthsElapsed <= 12) {
                    matchCount++;
                }
            }
        }

        // Extracts objects
        CarOwner[] almostDue = new CarOwner[matchCount];
        int targetIdx = 0;
        for (CarOwner owner : inArray) {
            if (owner != null) {
                int monthsElapsed = ((REG_YEAR - owner.getYear()) * 12) + (REG_MONTH - owner.getMonth());
                if (monthsElapsed >= 10 && monthsElapsed <= 12) {
                    almostDue[targetIdx] = owner;
                    targetIdx++;
                }
            }
        }
        return almostDue;
    }

    public String getOutputFileName() {
        return this.outputFileName;
    }
}